package learn.library.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import learn.library.domain.BookService;
import learn.library.domain.Result;
import learn.library.domain.ResultType;
import learn.library.models.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class BookControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockBean
    BookService bookService;

    @Autowired
    ObjectMapper objectMapper;

    private Book book;

    @BeforeEach
    void setUp() {
        book = createTestBook(
                "123e4567-e89b-12d3-a456-426614174000",
                "Book One",
                "978-3-16-148410-0",
                "Author One",
                "Publisher One",
                2020,
                "Fiction",
                "A great book"
        );
    }

    private Book createTestBook(String bookId, String title, String isbn, String author, String publisher,
                                int publicationYear, String genre, String description) {
        Book book = new Book();
        book.setBookId(bookId);
        book.setTitle(title);
        book.setIsbn(isbn);
        book.setAuthor(author);
        book.setPublisher(publisher);
        book.setPublicationYear(publicationYear);
        book.setGenre(genre);
        book.setDescription(description);
        book.setLibraryBooks(new ArrayList<>());
        return book;
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldFindAllBooks() throws Exception {
        List<Book> books = List.of(
                book,
                createTestBook(
                        "223e4567-e89b-12d3-a456-426614174001",
                        "Book Two",
                        "978-1-23-456789-7",
                        "Author Two",
                        "Publisher Two",
                        2021,
                        "Non-Fiction",
                        "An informative book"
                ),
                createTestBook(
                        "323e4567-e89b-12d3-a456-426614174002",
                        "Book Three",
                        "978-0-12-345678-9",
                        "Author Three",
                        "Publisher Three",
                        2022,
                        "Sci-Fi",
                        "A sci-fi adventure"
                )
        );
        when(bookService.findAll()).thenReturn(books);

        mockMvc.perform(get("/api/book"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].bookId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$[0].title").value("Book One"))
                .andExpect(jsonPath("$[0].isbn").value("978-3-16-148410-0"))
                .andExpect(jsonPath("$[0].author").value("Author One"))
                .andExpect(jsonPath("$[0].publisher").value("Publisher One"))
                .andExpect(jsonPath("$[0].publicationYear").value(2020))
                .andExpect(jsonPath("$[0].genre").value("Fiction"))
                .andExpect(jsonPath("$[0].description").value("A great book"))
                .andExpect(jsonPath("$[0].libraryBooks").isArray())
                .andExpect(jsonPath("$[0].libraryBooks").isEmpty())
                .andExpect(jsonPath("$[1].title").value("Book Two"))
                .andExpect(jsonPath("$[2].title").value("Book Three"));

    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldFindBookByIsbn() throws Exception {
        when(bookService.findByIsbn("978-3-16-148410-0")).thenReturn(book);

        mockMvc.perform(get("/api/book/978-3-16-148410-0"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.bookId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$.title").value("Book One"))
                .andExpect(jsonPath("$.isbn").value("978-3-16-148410-0"))
                .andExpect(jsonPath("$.author").value("Author One"))
                .andExpect(jsonPath("$.publisher").value("Publisher One"))
                .andExpect(jsonPath("$.publicationYear").value(2020))
                .andExpect(jsonPath("$.genre").value("Fiction"))
                .andExpect(jsonPath("$.description").value("A great book"))
                .andExpect(jsonPath("$.libraryBooks").isArray())
                .andExpect(jsonPath("$.libraryBooks").isEmpty());
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldReturnNotFoundForInvalidIsbn() throws Exception {
        when(bookService.findByIsbn("999-9-99-999999-9")).thenReturn(null);

        mockMvc.perform(get("/api/book/999-9-99-999999-9"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldAddBook() throws Exception {
        Result<Book> result = new Result<>();
        result.setPayload(book);
        result.setType(ResultType.SUCCESS);

        when(bookService.add(any(Book.class))).thenReturn(result);

        mockMvc.perform(post("/api/book")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(book)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.bookId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$.title").value("Book One"))
                .andExpect(jsonPath("$.isbn").value("978-3-16-148410-0"))
                .andExpect(jsonPath("$.author").value("Author One"))
                .andExpect(jsonPath("$.publisher").value("Publisher One"))
                .andExpect(jsonPath("$.publicationYear").value(2020))
                .andExpect(jsonPath("$.genre").value("Fiction"))
                .andExpect(jsonPath("$.description").value("A great book"))
                .andExpect(jsonPath("$.libraryBooks").isArray())
                .andExpect(jsonPath("$.libraryBooks").isEmpty());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldNotAddInvalidBook() throws Exception {
        Result<Book> result = new Result<>();
        result.addMessage("Invalid book data", ResultType.BAD_REQUEST);
        when(bookService.add(any(Book.class))).thenReturn(result);

        mockMvc.perform(post("/api/book")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(book)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldUpdateBook() throws Exception {
        Result<Book> result = new Result<>();
        result.setPayload(book);
        result.setType(ResultType.SUCCESS);

        when(bookService.update(any(Book.class))).thenReturn(result);

        mockMvc.perform(put("/api/book/123e4567-e89b-12d3-a456-426614174000")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(book)))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldReturnConflictForMismatchedBookId() throws Exception {
        Book mismatchedBook = createTestBook(
                "223e4567-e89b-12d3-a456-426614174001",
                "Book Two",
                "978-1-23-456789-7",
                "Author Two",
                "Publisher Two",
                2021,
                "Non-Fiction",
                "An informative book"
        );

        mockMvc.perform(put("/api/book/123e4567-e89b-12d3-a456-426614174000")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(mismatchedBook)))
                .andExpect(status().isConflict());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldNotUpdateInvalidBook() throws Exception {
        Result<Book> result = new Result<>();
        result.addMessage("Invalid book data", ResultType.BAD_REQUEST);
        when(bookService.update(any(Book.class))).thenReturn(result);

        mockMvc.perform(put("/api/book/123e4567-e89b-12d3-a456-426614174000")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(book)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldDeleteBook() throws Exception {
        when(bookService.deleteById("123e4567-e89b-12d3-a456-426614174000")).thenReturn(true);

        mockMvc.perform(delete("/api/book/123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldReturnNotFoundForDeleteInvalidBook() throws Exception {
        when(bookService.deleteById("999e4567-e89b-12d3-a456-426614174999")).thenReturn(false);

        mockMvc.perform(delete("/api/book/999e4567-e89b-12d3-a456-426614174999"))
                .andExpect(status().isNotFound());
    }
}