package learn.library.data;

import learn.library.models.Book;
import learn.library.models.Library;
import learn.library.models.LibraryBook;
import learn.library.models.Status;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class LibraryBookJdbcTemplateRepositoryTest {

    @Autowired
    LibraryBookJdbcTemplateRepository repository;

    @Autowired
    KnownGoodState knownGoodState;

    @BeforeEach
    void setup() { knownGoodState.set();}

    @Test
    void findById() {
        LibraryBook lb = makeLibraryBook();
        LibraryBook add = repository.add(lb);
        assertNotNull(add);

        LibraryBook actual = repository.findById(add.getLibraryBookId());
        assertNotNull(actual);
    }

    @Test
    void findByLibraryId() {
        List<LibraryBook> all = repository.findByLibraryId("d77a60c5-9438-4616-bcf3-dcdee81ef151");
        assertNotNull(all);
    }

    @Test
    void findByBookId() {
        LibraryBook lb = makeLibraryBook();
        LibraryBook add = repository.add(lb);
        assertNotNull(add);

        LibraryBook actual = repository.findById(add.getLibraryBookId());
        assertNotNull(actual);
    }

    @Test
    void shouldAdd() {
        LibraryBook lb = makeLibraryBook();
        LibraryBook actual = repository.add(lb);

        assertNotNull(actual);
        assertEquals(lb, actual);
    }

    @Test
    void update() {
        LibraryBook lb = repository.add(makeLibraryBook());
        lb.setAddedOn(LocalDate.now().plusDays(1));
        assertTrue(repository.update(lb));

        LibraryBook actual = repository.findById(lb.getLibraryBookId());
        assertEquals(lb.getLibraryBookId(), actual.getLibraryBookId());
    }

    @Test
    void deleteById() {
        LibraryBook lb = makeLibraryBook();
        LibraryBook actual = repository.add(lb);

        assertTrue(repository.deleteById(actual.getLibraryBookId()));
        assertFalse(repository.deleteById(actual.getLibraryBookId()));
    }

    LibraryBook makeLibraryBook() {
        LibraryBook lb = new LibraryBook();
        lb.setStatus(Status.AVAILABLE);

        Book book = new Book();
        book.setAuthor("AT");
        book.setTitle("Title");
        lb.setBook(book);

        Library library = new Library();
        library.setName("test");
        lb.setLibrary(library);

        lb.setAddedOn(LocalDate.now());

        return lb;
    }
}