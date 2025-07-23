package learn.library.domain;

import learn.library.data.AppUserRepository;
import learn.library.data.DonationRepository;
import learn.library.data.LibraryRepository;
import learn.library.models.AppUser;
import learn.library.models.Donation;
import learn.library.models.Library;
import learn.library.models.LibraryBook;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@SpringBootTest
class DonationServiceTest {
    @Autowired
    DonationService donationService;

    @MockBean
    DonationRepository donationRepository;
    @MockBean
    AppUserRepository appUserRepository;
    @MockBean
    LibraryRepository libraryRepository;

    @Test
    void shouldAddValidDonation(){
        Donation donation = createValidDonation();
        Donation mockOut = createValidDonationWithId();
        when(donationRepository.add(donation)).thenReturn(mockOut);
        when(appUserRepository.findByAppUserId("USERID")).thenReturn(new AppUser());
        when(libraryRepository.findById("LIBRARYID")).thenReturn(new Library());
        Result<Donation> result = donationService.add(donation);
        assertTrue(result.isSuccess());
        assertEquals(ResultType.SUCCESS, result.getType());
        assertEquals(mockOut, result.getPayload());
    }

    @Test
    void shouldNotAddInvalidDonations(){
        //set up mock methods
        when(appUserRepository.findByAppUserId("USERID")).thenReturn(new AppUser());
        when(libraryRepository.findById("LIBRARYID")).thenReturn(new Library());
        //null donation
        Result<Donation> result = donationService.add(null);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Donation cannot be null", result.getMessages().get(0));

        //no userID
        Donation donation = createValidDonation();
        donation.setAppUserId("");
        result = donationService.add(donation);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Donation must be associated with a valid user", result.getMessages().get(0));

        //no associated user
        donation = createValidDonation();
        donation.setAppUserId("1234");
        result = donationService.add(donation);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Donation must be associated with a valid user", result.getMessages().get(0));

        //no associated library
        donation = createValidDonation();
        donation.setLibraryId("1234");
        result = donationService.add(donation);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Donation must be associated with a valid library", result.getMessages().get(0));

        //no associated library book
        donation = createValidDonation();
        donation.setLibraryBook(null);
        result = donationService.add(donation);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Donation must contain a Library Book", result.getMessages().get(0));

        //Associated library book lacks ID
        donation = createValidDonation();
        donation.getLibraryBook().setLibraryBookId("");
        result = donationService.add(donation);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Donation must contain a Library Book", result.getMessages().get(0));

        //Missing ISBN
        donation = createValidDonation();
        donation.setIsbn("");
        result = donationService.add(donation);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("ISBN is required", result.getMessages().get(0));

        //Missing donation date
        donation = createValidDonation();
        donation.setDonationDate(null);
        result = donationService.add(donation);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Donation date is required", result.getMessages().get(0));

        //Donation date in the future
        donation = createValidDonation();
        donation.setDonationDate(LocalDate.now().plusMonths(2));
        result = donationService.add(donation);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Donation date must be in the past", result.getMessages().get(0));

        //Donation ID set
        donation = createValidDonationWithId();
        result = donationService.add(donation);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Donation ID should not be set for add operation", result.getMessages().get(0));
    }

    @Test
    void shouldUpdateValidDonation(){
        Donation donation = createValidDonationWithId();
        when(donationRepository.update(donation)).thenReturn(true);
        when(appUserRepository.findByAppUserId("USERID")).thenReturn(new AppUser());
        when(libraryRepository.findById("LIBRARYID")).thenReturn(new Library());
        Result<Donation> result = donationService.update(donation);
        assertTrue(result.isSuccess());
        assertEquals(ResultType.SUCCESS, result.getType());
    }

    @Test
    void shouldNotUpdateInvalidDonations(){
        //set up mock methods
        when(appUserRepository.findByAppUserId("USERID")).thenReturn(new AppUser());
        when(libraryRepository.findById("LIBRARYID")).thenReturn(new Library());
        //null donation
        Result<Donation> result = donationService.update(null);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Donation cannot be null", result.getMessages().get(0));

        //no userID
        Donation donation = createValidDonationWithId();
        donation.setAppUserId("");
        result = donationService.update(donation);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Donation must be associated with a valid user", result.getMessages().get(0));

        //no associated user
        donation = createValidDonationWithId();
        donation.setAppUserId("1234");
        result = donationService.update(donation);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Donation must be associated with a valid user", result.getMessages().get(0));

        //no associated library
        donation = createValidDonationWithId();
        donation.setLibraryId("1234");
        result = donationService.update(donation);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Donation must be associated with a valid library", result.getMessages().get(0));

        //no associated library book
        donation = createValidDonationWithId();
        donation.setLibraryBook(null);
        result = donationService.update(donation);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Donation must contain a Library Book", result.getMessages().get(0));

        //Associated library book lacks ID
        donation = createValidDonationWithId();
        donation.getLibraryBook().setLibraryBookId("");
        result = donationService.update(donation);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Donation must contain a Library Book", result.getMessages().get(0));

        //no ISBN
        donation = createValidDonationWithId();
        donation.setIsbn(null);
        result = donationService.update(donation);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("ISBN is required", result.getMessages().get(0));

        //Missing donation date
        donation = createValidDonationWithId();
        donation.setDonationDate(null);
        result = donationService.update(donation);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Donation date is required", result.getMessages().get(0));

        //Donation date in the future
        donation = createValidDonationWithId();
        donation.setDonationDate(LocalDate.now().plusMonths(2));
        result = donationService.update(donation);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Donation date must be in the past", result.getMessages().get(0));

        //Donation ID set
        donation = createValidDonation();
        result = donationService.update(donation);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Donation ID should be set for update operation", result.getMessages().get(0));

        //Donation not found
        donation = createValidDonationWithId();
        when(donationRepository.update(donation)).thenReturn(false);
        result = donationService.update(donation);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.NOT_FOUND, result.getType());
        assertEquals("Donation with ID 123456 not found", result.getMessages().get(0));
    }

    private Donation createValidDonation(){
        Donation donation = new Donation();
        donation.setAppUserId("USERID");
        donation.setLibraryId("LIBRARYID");
        donation.setIsbn("ABCDE");
        LibraryBook libraryBook = new LibraryBook();
        libraryBook.setLibraryBookId("12345");
        donation.setLibraryBook(libraryBook);
        donation.setDonationDate(LocalDate.now().minusDays(10));
        return donation;
    }

    private Donation createValidDonationWithId(){
        Donation donation = createValidDonation();
        donation.setDonationId("123456");
        return donation;
    }
}