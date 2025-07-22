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

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class LibraryJdbcTemplateRepositoryTest {

    @Autowired
    LibraryJdbcTemplateRepository repository;

    @Autowired
    KnownGoodState knownGoodState;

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

// TODO: add functionality in repository
//    @Test
//    void add() {
//        Library lib = makeLibrary();
//        Library actual = repository.add(lib);
//        assertNotNull(actual);
//
//    }

    @Test
    void update() {
        Library lib = makeLibrary();
        lib.setAddress("12345 I Am Dr.");
        lib.setLibraryId("testtesttesterteestertesr-2653-235642");
        assertTrue(repository.update(lib));

        Library actual = repository.findById("testtesttesterteestertesr-2653-235642");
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
        library.setLibraryBooks(list);
        library.setLatitude(BigDecimal.valueOf(1000));
        library.setLongitude(BigDecimal.valueOf(2000));

        return library;
    }
}
