package learn.library.data;

import learn.library.App;
import learn.library.models.AppUser;
import learn.library.models.Checkout;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AppUserJdbcTemplateRepositoryTest {

    private final String APP_USER_EMAIL = "user@mail.com";

    @Autowired
    AppUserJdbcTemplateRepository repository;

    @Autowired
    KnownGoodState knownGoodState;

    @BeforeEach
    void setup() { knownGoodState.set(); }

    @Test
    void shouldFindByEmail() {
        AppUser user = repository.findByEmail(APP_USER_EMAIL);
        assertEquals("John", user.getFirstName());
    }

    @Test
    void shouldAdd() {
        AppUser user = makeAppUser();
        AppUser actual = repository.add(user);

        assertNotNull(actual);
        assertNotNull(actual.getAppUserId());
        assertEquals(user.getFirstName(), actual.getFirstName());
    }

    @Test
    void shouldUpdate() {
        AppUser user = repository.findByEmail(APP_USER_EMAIL);
        user.setFirstName("Jessica");
        user.setEmail("appuser@gmail.com");
        assertTrue(repository.update(user));

        AppUser actual = repository.findByEmail("appuser@gmail.com");
        assertNotNull(actual);
        assertEquals("Jessica", actual.getFirstName());

        assertNull(repository.findByEmail(APP_USER_EMAIL));
    }

    @Test
    void shouldDeleteById() {
        AppUser user = repository.findByEmail(APP_USER_EMAIL);
        assertTrue(repository.deleteById(user.getAppUserId()));
        assertFalse(repository.deleteById(user.getAppUserId()));

    }

    // Helper method to create a set user
    AppUser makeAppUser() {
        AppUser user = new AppUser();
        user.setDisabled(false);
        user.setEmail("another@one.com");
        user.setFirstName("Harry");
        user.setLastName("Potter");

        List<String> roles = new ArrayList<>();
        roles.add("USER");
        user.setRoles(roles);

        List<Checkout> checkouts = new ArrayList<>();
        user.setCheckouts(checkouts);

        return user;
    }
}