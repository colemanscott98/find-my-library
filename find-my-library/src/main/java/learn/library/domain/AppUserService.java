package learn.library.domain;

import learn.library.data.AppUserRepository;
import learn.library.models.AppUser;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.validation.ValidationException;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AppUserService implements UserDetailsService {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder encoder;

    public AppUserService(AppUserRepository appUserRepository, PasswordEncoder encoder) {
        this.appUserRepository = appUserRepository;
        this.encoder = encoder;
        ensureAdmin();
    }

    public AppUser findByEmail(String email){
        return appUserRepository.findByEmail(email);
    }

    public AppUser findByAppUser(String appUserId){
        return appUserRepository.findByAppUserId(appUserId);
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // 1. Use the repository.
        AppUser appUser = appUserRepository.findByEmail(email);

        // 2. Two failure scenarios.
        if (appUser == null || appUser.isDisabled()) {
            throw new UsernameNotFoundException(email + " not found.");
        }

        // 3. Map role names to a GrantedAuthority.
        List authorities = appUser.getRoles().stream()
                .map(roleName -> new SimpleGrantedAuthority("ROLE_" + roleName))
                .collect(Collectors.toList());

        // 4. Must return a UserDetails interface.
        return new User(appUser.getEmail(), appUser.getPasswordHash(), authorities);
    }

    public AppUser add(AppUser user) {
        validate(user);
        // 3. Password must be encoding before insertion.
        user.setPasswordHash(encoder.encode(user.getPasswordHash()));
        return appUserRepository.add(user);
    }

    public AppUser create(String username, String password) {
        if (username == null || username.isBlank()) {
            throw new ValidationException("username is required");
        }
        if (password == null || password.isBlank()) {
            throw new ValidationException("password is required");
        }

        AppUser user = new AppUser();
        user.setAppUserId(UUID.randomUUID().toString());
        user.setEmail(username);
        user.setPasswordHash(password); // Will be encoded in add
        user.getRoles().add("USER"); // Default role

        return add(user);
    }

    private void validate(AppUser user) {

        if (user == null) {
            throw new ValidationException("user cannot be null");
        }

        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new ValidationException("username is required");
        }

        if (user.getEmail().length() > 50) {
            throw new ValidationException("username must be less than 50 characters");
        }
    }

    private void ensureAdmin() {

        AppUser user = appUserRepository.findByEmail("admin@mail.com");

        if (user == null) {

            String randomPassword = UUID.randomUUID().toString();

            user = new AppUser();
            user.setEmail("admin@mail.com");
            user.setPasswordHash(randomPassword);
            user.isEnabled();
            user.getRoles().add("USER");
            user.getRoles().add("ADMIN");

            try {
                add(user);
                System.out.printf("%n%nRandom admin password: %s%n%n", randomPassword);
            } catch (ValidationException ex) {
                ex.printStackTrace();
            }
        }
    }
}
