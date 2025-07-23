package learn.library.models;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.util.Assert;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class SecurityUser extends User {

    private static final String AUTHORITY_PREFIX = "ROLE_";

    private final String appUserId;

    public SecurityUser(AppUser appUser) {
        super(appUser.getEmail(), appUser.getPasswordHash(), !appUser.isDisabled(),
                true, true, true, convertRolesToAuthorities(appUser.getRoles()));
        this.appUserId = appUser.getAppUserId();
    }

    public String getAppUserId() {
        return appUserId;
    }

    public static List<GrantedAuthority> convertRolesToAuthorities(List<String> roles) {
        List<GrantedAuthority> authorities = new ArrayList<>(roles.size());
        for (String role : roles) {
            Assert.isTrue(!role.startsWith(AUTHORITY_PREFIX),
                    () -> String.format("%s cannot start with %s (it is automatically added)",
                            role, AUTHORITY_PREFIX));
            authorities.add(new SimpleGrantedAuthority(AUTHORITY_PREFIX + role));
        }
        return authorities;
    }

    public static List<String> convertAuthoritiesToRoles(Collection<GrantedAuthority> authorities) {
        return authorities.stream()
                .map(a -> a.getAuthority().substring(AUTHORITY_PREFIX.length()))
                .collect(Collectors.toList());
    }
}
