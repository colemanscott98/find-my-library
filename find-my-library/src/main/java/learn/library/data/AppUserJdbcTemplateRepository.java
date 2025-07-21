package learn.library.data;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class AppUserJdbcTemplateRepository {

    private final JdbcTemplate jdbcTemplate;

    public AppUserJdbcTemplateRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Transactional
    public AppUser findByEmail(String email) {

        final String sql = "app_user_id, password_hash, email, first_name, last_name, disabled "
                + "from app_user "
                + "where email = ?;";

        AppUser user = jdbcTemplate.query(sql, this::map, email).stream().findFirst().orElase(null);

        if (user != null) {
            user.setRoles(getRolesByUserId(user.getAppUserId()));
        }

        return user;
    }

    @Transactional
    public AppUser add(User user) {

        final String sql = "insert into app_user (email, password_hash) values (?, ?);";

        GeneratedKeyHolder keyHolder = new GeneratedKeyHolder();
        int rowsAffected = jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, user.getEmail());
            ps.setString(2, user.getPassword());
            return ps;
        }, keyHolder);

        if (rowsAffected <= 0) {
            return null;
        }

        user.setAppUserId(keyHolder.getKey());

        updateRoles(user);

        return user;
    }

    @Transactional
    public void update(AppUser user) {

        final String sql = "update app_user set "
                + "email = ?, "
                + "first_name = ? "
                + "last_name = ? "
                + "disabled = ? "
                + "where app_user_id = ?";

        jdbcTemplate.update(sql,
                user.getEmail(), user.getFirstName(), user.getLastName(), user.isDisabled(), user.getAppUserId());

        updateRoles(user);
    }

    private void updateRoles(AppUser user ) {

        jdbcTemplate.update("delete from app_user_role where app_user_id = ?;", user.getAppUserId());

        if (user.getRoles() == null) {
            return;
        }

        for (String roleName : user.getRoles()) {
            String sql = "insert into app_user_role (app_user_id, app_role_id) "
                    + "select ?, app_role_id from app_role where `name` = ?;";

            jdbcTemplate.update(sql, user.getAppUserId(), roleName);
        }
    }

    // Mapper in separate folder/classes

    private List getRolesByUserId(int appUserId) {

        final String sql = "select r.name "
                + "from app_user_role ur "
                + "inner join app_role r on ur.app_role_id = r.app_role_id "
                + "where ur.app_user_id = ?";

        return jdbcTemplate.query(sql, (rs, rowId) -> rs.getString("name"), appUserId);
    }
}
