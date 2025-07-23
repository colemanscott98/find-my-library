package learn.library.data;

import learn.library.models.Library;
import learn.library.models.LibraryBook;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class LibraryJdbcTemplateRepositoryTest {

    @Autowired
    LibraryJdbcTemplateRepository repository;

    @Autowired
    KnownGoodState knownGoodState;

    final static String LIBRARY_ID = "d77a60c5-9438-4616-bcf3-dcdee81ef151";


    @BeforeEach
    void setup() { knownGoodState.set();}

    @Test
    void shouldFindAllLibraries() {
        List<Library> libraries = repository.findAll();
        assertNotNull(libraries);

        assertEquals(3, libraries.size());
    }

    @Test
    void findById() {
        List<Library> libraries = repository.findAll();
        Library actual = repository.findById(libraries.get(0).getLibraryId());
        assertNotNull(actual);
        assertEquals(libraries.get(0).getName(), actual.getName());
    }

    @Test
    void add() {
        Library lib = makeLibrary();
        Library actual = repository.add(lib);
        assertNotNull(actual);

    }

    @Test
    void update() {
        Library lib = repository.findById(LIBRARY_ID);
        lib.setAddress("12345 I Am Dr.");
        assertTrue(repository.update(lib));

        Library actual = repository.findById(LIBRARY_ID);
        assertNotNull(actual);
        assertEquals("12345 I Am Dr.", actual.getAddress());
    }

    @Test
    void deleteById() {
        Library lib = makeLibrary();
        Library actual = repository.add(lib);
        assertNotNull(actual);

        assertTrue(repository.deleteById(lib.getLibraryId()));
        assertFalse(repository.deleteById(lib.getLibraryId()));
    }

    Library makeLibrary() {
        List<LibraryBook> list = new ArrayList<>();
        Library library = new Library();
        library.setName("Test");
        library.setAddress("123 Test Pk. Dr.");
        library.setLatitude(BigDecimal.valueOf(56.4564));
        library.setLongitude(BigDecimal.valueOf(-87.23254));
        library.setLibraryBooks(list);

        return library;
    }
}
