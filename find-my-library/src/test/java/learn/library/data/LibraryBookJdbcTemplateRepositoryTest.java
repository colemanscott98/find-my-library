package learn.library.data;

import learn.library.models.Book;
import learn.library.models.Library;
import learn.library.models.LibraryBook;
import learn.library.models.Status;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class LibraryBookJdbcTemplateRepositoryTest {

    @Autowired
    LibraryBookJdbcTemplateRepository repository;

    @Autowired
    KnownGoodState knownGoodState;

    @BeforeEach
    void setup() { knownGoodState.set();}

    final static String LIBRARY_ID = "d77a60c5-9438-4616-bcf3-dcdee81ef151";
    final static String BOOK_ID = "c36e16c3-a30a-4a56-8324-3d13f95bc413";
    final static String LIBRARY_BOOK_ID = "6456de60-ab0f-4238-b079-13785e9caf1a";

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
        LibraryBook lb = repository.findById(LIBRARY_BOOK_ID);
        lb.setStatus(Status.NOT_AVAILABLE);
        lb.setAddedOn(LocalDate.now());
        assertTrue(repository.update(lb));

        LibraryBook actual = repository.findById(LIBRARY_BOOK_ID);
        assertNotNull(actual);
    }

    @Test
    void deleteById() {
        LibraryBook lb = makeLibraryBook();
        lb.setLibraryBookId("Testtesttesttest123-698328");
        LibraryBook actual = repository.add(lb);

        assertTrue(repository.deleteById(actual.getLibraryBookId()));
        assertFalse(repository.deleteById(actual.getLibraryBookId()));
    }

    LibraryBook makeLibraryBook() {
        LibraryBook lb = new LibraryBook();
        lb.setStatus(Status.AVAILABLE);

        Book book = makeBook();
        lb.setBook(book);

        Library library = makeLibrary();
        lb.setLibrary(library);

        lb.setAddedOn(LocalDate.now());

        return lb;
    }

    Book makeBook() {
        Book book = new Book();
        book.setBookId(BOOK_ID);
        book.setTitle("Harry Potter and the Philosopher's Stone ");
        book.setAuthor("J. K. Rowling");
        book.setIsbn("1234567890123");
        book.setGenre("Fantasy");
        book.setDescription("YOURE A WIZARD HARRY");

        List<Library> libraries = new ArrayList<>();
        book.setLibraries(libraries);
        book.setPublicationYear(1997);
        book.setPublisher("Bloomsbury");

        return book;
    }

    Library makeLibrary() {
        List<LibraryBook> list = new ArrayList<>();
        Library library = new Library();
        library.setName("Test");
        library.setAddress("123 Test Pk. Dr.");
        library.setLatitude(BigDecimal.valueOf(56.4564));
        library.setLongitude(BigDecimal.valueOf(-87.23254));
        library.setLibraryId(LIBRARY_ID);
        library.setLibraryBooks(list);

        return library;
    }
}