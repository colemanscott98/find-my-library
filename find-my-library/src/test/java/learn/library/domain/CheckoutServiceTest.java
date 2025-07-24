package learn.library.domain;

import learn.library.data.AppUserRepository;
import learn.library.data.CheckoutRepository;
import learn.library.models.AppUser;
import learn.library.models.Checkout;
import learn.library.models.LibraryBook;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@SpringBootTest
class CheckoutServiceTest {
    @Autowired
    CheckoutService checkoutService;
    @MockBean
    CheckoutRepository checkoutRepository;
    @MockBean
    AppUserRepository userRepository;

    @Test
    void shouldAddValidCheckout(){
        Checkout checkout = createValidCheckout();
        Checkout mockOut = createValidCheckoutWithId();
        when(checkoutRepository.add(checkout)).thenReturn(mockOut);
        when(userRepository.findByAppUserId("USERID")).thenReturn(new AppUser());
        Result<Checkout> result = checkoutService.add(checkout);
        assertTrue(result.isSuccess());
        assertEquals(ResultType.SUCCESS, result.getType());
        assertEquals(mockOut, result.getPayload());
    }

    @Test
    void shouldNotAddInvalidCheckouts(){
        when(userRepository.findByAppUserId("USERID")).thenReturn(new AppUser());
        //null checkout
        Result<Checkout> result = checkoutService.add(null);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Checkout cannot be null", result.getMessages().get(0));

        //null user
        Checkout checkout = createValidCheckout();
        checkout.setAppUserId(null);
        result = checkoutService.add(checkout);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Checkout must be attached to a valid user", result.getMessages().get(0));

        //non existing user
        checkout = createValidCheckout();
        checkout.setAppUserId("12345");
        result = checkoutService.add(checkout);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Checkout must be attached to a valid user", result.getMessages().get(0));

        //null library book
        checkout = createValidCheckout();
        checkout.setLibraryBook(null);
        result = checkoutService.add(checkout);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Checkout must contain a valid library book", result.getMessages().get(0));

        //library book lacks ID
        checkout = createValidCheckout();
        checkout.getLibraryBook().setLibraryBookId(null);
        result = checkoutService.add(checkout);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Checkout must contain a valid library book", result.getMessages().get(0));

        //null date
        checkout = createValidCheckout();
        checkout.setCheckoutDate(null);
        result = checkoutService.add(checkout);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Checkout date is required", result.getMessages().get(0));

        //date is in the future
        checkout = createValidCheckout();
        checkout.setCheckoutDate(LocalDate.now().plusMonths(2));
        result = checkoutService.add(checkout);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Checkout date must be in the past", result.getMessages().get(0));

        //id is already set
        checkout = createValidCheckoutWithId();
        result = checkoutService.add(checkout);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Checkout ID should not be set for add operation", result.getMessages().get(0));
    }

    @Test
    void shouldUpdateValidCheckout(){
        Checkout checkout = createValidCheckoutWithId();
        when(checkoutRepository.update(checkout)).thenReturn(true);
        when(userRepository.findByAppUserId("USERID")).thenReturn(new AppUser());
        Result<Checkout> result = checkoutService.update(checkout);
        assertTrue(result.isSuccess());
        assertEquals(ResultType.SUCCESS, result.getType());
    }

    @Test
    void shouldNotUpdateInvalidCheckouts(){
        when(userRepository.findByAppUserId("USERID")).thenReturn(new AppUser());
        //null checkout
        Result<Checkout> result = checkoutService.update(null);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Checkout cannot be null", result.getMessages().get(0));

        //null user
        Checkout checkout = createValidCheckoutWithId();
        checkout.setAppUserId(null);
        result = checkoutService.update(checkout);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Checkout must be attached to a valid user", result.getMessages().get(0));

        //non existing user
        checkout = createValidCheckoutWithId();
        checkout.setAppUserId("12345");
        result = checkoutService.update(checkout);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Checkout must be attached to a valid user", result.getMessages().get(0));

        //null library book
        checkout = createValidCheckoutWithId();
        checkout.setLibraryBook(null);
        result = checkoutService.update(checkout);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Checkout must contain a valid library book", result.getMessages().get(0));

        //library book lacks ID
        checkout = createValidCheckoutWithId();
        checkout.getLibraryBook().setLibraryBookId(null);
        result = checkoutService.update(checkout);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Checkout must contain a valid library book", result.getMessages().get(0));

        //null date
        checkout = createValidCheckoutWithId();
        checkout.setCheckoutDate(null);
        result = checkoutService.update(checkout);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Checkout date is required", result.getMessages().get(0));

        //date is in the future
        checkout = createValidCheckoutWithId();
        checkout.setCheckoutDate(LocalDate.now().plusMonths(2));
        result = checkoutService.update(checkout);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Checkout date must be in the past", result.getMessages().get(0));

        //id is not set
        checkout = createValidCheckout();
        result = checkoutService.update(checkout);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Checkout ID should be set for update operation", result.getMessages().get(0));

        //Checkout not found
        checkout = createValidCheckoutWithId();
        when(checkoutRepository.update(checkout)).thenReturn(false);
        result = checkoutService.update(checkout);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.NOT_FOUND, result.getType());
        assertEquals("Checkout with ID 12345 not found", result.getMessages().get(0));
    }

    private Checkout createValidCheckout(){
        Checkout checkout = new Checkout();
        checkout.setAppUserId("USERID");
        LibraryBook libraryBook = new LibraryBook();
        libraryBook.setLibraryBookId("BOOKID");
        checkout.setLibraryBook(libraryBook);
        checkout.setCheckoutDate(LocalDate.now().minusDays(10));
        return checkout;
    }

    private Checkout createValidCheckoutWithId(){
        Checkout checkout = createValidCheckout();
        checkout.setCheckoutId("12345");
        return checkout;
    }
}