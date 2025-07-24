package learn.library.domain;

import learn.library.data.LibraryRepository;
import learn.library.models.Library;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@SpringBootTest
class LibraryServiceTest {
    @Autowired
    LibraryService libraryService;

    @MockBean
    LibraryRepository libraryRepository;

    @Test
    void shouldAddValidLibrary(){
        Library library = createValidLibrary();
        Library mockOut = createValidLibraryWithId();
        when(libraryRepository.add(library)).thenReturn(mockOut);
        Result<Library> result = libraryService.add(library);
        assertTrue(result.isSuccess());
        assertEquals(ResultType.SUCCESS, result.getType());
        assertEquals(mockOut, result.getPayload());
    }

    @Test
    void shouldNotAddInvalidLibrary(){
        //null library
        Result<Library> result = libraryService.add(null);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Library cannot be null", result.getMessages().get(0));

        //Invalid name
        Library library = createValidLibrary();
        library.setName(null);
        result = libraryService.add(library);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Library name is required", result.getMessages().get(0));

        //Invalid address
        library = createValidLibrary();
        library.setAddress("");
        result = libraryService.add(library);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Library address is required", result.getMessages().get(0));

        //Null latitude
        library = createValidLibrary();
        library.setLatitude(null);
        result = libraryService.add(library);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Latitude and longitude are required", result.getMessages().get(0));

        //Null longitude
        library = createValidLibrary();
        library.setLongitude(null);
        result = libraryService.add(library);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Latitude and longitude are required", result.getMessages().get(0));

        //Invalid Latitude
        library = createValidLibrary();
        library.setLatitude(new BigDecimal("-91"));
        result = libraryService.add(library);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Latitude must be between -90° and 90°", result.getMessages().get(0));

        //Invalid Longitude
        library = createValidLibrary();
        library.setLongitude(new BigDecimal("181"));
        result = libraryService.add(library);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Longitude must be between -180° and 180°", result.getMessages().get(0));

        //ID set before add
        library = createValidLibraryWithId();
        result = libraryService.add(library);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Library ID should not be set for add operation", result.getMessages().get(0));
    }

    @Test
    void shouldUpdateValidLibrary(){
        Library library = createValidLibraryWithId();
        when(libraryRepository.update(library)).thenReturn(true);
        Result<Library> result = libraryService.update(library);
        assertTrue(result.isSuccess());
        assertEquals(ResultType.SUCCESS, result.getType());
    }

    @Test
    void shouldNotUpdateInvalidLibrary(){
        //null library
        Result<Library> result = libraryService.update(null);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Library cannot be null", result.getMessages().get(0));

        //Invalid name
        Library library = createValidLibraryWithId();
        library.setName(null);
        result = libraryService.update(library);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Library name is required", result.getMessages().get(0));

        //Invalid address
        library = createValidLibraryWithId();
        library.setAddress("");
        result = libraryService.update(library);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Library address is required", result.getMessages().get(0));

        //Null latitude
        library = createValidLibraryWithId();
        library.setLatitude(null);
        result = libraryService.update(library);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Latitude and longitude are required", result.getMessages().get(0));

        //Null longitude
        library = createValidLibraryWithId();
        library.setLongitude(null);
        result = libraryService.update(library);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Latitude and longitude are required", result.getMessages().get(0));

        //Invalid Latitude
        library = createValidLibraryWithId();
        library.setLatitude(new BigDecimal("-91"));
        result = libraryService.update(library);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Latitude must be between -90° and 90°", result.getMessages().get(0));

        //Invalid Longitude
        library = createValidLibraryWithId();
        library.setLongitude(new BigDecimal("181"));
        result = libraryService.update(library);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Longitude must be between -180° and 180°", result.getMessages().get(0));

        //ID not set before update
        library = createValidLibrary();
        result = libraryService.update(library);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.BAD_REQUEST, result.getType());
        assertEquals("Library ID should be set for update operation", result.getMessages().get(0));

        library = createValidLibraryWithId();
        when(libraryRepository.update(library)).thenReturn(false);
        result = libraryService.update(library);
        assertFalse(result.isSuccess());
        assertEquals(ResultType.NOT_FOUND, result.getType());
        assertEquals("Library with ID 12345 not found", result.getMessages().get(0));
    }

    private Library createValidLibrary(){
        Library library = new Library();
        library.setName("Valid Name");
        library.setAddress("123 Sample Street");
        library.setLatitude(BigDecimal.TEN);
        library.setLongitude(BigDecimal.ONE);
        return library;
    }

    private Library createValidLibraryWithId(){
        Library library = createValidLibrary();
        library.setLibraryId("12345");
        return library;
    }
}