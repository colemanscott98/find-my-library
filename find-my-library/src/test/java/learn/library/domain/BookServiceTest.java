package learn.library.domain;

import learn.library.data.BookRepository;
import learn.library.models.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@SpringBootTest
class BookServiceTest {
    @Autowired
    BookService bookService;

    @MockBean
    BookRepository bookRepository;

    @Test
    void shouldAddValidBook(){
        Book book = createValidBook();
        Book mockOut = createValidBook();
        mockOut.setBookId("1234");
        when(bookRepository.add(book)).thenReturn(mockOut);

        Result<Book> result = bookService.add(book);
        assertTrue(result.isSuccess());
        assertEquals(ResultType.SUCCESS, result.getType());
        assertEquals(result.getPayload(), mockOut);
    }

    @Test
    void shouldNotAddInvalidBooks(){
        //null book
        Result<Book> result = bookService.add(null);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Book cannot be null", result.getMessages().get(0));
        //missing title
        Book book = createValidBook();
        book.setTitle("");
        result = bookService.add(book);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Title is required", result.getMessages().get(0));

        //missing ISBN
        book = createValidBook();
        book.setIsbn(null);
        result = bookService.add(book);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("ISBN is required", result.getMessages().get(0));

        //missing author
        book = createValidBook();
        book.setAuthor("");
        result = bookService.add(book);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Author is required", result.getMessages().get(0));

        //future publication year
        book = createValidBook();
        book.setPublicationYear(3000);
        result = bookService.add(book);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Publication year must be in the past", result.getMessages().get(0));

        //duplicate ISBN
        book = createValidBook();
        Book mockOut = createValidBook();
        mockOut.setBookId("12345");
        when(bookRepository.findByIsbn("12345")).thenReturn(mockOut);
        result = bookService.add(book);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("ISBN must be unique", result.getMessages().get(0));

        //ID should not be set when adding
        book = createValidBookWithId();
        result = bookService.add(book);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Book ID should not be set for add operation", result.getMessages().get(0));
    }

    @Test
    void shouldUpdateValidBooks(){
        Book book = createValidBookWithId();
        when(bookRepository.update(book)).thenReturn(true);

        Result<Book> result = bookService.update(book);
        assertTrue(result.isSuccess());
        assertEquals(ResultType.SUCCESS, result.getType());

        //duplicate ISBN is allowed if it's in the book being updated
        book = createValidBookWithId();
        Book mockOut = book = createValidBookWithId();
        when(bookRepository.findByIsbn("12345")).thenReturn(mockOut);
        when(bookRepository.update(book)).thenReturn(true);

        result = bookService.update(book);
        assertTrue(result.isSuccess());
        assertEquals(ResultType.SUCCESS, result.getType());
    }

    @Test
    void shouldNotUpdateInvalidBooks(){
        //missing title
        Book book = createValidBookWithId();
        book.setTitle("");
        Result<Book> result = bookService.update(book);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Title is required", result.getMessages().get(0));

        //missing ISBN
        book = createValidBookWithId();
        book.setIsbn(null);
        result = bookService.update(book);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("ISBN is required", result.getMessages().get(0));

        //missing author
        book = createValidBookWithId();
        book.setAuthor("");
        result = bookService.update(book);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Author is required", result.getMessages().get(0));

        //future publication year
        book = createValidBookWithId();
        book.setPublicationYear(3000);
        result = bookService.update(book);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Publication year must be in the past", result.getMessages().get(0));

        //duplicate ISBN that isn't the book being updated
        book = createValidBookWithId();
        book.setIsbn("DUPLICATE");
        Book mockOut = createValidBook();
        mockOut.setBookId("6789");
        mockOut.setIsbn("DUPLICATE");
        when(bookRepository.findByIsbn("DUPLICATE")).thenReturn(mockOut);
        result = bookService.update(book);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("ISBN must be unique", result.getMessages().get(0));

        //ID should be set when updating
        book = createValidBook();
        result = bookService.update(book);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Book ID is required for update operation", result.getMessages().get(0));

        //book to update not found
        book = createValidBookWithId();
        when(bookRepository.update(book)).thenReturn(false);
        result = bookService.update(book);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.NOT_FOUND, result.getType());
        assertEquals("Book with ID 12345 not found", result.getMessages().get(0));
    }

    private Book createValidBook(){
        Book book = new Book();
        book.setTitle("Valid Book Title");
        book.setAuthor("Valid Author Name");
        book.setIsbn("12345");
        return book;
    }

    private Book createValidBookWithId(){
        Book book = createValidBook();
        book.setBookId("12345");
        return book;
    }
}