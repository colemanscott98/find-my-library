package learn.library.domain;

import com.google.api.services.books.v1.Books;
import com.google.api.services.books.v1.model.Volume;
import com.google.api.services.books.v1.model.Volumes;
import learn.library.models.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class GoogleBooksServiceTest {

    @Mock
    private Books booksClient;

    @Mock
    private Books.Volumes volumes;

    @Mock
    private Books.Volumes.List volumesList;

    @InjectMocks
    private GoogleBooksService googleBooksService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        googleBooksService = new GoogleBooksService(booksClient, "test-api-key");
    }

    @Test
    void shouldSearchBookSuccess() throws Exception {
        // Mock API response
        Volumes mockVolumes = new Volumes();
        Volume mockVolume = new Volume();
        Volume.VolumeInfo volumeInfo = new Volume.VolumeInfo();
        volumeInfo.setTitle("Harry Potter and the Sorcerer's Stone");
        volumeInfo.setAuthors(List.of("J.K. Rowling"));
        volumeInfo.setIndustryIdentifiers(List.of(
                new Volume.VolumeInfo.IndustryIdentifiers().setType("ISBN_13").setIdentifier("9780590353427")
        ));
        volumeInfo.setPublisher("Scholastic");
        volumeInfo.setPublishedDate("1998");
        volumeInfo.setCategories(List.of("Fiction"));
        volumeInfo.setDescription("A magical adventure");
        mockVolume.setVolumeInfo(volumeInfo);
        mockVolumes.setItems(List.of(mockVolume));

        // Mock API client behavior
        when(booksClient.volumes()).thenReturn(volumes);
        when(volumes.list("harry potter")).thenReturn(volumesList);
        when(volumesList.setKey("test-api-key")).thenReturn(volumesList);
        when(volumesList.execute()).thenReturn(mockVolumes);

        // Call the service
        List<Book> books = googleBooksService.searchBooks("harry potter");

        // Verify results
        assertEquals(1, books.size());
        Book book = books.get(0);
        assertEquals("Harry Potter and the Sorcerer's Stone", book.getTitle());
        assertEquals("J.K. Rowling", book.getAuthor());
        assertEquals("9780590353427", book.getIsbn());
        assertEquals("Scholastic", book.getPublisher());
        assertEquals(1998, book.getPublicationYear());
        assertEquals("Fiction", book.getGenre());
        assertEquals("A magical adventure", book.getDescription());

        // Verify API call
        verify(volumesList).execute();
    }

    @Test
    void shouldReturnNoResults() throws Exception {
        // Mock empty response
        Volumes mockVolumes = new Volumes();
        mockVolumes.setItems(null);
        when(booksClient.volumes()).thenReturn(volumes);
        when(volumes.list("invalid query")).thenReturn(volumesList);
        when(volumesList.setKey("test-api-key")).thenReturn(volumesList);
        when(volumesList.execute()).thenReturn(mockVolumes);

        // Call the service
        List<Book> books = googleBooksService.searchBooks("invalid query");

        // Verify empty result
        assertTrue(books.isEmpty());
        verify(volumesList).execute();
    }
}