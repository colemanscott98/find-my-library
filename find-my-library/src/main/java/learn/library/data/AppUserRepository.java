package learn.library.data;

import learn.library.models.AppUser;

public interface AppUserRepository {
    AppUser findByUsername(String username);
    AppUser addUser(AppUser user);
    boolean updateUser(AppUser user);
    boolean deleteUser(AppUser user);
}
