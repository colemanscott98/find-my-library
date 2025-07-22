package learn.library.data.mappers;

import learn.library.models.AppUser;
import org.springframework.jdbc.core.RowMapper;


import java.sql.ResultSet;
import java.sql.SQLException;

public class AppUserMapper implements RowMapper<AppUser> {

    @Override
    public AppUser mapRow(ResultSet rs, int i) throws SQLException {
        AppUser user = new AppUser();
        user.setAppUserId(rs.getString("app_user_id"));
        user.setPasswordHash(rs.getString("password_hash"));
        user.setDisabled(rs.getBoolean("disabled"));
        user.setEmail(rs.getString("email"));
        user.setFirstName(rs.getString("first_name"));
        user.setLastName(rs.getString("last_name"));
        return user;
    }
}
