package learn.library.data;

import learn.library.data.mappers.AppUserMapper;
import learn.library.models.AppUser;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class AppUserJdbcTemplateRepository implements AppUserRepository{

    private final JdbcTemplate jdbcTemplate;

    public AppUserJdbcTemplateRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
//        this.appUserMapper = appUserMapper;
    }

    @Override
    @Transactional
    public AppUser findByAppUserId(String appUserId) {

        final String sql = "select app_user_id, password_hash, email, first_name, last_name, disabled "
                + "from app_user "
                + "where app_user_id = ?;";

        AppUser user = jdbcTemplate.query(sql, new AppUserMapper(), appUserId)
                .stream()
                .findFirst()
                .orElse(null);

        if (user != null) {
            addRolesToUser(user);
        }

        return user;
    }

    @Override
    @Transactional
    public AppUser findByEmail(String email) {

        final String sql = "select app_user_id, password_hash, email, first_name, last_name, disabled "
                + "from app_user "
                + "where email = ?;";

        AppUser user = jdbcTemplate.query(sql, new AppUserMapper(), email)
                .stream()
                .findFirst()
                .orElse(null);

        if (user != null) {
            addRolesToUser(user);
        }

        return user;
    }

    @Override
    @Transactional
    public AppUser add(AppUser user) {
        final String sql = "insert into app_user (app_user_id, password_hash, disabled, email, first_name, last_name) " +
                "VALUES (?, ?, ?, ?, ?, ?);";

        KeyHolder keyHolder = new GeneratedKeyHolder();
        int rowsAffected = jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, java.util.UUID.randomUUID().toString());
            ps.setString(2, user.getPasswordHash());
            ps.setBoolean(3, user.isDisabled());
            ps.setString(4, user.getEmail());
            ps.setString(5, user.getFirstName());
            ps.setString(6, user.getLastName());
            return ps;
        }, keyHolder);

        if (rowsAffected <= 0) {
            return null;
        }

        if (user.getRoles() != null && !user.getRoles().isEmpty()) {
            addUserRoles(user);
        }

        return user;
    }

    @Override
    @Transactional
    public boolean update(AppUser user) {
        final String sql = "update app_user set " +
                "password_hash = ?, disabled = ?, email = ?, first_name = ?, last_name = ? " +
                "where app_user_id = ?;";

        return jdbcTemplate.update(sql,
                user.getPasswordHash(),
                user.isDisabled(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getAppUserId()) > 0;
    }

    @Override
    @Transactional
    public boolean deleteById(String appUserId) {
        // Cascading deletes in checkouts and donations tables handle related records
        return jdbcTemplate.update("delete from app_user where app_user_id = ?;", appUserId) > 0;
    }

    private void addRolesToUser(AppUser user) {
        final String sql = "select r.name " +
                "from role r " +
                "inner join app_user_role ur ON r.role_id = ur.role_id " +
                "where ur.app_user_id = ?;";
        List<String> roles = jdbcTemplate.query(sql, (rs, rowNum) -> rs.getString("name"), user.getAppUserId());
        user.setRoles(roles);
    }

    private void addUserRoles(AppUser user) {
        final String sql = "insert into app_user_role (app_user_id, role_id) " +
                "select ?, role_id from role where name = ?;";
        for (String roleName : user.getRoles()) {
            jdbcTemplate.update(sql, user.getAppUserId(), roleName);
        }
    }

    // Mappers in separate folder/classes

    private List getRolesByUserId(int appUserId) {

        final String sql = "select r.name "
                + "from app_user_role ur "
                + "inner join app_role r on ur.app_role_id = r.app_role_id "
                + "where ur.app_user_id = ?";

        return jdbcTemplate.query(sql, (rs, rowId) -> rs.getString("name"), appUserId);
    }
}
