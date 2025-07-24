package learn.library.data;

import learn.library.models.AppUser;

public interface AppUserRepository {
    AppUser findByEmail(String email);
    AppUser findByAppUserId(String appUserId);
    AppUser add(AppUser user);
    boolean update(AppUser user);
    boolean deleteById(String appUserId);
}
