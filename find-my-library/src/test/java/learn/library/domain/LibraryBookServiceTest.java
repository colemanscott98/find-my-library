package learn.library.domain;

import learn.library.data.LibraryBookRepository;
import learn.library.models.Book;
import learn.library.models.Library;
import learn.library.models.LibraryBook;
import learn.library.models.Status;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.time.LocalDate;
import java.time.temporal.TemporalUnit;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@SpringBootTest
class LibraryBookServiceTest {

    @Autowired
    LibraryBookService libraryBookService;

    @MockBean
    LibraryBookRepository libraryBookRepository;

    @Test
    void shouldAddValidLibraryBook(){
        LibraryBook libraryBook = createValidLibraryBook();
        LibraryBook mockOut = createValidLibraryBook();
        mockOut.setLibraryBookId("10101");
        when(libraryBookRepository.add(libraryBook)).thenReturn(mockOut);
        
        Result<LibraryBook> result = libraryBookService.add(libraryBook);
        assertTrue(result.isSuccess());
        assertEquals(ResultType.SUCCESS, result.getType());
        assertEquals(result.getPayload(), mockOut);
    }
    
    @Test
    void shouldNotAddInvalidLibraryBooks(){
        //null library book
        Result<LibraryBook> result = libraryBookService.add(null);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Library book cannot be null", result.getMessages().get(0));

        //null book
        LibraryBook libraryBook = createValidLibraryBook();
        libraryBook.setBook(null);
        result = libraryBookService.add(libraryBook);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Book is required", result.getMessages().get(0));

        //book lacks ID
        libraryBook = createValidLibraryBook();
        libraryBook.getBook().setBookId("");
        result = libraryBookService.add(libraryBook);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Book is required", result.getMessages().get(0));

        //null library
        libraryBook = createValidLibraryBook();
        libraryBook.setLibrary(null);
        result = libraryBookService.add(libraryBook);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Library is required", result.getMessages().get(0));

        //library lacks ID
        libraryBook = createValidLibraryBook();
        libraryBook.getLibrary().setLibraryId(null);
        result = libraryBookService.add(libraryBook);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Library is required", result.getMessages().get(0));

        //null status
        libraryBook = createValidLibraryBook();
        libraryBook.setStatus(null);
        result = libraryBookService.add(libraryBook);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Status is required", result.getMessages().get(0));

        //null date added on
        libraryBook = createValidLibraryBook();
        libraryBook.setAddedOn(null);
        result = libraryBookService.add(libraryBook);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Date added on is required", result.getMessages().get(0));

        //future date added on
        libraryBook = createValidLibraryBook();
        libraryBook.setAddedOn(LocalDate.now().plusMonths(1));
        result = libraryBookService.add(libraryBook);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Date added on must be in the past", result.getMessages().get(0));

        //ID already set
        libraryBook = createValidLibraryBook();
        libraryBook.setLibraryBookId("12345");
        result = libraryBookService.add(libraryBook);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Library Book ID should not be set for add operation", result.getMessages().get(0));
    }

    @Test
    void shouldUpdateValidLibraryBook(){
        LibraryBook libraryBook = createValidLibraryBookWithId();
        when(libraryBookRepository.update(libraryBook)).thenReturn(true);
        Result<LibraryBook> result = libraryBookService.update(libraryBook);
        assertTrue(result.isSuccess());
        assertEquals(ResultType.SUCCESS, result.getType());
    }

    @Test
    void shouldNotUpdateInvalidLibraryBooks(){
        //null library book
        Result<LibraryBook> result = libraryBookService.update(null);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Library book cannot be null", result.getMessages().get(0));

        //null book
        LibraryBook libraryBook = createValidLibraryBookWithId();
        libraryBook.setBook(null);
        result = libraryBookService.update(libraryBook);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Book is required", result.getMessages().get(0));

        //book lacks ID
        libraryBook = createValidLibraryBookWithId();
        libraryBook.getBook().setBookId("");
        result = libraryBookService.update(libraryBook);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Book is required", result.getMessages().get(0));

        //null library
        libraryBook = createValidLibraryBookWithId();
        libraryBook.setLibrary(null);
        result = libraryBookService.update(libraryBook);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Library is required", result.getMessages().get(0));

        //library lacks ID
        libraryBook = createValidLibraryBookWithId();
        libraryBook.getLibrary().setLibraryId(null);
        result = libraryBookService.update(libraryBook);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Library is required", result.getMessages().get(0));

        //null status
        libraryBook = createValidLibraryBookWithId();
        libraryBook.setStatus(null);
        result = libraryBookService.update(libraryBook);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Status is required", result.getMessages().get(0));

        //null date added on
        libraryBook = createValidLibraryBookWithId();
        libraryBook.setAddedOn(null);
        result = libraryBookService.update(libraryBook);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Date added on is required", result.getMessages().get(0));

        //future date added on
        libraryBook = createValidLibraryBookWithId();
        libraryBook.setAddedOn(LocalDate.now().plusMonths(1));
        result = libraryBookService.update(libraryBook);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Date added on must be in the past", result.getMessages().get(0));

        //ID not set
        libraryBook = createValidLibraryBook();
        result = libraryBookService.update(libraryBook);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Library Book ID should be set for update operation", result.getMessages().get(0));

        libraryBook = createValidLibraryBookWithId();
        when(libraryBookRepository.update(libraryBook)).thenReturn(false);
        result = libraryBookService.update(libraryBook);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.NOT_FOUND, result.getType());
        assertEquals("Library book with ID 12345 not found", result.getMessages().get(0));
    }

    private LibraryBook createValidLibraryBook(){
        LibraryBook libraryBook = new LibraryBook();
        Library library = new Library();
        library.setLibraryId("1234");
        libraryBook.setLibrary(library);
        Book book = new Book();
        book.setBookId("6789");
        libraryBook.setBook(book);
        libraryBook.setStatus(Status.AVAILABLE);
        libraryBook.setAddedOn(LocalDate.now().minusDays(10));
        return libraryBook;
    }

    private LibraryBook createValidLibraryBookWithId(){
        LibraryBook libraryBook = createValidLibraryBook();
        libraryBook.setLibraryBookId("12345");
        return libraryBook;
    }
}