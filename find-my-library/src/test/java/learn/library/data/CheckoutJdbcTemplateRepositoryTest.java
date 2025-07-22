package learn.library.data;

import learn.library.models.Checkout;
import learn.library.models.Donation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CheckoutJdbcTemplateRepositoryTest {

    @Autowired
    CheckoutJdbcTemplateRepository repository;

    @Autowired
    KnownGoodState knownGoodState;

    @BeforeEach
    void setup() { knownGoodState.set(); }

    final static String CHECKOUTS_ID = "f2325511-5aa7-4879-9ef8-a5f7c4558591";
    final static String APP_USER_ID = "e72d9143-9264-4deb-88cc-cbe11d71bde5";
    final static String LIBRARY_BOOK_ID = "6456de60-ab0f-4238-b079-13785e9caf1a";

    @Test
    void shouldFindById() {
        Checkout checkout = repository.findById(CHECKOUTS_ID);
        assertNotNull(checkout);
        assertEquals(CHECKOUTS_ID, checkout.getCheckoutId());
        assertEquals(APP_USER_ID, checkout.getAppUserId());
    }

    @Test
    void shouldFindByAppUserId() {
        List<Checkout> checkouts = repository.findByAppUserId(APP_USER_ID);
        assertNotNull(checkouts);
        assertEquals(1, checkouts.size());
    }

    @Test
    void shouldFindByLibraryBookId() {
        List<Checkout> checkouts = repository.findByLibraryBookId(LIBRARY_BOOK_ID);
        assertNotNull(checkouts);
        assertEquals(1, checkouts.size());
    }

    @Test
    void shouldAdd() {
        Checkout checkout = repository.findById(CHECKOUTS_ID);
        checkout.setCheckoutId("8f0b21cb-e7e4-4429-aeec-43c54ff31d8d");
        checkout.setCheckoutDate(LocalDate.now());
        Checkout actual = repository.add(checkout);

        assertNotNull(actual);
        assertEquals("8f0b21cb-e7e4-4429-aeec-43c54ff31d8d", actual.getCheckoutId());
    }

    @Test
    void shouldUpdate() {
        Checkout checkout = repository.findById(CHECKOUTS_ID);
        checkout.setCheckoutDate(LocalDate.now());
        assertTrue(repository.update(checkout));

        Checkout actual = repository.findById(CHECKOUTS_ID);
        assertEquals(CHECKOUTS_ID, actual.getCheckoutId());
    }

    @Test
    void shouldDeleteById() {
        assertTrue(repository.deleteById(CHECKOUTS_ID));
        assertFalse(repository.deleteById(CHECKOUTS_ID));
        assertNull(repository.findById(CHECKOUTS_ID));
    }
}