package learn.library.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import learn.library.domain.LibraryBookService;
import learn.library.domain.Result;
import learn.library.domain.ResultType;
import learn.library.models.Book;
import learn.library.models.Library;
import learn.library.models.LibraryBook;
import learn.library.models.Status;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class LibraryBookControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockBean
    LibraryBookService libraryBookService;

    @Autowired
    ObjectMapper objectMapper;

    private LibraryBook libraryBook;
    private Library mainLibrary;
    private Book book1;

    @BeforeEach
    void setUp() {
        mainLibrary = new Library(
                "123e4567-e89b-12d3-a456-426614174000",
                "Main Library",
                "123 Main St",
                BigDecimal.valueOf(28.415938),
                BigDecimal.valueOf(-81.342027)
        );
        book1 = new Book(
                "223e4567-e89b-12d3-a456-426614174001",
                "Book One",
                "1234567890123",
                "Author One",
                "Publisher One",
                2020,
                "Fiction",
                "A great book"
        );
        libraryBook = new LibraryBook(
                "323e4567-e89b-12d3-a456-426614174002",
                mainLibrary,
                book1,
                Status.AVAILABLE,
                LocalDate.now()
        );
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldFindByLibraryId() throws Exception {
        Library secondLibrary = new Library(
                "423e4567-e89b-12d3-a456-426614174003",
                "Second Library",
                "765 First St",
                BigDecimal.valueOf(39.875195),
                BigDecimal.valueOf(-82.953626)
        );
        Library secretLibrary = new Library(
                "523e4567-e89b-12d3-a456-426614174004",
                "Secret Library",
                "1800 Temple Lane",
                BigDecimal.valueOf(38.986693),
                BigDecimal.valueOf(-104.807186)
        );
        Book book2 = new Book(
                "623e4567-e89b-12d3-a456-426614174005",
                "Book Two",
                "9801234151123",
                "Author Two",
                "Publisher Two",
                2021,
                "Non-Fiction",
                "An informative book"
        );
        Book book3 = new Book(
                "723e4567-e89b-12d3-a456-426614174006",
                "Book Three",
                "2134125970017",
                "Author Three",
                "Publisher Three",
                2022,
                "Sci-Fi",
                "A sci-fi adventure"
        );

        List<LibraryBook> libraryBooks = List.of(
                libraryBook,
                new LibraryBook(
                        "823e4567-e89b-12d3-a456-426614174007",
                        secondLibrary,
                        book2,
                        Status.NOT_AVAILABLE,
                        LocalDate.now()
                ),
                new LibraryBook(
                        "923e4567-e89b-12d3-a456-426614174008",
                        secretLibrary,
                        book3,
                        Status.NOT_AVAILABLE,
                        LocalDate.now()
                )
        );

        when(libraryBookService.findByLibraryId("123e4567-e89b-12d3-a456-426614174000")).thenReturn(List.of(libraryBook));

        mockMvc.perform(get("/api/library-book/library/123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].libraryBookId").value("323e4567-e89b-12d3-a456-426614174002"))
                .andExpect(jsonPath("$[0].library.libraryId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$[0].library.name").value("Main Library"))
                .andExpect(jsonPath("$[0].library.address").value("123 Main St"))
                .andExpect(jsonPath("$[0].library.latitude").value(28.415938))
                .andExpect(jsonPath("$[0].library.longitude").value(-81.342027))
                .andExpect(jsonPath("$[0].library.libraryBooks").isArray())
                .andExpect(jsonPath("$[0].library.libraryBooks").isEmpty())
                .andExpect(jsonPath("$[0].book.bookId").value("223e4567-e89b-12d3-a456-426614174001"))
                .andExpect(jsonPath("$[0].book.title").value("Book One"))
                .andExpect(jsonPath("$[0].book.isbn").value("1234567890123"))
                .andExpect(jsonPath("$[0].book.author").value("Author One"))
                .andExpect(jsonPath("$[0].book.publisher").value("Publisher One"))
                .andExpect(jsonPath("$[0].book.publicationYear").value(2020))
                .andExpect(jsonPath("$[0].book.genre").value("Fiction"))
                .andExpect(jsonPath("$[0].book.description").value("A great book"))
                .andExpect(jsonPath("$[0].book.libraryBooks").isArray())
                .andExpect(jsonPath("$[0].book.libraryBooks").isEmpty())
                .andExpect(jsonPath("$[0].status").value("AVAILABLE"))
                .andExpect(jsonPath("$[0].addedOn").value(LocalDate.now().toString()));
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldFindByLibraryBookId() throws Exception {
        when(libraryBookService.findByLibraryBookId("323e4567-e89b-12d3-a456-426614174002")).thenReturn(libraryBook);

        mockMvc.perform(get("/api/library-book/323e4567-e89b-12d3-a456-426614174002"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.libraryBookId").value("323e4567-e89b-12d3-a456-426614174002"))
                .andExpect(jsonPath("$.library.libraryId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$.library.name").value("Main Library"))
                .andExpect(jsonPath("$.library.address").value("123 Main St"))
                .andExpect(jsonPath("$.library.latitude").value(28.415938))
                .andExpect(jsonPath("$.library.longitude").value(-81.342027))
                .andExpect(jsonPath("$.library.libraryBooks").isArray())
                .andExpect(jsonPath("$.library.libraryBooks").isEmpty())
                .andExpect(jsonPath("$.book.bookId").value("223e4567-e89b-12d3-a456-426614174001"))
                .andExpect(jsonPath("$.book.title").value("Book One"))
                .andExpect(jsonPath("$.book.isbn").value("1234567890123"))
                .andExpect(jsonPath("$.book.author").value("Author One"))
                .andExpect(jsonPath("$.book.publisher").value("Publisher One"))
                .andExpect(jsonPath("$.book.publicationYear").value(2020))
                .andExpect(jsonPath("$.book.genre").value("Fiction"))
                .andExpect(jsonPath("$.book.description").value("A great book"))
                .andExpect(jsonPath("$.book.libraryBooks").isArray())
                .andExpect(jsonPath("$.book.libraryBooks").isEmpty())
                .andExpect(jsonPath("$.status").value("AVAILABLE"))
                .andExpect(jsonPath("$.addedOn").value(LocalDate.now().toString()));
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldReturnNotFoundForInvalidLibraryBookId() throws Exception {
        when(libraryBookService.findByLibraryBookId("999e4567-e89b-12d3-a456-426614174999")).thenReturn(null);

        mockMvc.perform(get("/api/library-book/999e4567-e89b-12d3-a456-426614174999"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldAddLibraryBook() throws Exception {
        Result<LibraryBook> result = new Result<>();
        result.setPayload(libraryBook);
        result.setType(ResultType.SUCCESS);

        when(libraryBookService.add(any(LibraryBook.class))).thenReturn(result);

        mockMvc.perform(post("/api/library-book")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(libraryBook)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.libraryBookId").value("323e4567-e89b-12d3-a456-426614174002"))
                .andExpect(jsonPath("$.library.libraryId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$.library.name").value("Main Library"))
                .andExpect(jsonPath("$.library.address").value("123 Main St"))
                .andExpect(jsonPath("$.library.latitude").value(28.415938))
                .andExpect(jsonPath("$.library.longitude").value(-81.342027))
                .andExpect(jsonPath("$.library.libraryBooks").isArray())
                .andExpect(jsonPath("$.library.libraryBooks").isEmpty())
                .andExpect(jsonPath("$.book.bookId").value("223e4567-e89b-12d3-a456-426614174001"))
                .andExpect(jsonPath("$.book.title").value("Book One"))
                .andExpect(jsonPath("$.book.isbn").value("1234567890123"))
                .andExpect(jsonPath("$.book.author").value("Author One"))
                .andExpect(jsonPath("$.book.publisher").value("Publisher One"))
                .andExpect(jsonPath("$.book.publicationYear").value(2020))
                .andExpect(jsonPath("$.book.genre").value("Fiction"))
                .andExpect(jsonPath("$.book.description").value("A great book"))
                .andExpect(jsonPath("$.book.libraryBooks").isArray())
                .andExpect(jsonPath("$.book.libraryBooks").isEmpty())
                .andExpect(jsonPath("$.status").value("AVAILABLE"))
                .andExpect(jsonPath("$.addedOn").value(LocalDate.now().toString()));
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldNotAddInvalidLibraryBook() throws Exception {
        Result<LibraryBook> result = new Result<>();
        result.addMessage("Invalid library book data", ResultType.BAD_REQUEST);
        when(libraryBookService.add(any(LibraryBook.class))).thenReturn(result);

        mockMvc.perform(post("/api/library-book")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(libraryBook)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldUpdateLibraryBook() throws Exception {
        Result<LibraryBook> result = new Result<>();
        result.setPayload(libraryBook);
        result.setType(ResultType.SUCCESS);

        when(libraryBookService.update(any(LibraryBook.class))).thenReturn(result);

        mockMvc.perform(put("/api/library-book/323e4567-e89b-12d3-a456-426614174002")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(libraryBook)))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldReturnConflictForMismatchedLibraryBookId() throws Exception {
        LibraryBook mismatchedLibraryBook = new LibraryBook(
                "923e4567-e89b-12d3-a456-426614174008",
                mainLibrary,
                book1,
                Status.NOT_AVAILABLE,
                LocalDate.now()
        );

        mockMvc.perform(put("/api/library-book/323e4567-e89b-12d3-a456-426614174002")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(mismatchedLibraryBook)))
                .andExpect(status().isConflict());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldNotUpdateInvalidLibraryBook() throws Exception {
        Result<LibraryBook> result = new Result<>();
        result.addMessage("Invalid library book data", ResultType.BAD_REQUEST);
        when(libraryBookService.update(any(LibraryBook.class))).thenReturn(result);

        mockMvc.perform(put("/api/library-book/323e4567-e89b-12d3-a456-426614174002")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(libraryBook)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldDeleteForCheckoutForUserLibraryBook() throws Exception {
        when(libraryBookService.deleteById("323e4567-e89b-12d3-a456-426614174002")).thenReturn(true);

        mockMvc.perform(delete("/api/library-book/323e4567-e89b-12d3-a456-426614174002"))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldReturnNotFoundForDeleteInvalidLibraryBook() throws Exception {
        when(libraryBookService.deleteById("999e4567-e89b-12d3-a456-426614174999")).thenReturn(false);

        mockMvc.perform(delete("/api/library-book/999e4567-e89b-12d3-a456-426614174999"))
                .andExpect(status().isNotFound());
    }
}