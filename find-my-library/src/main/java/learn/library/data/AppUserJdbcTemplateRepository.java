package learn.library.data;

import learn.library.models.AppUser;

public class AppUserJdbcTemplateRepository implements AppUserRepository{

    @Override
    public AppUser findByUsername(String username) {
        return null;
    }

    @Override
    public AppUser addUser(AppUser user) {
        return null;
    }

    @Override
    public boolean updateUser(AppUser user) {
        return false;
    }

    @Override
    public boolean deleteUser(AppUser user) {
        return false;
    }
}
