package learn.library.data;

import learn.library.models.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BookJdbcTemplateRepositoryTest {

    @Autowired
    BookJdbcTemplateRepository repository;

    @Autowired
    KnownGoodState knownGoodState;

    @BeforeEach
    void setup() {
        knownGoodState.set();
    }

    @Test
    void shouldFindAllBooks() {
        List<Book> books = repository.findAll();
        assertNotNull(books);
        System.out.println(books);
        assertTrue(books.size() > 0);
    }

    @Test
    void shouldFindByIsbn() {
        Book sample = repository.findByIsbn("1234567890123");
        assertEquals("Sample Book", sample.getTitle());
        assertEquals("Author Name", sample.getAuthor());
        assertEquals("Publisher", sample.getPublisher());
        assertEquals(2020, sample.getPublicationYear());
        assertEquals("Fiction", sample.getGenre());
    }

    @Test
    void shouldAddBook() {
        Book book = new Book();
        book.setBookId(UUID.randomUUID().toString());
        book.setIsbn("9780362189513");
        book.setTitle("Secret Book");
        book.setAuthor("Secret Author");

        Book added = repository.add(book);

        assertNotNull(added);
        assertEquals("Secret Book", added.getTitle());
        Book found = repository.findByIsbn("9780362189513");
        assertNotNull(found);
    }

    @Test
    void shouldUpdateBook() {
        Book book = new Book();
        book.setBookId(UUID.randomUUID().toString());
        book.setIsbn("9780362189513");
        book.setTitle("Original Title");
        book.setAuthor("Test Author");
        repository.add(book);

        book.setTitle("Updated Title");
        boolean updated = repository.update(book);

        assertTrue(updated);
        Book found = repository.findByIsbn("9780362189513");
        assertEquals("Updated Title", found.getTitle());
    }

    @Test
    void shouldDeleteBook() {
        Book book = new Book();
        book.setBookId(UUID.randomUUID().toString());
        book.setIsbn("9780362189513");
        book.setTitle("Test Book");
        book.setAuthor("Test Author");
        repository.add(book);

        boolean deleted = repository.deleteById(book.getBookId());

        assertTrue(deleted);
        assertNull(repository.findByIsbn("9780362189513"));
    }
}