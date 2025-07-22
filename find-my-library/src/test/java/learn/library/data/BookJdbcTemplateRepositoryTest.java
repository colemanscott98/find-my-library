package learn.library.data;

import learn.library.models.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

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
    void shouldFindSample() {
        Book sample = repository.findByIsbn("1234567890123");
        assertEquals("Sample Book", sample.getTitle());
        assertEquals("Author Name", sample.getAuthor());
        assertEquals("Publisher", sample.getPublisher());
        assertEquals(2020, sample.getPublicationYear());
        assertEquals("Fiction", sample.getGenre());
    }


    @Test
    void findAll() {
    }

    @Test
    void findByIsbn() {
    }

    @Test
    void add() {
    }

    @Test
    void update() {
    }

    @Test
    void deleteById() {
    }
}