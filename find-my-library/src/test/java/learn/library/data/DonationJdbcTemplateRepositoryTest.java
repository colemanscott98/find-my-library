package learn.library.data;

import learn.library.models.Donation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class DonationJdbcTemplateRepositoryTest {

    @Autowired
    DonationJdbcTemplateRepository repository;

    @Autowired
    KnownGoodState knownGoodState;

    final static String LIBRARY_ID = "d77a60c5-9438-4616-bcf3-dcdee81ef151";
    final static String DONATION_ID = "3d299b24-be26-4ff0-894a-93fdb5e7ef92";
    final static String APP_USER_ID = "e72d9143-9264-4deb-88cc-cbe11d71bde5";

    @BeforeEach
    void setup() { knownGoodState.set();}

    @Test
    void shouldFindById() {
        Donation donation = repository.findById(DONATION_ID);
        assertNotNull(donation);
        assertEquals(APP_USER_ID, donation.getAppUserId());

    }

    @Test
    void shouldFindByAppUserId() {
        List<Donation> donations = repository.findByAppUserId(APP_USER_ID);
        assertNotNull(donations);

        assertEquals(1, donations.size());
    }

    @Test
    void shouldFindByLibraryId() {
        List<Donation> donations = repository.findByLibraryId(LIBRARY_ID);
        assertEquals(1, donations.size());
    }

    @Test
    void shouldFindByIsbn() {
        List<Donation> donations = repository.findByIsbn("1234567890123");
        assertNotNull(donations);

        assertEquals(1, donations.size());
    }

    @Test
    void shouldAdd() {
        Donation donation = repository.findById(DONATION_ID);
        donation.setDonationId("8f0b21cb-e7e4-4429-aeec-43c54ff31d8d");
        donation.setDonationDate(LocalDate.now());
        donation.setIsbn("1338878921");
        Donation actual = repository.add(donation);

        assertNotNull(actual);
        assertEquals("8f0b21cb-e7e4-4429-aeec-43c54ff31d8d", actual.getDonationId());
        assertEquals("1338878921", actual.getIsbn());
    }

    @Test
    void shouldUpdate() {
        Donation donation = repository.findById(DONATION_ID);
        donation.setDonationDate(LocalDate.now());
        donation.setIsbn("1338878921");
        assertTrue(repository.update(donation));

        Donation actual = repository.findById(DONATION_ID);
        assertEquals("1338878921", actual.getIsbn());

    }

    @Test
    void shouldDeleteById() {
        assertTrue(repository.deleteById(DONATION_ID));
        assertFalse(repository.deleteById(DONATION_ID));
        assertNull(repository.findById(DONATION_ID));
    }
}