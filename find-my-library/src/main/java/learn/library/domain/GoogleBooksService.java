package learn.library.domain;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.books.v1.Books;
import com.google.api.services.books.v1.model.Volumes;
import learn.library.models.Book;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GoogleBooksService {

    @Value("${google.books.api.key}")
    String apiKey;

    private final Books booksClient;

    public GoogleBooksService() throws Exception {
        this(GoogleNetHttpTransport.newTrustedTransport());
    }

    // Constructor for testing (or dependency injection)
    public GoogleBooksService(HttpTransport httpTransport) {
        this.booksClient = new Books.Builder(
                httpTransport,
                GsonFactory.getDefaultInstance(),
                null)
                .setApplicationName("FindMyLibrary")
                .build();
    }

    // Constructor for testing with mocked Books client
    GoogleBooksService(Books booksClient, String apiKey) {
        this.booksClient = booksClient;
        this.apiKey = apiKey;
    }


    public List<Book> searchBooks(String query) throws Exception {
        // Execute search query
        Books.Volumes.List volumesList = booksClient.volumes().list(query);
        volumesList.setKey(apiKey);
        Volumes volumes = volumesList.execute();

        // Map API response to Book model
        return volumes.getItems() != null ? volumes.getItems()
                .stream()
                .map(volume -> {
                    var info = volume.getVolumeInfo();
                    Book book = new Book();
                    book.setTitle(info.getTitle());
                    book.setAuthor(String.join(", ", info.getAuthors() != null ? info.getAuthors() : List.of()));
                    book.setIsbn(info.getIndustryIdentifiers() != null ?
                            info.getIndustryIdentifiers().stream()
                                    .filter(id -> "ISBN_13".equals(id.getType()) ||
                                            "ISBN_10".equals(id.getType()))
                                    .findFirst()
                                    .map(id -> id.getIdentifier())
                                    .orElse("") : "");
                    book.setPublisher(info.getPublisher());
                    book.setPublicationYear(info.getPublishedDate() != null ?
                            Integer.parseInt(info.getPublishedDate().substring(0, 4)) : 0);
                    book.setGenre(info.getCategories() != null ?
                            String.join(", ", info.getCategories()) : "");
                    book.setDescription(info.getDescription());
                    return book;
                })
                .collect(Collectors.toList()) : List.of();
    }

    private int parsePublicationYear(String publishedDate) {
        try {
            // Handle other date formats like "2023" or "2023-05-01"
            return Integer.parseInt(publishedDate.split("-")[0]);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
