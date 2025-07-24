package learn.library.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import learn.library.domain.CheckoutService;
import learn.library.domain.Result;
import learn.library.domain.ResultType;
import learn.library.models.Book;
import learn.library.models.Checkout;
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
class CheckoutControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockBean
    CheckoutService checkoutService;

    @Autowired
    ObjectMapper objectMapper;

    private Checkout checkout;
    private Library mainLibrary;
    private Book bookOne;
    private LibraryBook libraryBook;

    @BeforeEach
    void setUp() {
        mainLibrary = new Library(
                "123e4567-e89b-12d3-a456-426614174000",
                "Main Library",
                "123 Main St",
                BigDecimal.valueOf(28.415938),
                BigDecimal.valueOf(-81.342027)
        );

        bookOne = new Book(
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
                bookOne,
                Status.AVAILABLE,
                LocalDate.now()
        );

        checkout = new Checkout(
                "423e4567-e89b-12d3-a456-426614174003",
                "user123",
                libraryBook,
                LocalDate.now()
        );
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldFindById() throws Exception {
        when(checkoutService.findById("423e4567-e89b-12d3-a456-426614174003")).thenReturn(checkout);

        mockMvc.perform(get("/api/checkout/423e4567-e89b-12d3-a456-426614174003"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.checkoutId").value("423e4567-e89b-12d3-a456-426614174003"))
                .andExpect(jsonPath("$.appUserId").value("user123"))
                .andExpect(jsonPath("$.libraryBook.libraryBookId").value("323e4567-e89b-12d3-a456-426614174002"))
                .andExpect(jsonPath("$.libraryBook.library.libraryId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$.libraryBook.library.name").value("Main Library"))
                .andExpect(jsonPath("$.libraryBook.book.bookId").value("223e4567-e89b-12d3-a456-426614174001"))
                .andExpect(jsonPath("$.libraryBook.book.isbn").value("1234567890123"))
                .andExpect(jsonPath("$.libraryBook.status").value("AVAILABLE"))
                .andExpect(jsonPath("$.checkoutDate").value(LocalDate.now().toString()));
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldReturnNotFoundForInvalidCheckoutId() throws Exception {
        when(checkoutService.findById("999e4567-e89b-12d3-a456-426614174999")).thenReturn(null);

        mockMvc.perform(get("/api/checkout/999e4567-e89b-12d3-a456-426614174999"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldFindByAppUserId() throws Exception {
        Library secondLibrary = new Library(
                "523e4567-e89b-12d3-a456-426614174004",
                "Second Library",
                "765 First St",
                BigDecimal.valueOf(39.875195),
                BigDecimal.valueOf(-82.953626)
        );

        Book bookTwo = new Book(
                "623e4567-e89b-12d3-a456-426614174005",
                "Book Two",
                "9801234151123",
                "Author Two",
                "Publisher Two",
                2021,
                "Non-Fiction",
                "An informative book"
        );

        LibraryBook libraryBookTwo = new LibraryBook(
                "723e4567-e89b-12d3-a456-426614174006",
                secondLibrary,
                bookTwo,
                Status.NOT_AVAILABLE,
                LocalDate.now()
        );

        List<Checkout> checkouts = List.of(
                checkout,
                new Checkout(
                        "823e4567-e89b-12d3-a456-426614174007",
                        "user123",
                        libraryBookTwo,
                        LocalDate.now()
                )
        );

        when(checkoutService.findByAppUserId("user123")).thenReturn(checkouts);

        mockMvc.perform(get("/api/checkout/user/user123"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].checkoutId").value("423e4567-e89b-12d3-a456-426614174003"))
                .andExpect(jsonPath("$[0].appUserId").value("user123"))
                .andExpect(jsonPath("$[0].libraryBook.libraryBookId").value("323e4567-e89b-12d3-a456-426614174002"))
                .andExpect(jsonPath("$[0].libraryBook.library.libraryId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$[0].libraryBook.book.bookId").value("223e4567-e89b-12d3-a456-426614174001"))
                .andExpect(jsonPath("$[0].libraryBook.status").value("AVAILABLE"))
                .andExpect(jsonPath("$[0].checkoutDate").value(LocalDate.now().toString()))
                .andExpect(jsonPath("$[1].checkoutId").value("823e4567-e89b-12d3-a456-426614174007"))
                .andExpect(jsonPath("$[1].appUserId").value("user123"))
                .andExpect(jsonPath("$[1].libraryBook.libraryBookId").value("723e4567-e89b-12d3-a456-426614174006"))
                .andExpect(jsonPath("$[1].libraryBook.library.libraryId").value("523e4567-e89b-12d3-a456-426614174004"))
                .andExpect(jsonPath("$[1].libraryBook.book.bookId").value("623e4567-e89b-12d3-a456-426614174005"))
                .andExpect(jsonPath("$[1].libraryBook.status").value("NOT_AVAILABLE"))
                .andExpect(jsonPath("$[1].checkoutDate").value(LocalDate.now().toString()));
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldFindByLibraryBookId() throws Exception {
        Library secondLibrary = new Library(
                "523e4567-e89b-12d3-a456-426614174004",
                "Second Library",
                "765 First St",
                BigDecimal.valueOf(39.875195),
                BigDecimal.valueOf(-82.953626)
        );

        Book bookTwo = new Book(
                "623e4567-e89b-12d3-a456-426614174005",
                "Book Two",
                "9801234151123",
                "Author Two",
                "Publisher Two",
                2021,
                "Non-Fiction",
                "An informative book"
        );

        LibraryBook libraryBookTwo = new LibraryBook(
                "723e4567-e89b-12d3-a456-426614174006",
                secondLibrary,
                bookTwo,
                Status.NOT_AVAILABLE,
                LocalDate.now()
        );

        List<Checkout> checkouts = List.of(
                checkout,
                new Checkout(
                        "823e4567-e89b-12d3-a456-426614174007",
                        "user456",
                        libraryBook,
                        LocalDate.now()
                )
        );

        when(checkoutService.findByLibraryBookId("323e4567-e89b-12d3-a456-426614174002")).thenReturn(checkouts);

        mockMvc.perform(get("/api/checkout/library-book/323e4567-e89b-12d3-a456-426614174002"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].checkoutId").value("423e4567-e89b-12d3-a456-426614174003"))
                .andExpect(jsonPath("$[0].appUserId").value("user123"))
                .andExpect(jsonPath("$[0].libraryBook.libraryBookId").value("323e4567-e89b-12d3-a456-426614174002"))
                .andExpect(jsonPath("$[0].libraryBook.library.libraryId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$[0].libraryBook.book.bookId").value("223e4567-e89b-12d3-a456-426614174001"))
                .andExpect(jsonPath("$[0].libraryBook.status").value("AVAILABLE"))
                .andExpect(jsonPath("$[0].checkoutDate").value(LocalDate.now().toString()))
                .andExpect(jsonPath("$[1].checkoutId").value("823e4567-e89b-12d3-a456-426614174007"))
                .andExpect(jsonPath("$[1].appUserId").value("user456"))
                .andExpect(jsonPath("$[1].libraryBook.libraryBookId").value("323e4567-e89b-12d3-a456-426614174002"))
                .andExpect(jsonPath("$[1].libraryBook.library.libraryId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$[1].libraryBook.book.bookId").value("223e4567-e89b-12d3-a456-426614174001"))
                .andExpect(jsonPath("$[1].libraryBook.status").value("AVAILABLE"))
                .andExpect(jsonPath("$[1].checkoutDate").value(LocalDate.now().toString()));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldAddCheckout() throws Exception {
        Result<Checkout> result = new Result<>();
        result.setPayload(checkout);
        result.setType(ResultType.SUCCESS);

        when(checkoutService.add(any(Checkout.class))).thenReturn(result);

        mockMvc.perform(post("/api/checkout")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(checkout)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.checkoutId").value("423e4567-e89b-12d3-a456-426614174003"))
                .andExpect(jsonPath("$.appUserId").value("user123"))
                .andExpect(jsonPath("$.libraryBook.libraryBookId").value("323e4567-e89b-12d3-a456-426614174002"))
                .andExpect(jsonPath("$.libraryBook.library.libraryId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$.libraryBook.book.bookId").value("223e4567-e89b-12d3-a456-426614174001"))
                .andExpect(jsonPath("$.libraryBook.status").value("AVAILABLE"))
                .andExpect(jsonPath("$.checkoutDate").value(LocalDate.now().toString()));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldNotAddInvalidCheckout() throws Exception {
        Result<Checkout> result = new Result<>();
        result.addMessage("Invalid checkout data", ResultType.BAD_REQUEST);
        when(checkoutService.add(any(Checkout.class))).thenReturn(result);

        mockMvc.perform(post("/api/checkout")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(checkout)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldUpdateCheckout() throws Exception {
        Result<Checkout> result = new Result<>();
        result.setPayload(checkout);
        result.setType(ResultType.SUCCESS);

        when(checkoutService.update(any(Checkout.class))).thenReturn(result);

        mockMvc.perform(put("/api/checkout/423e4567-e89b-12d3-a456-426614174003")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(checkout)))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldReturnConflictForMismatchedCheckoutId() throws Exception {
        Checkout mismatchedCheckout = new Checkout(
                "923e4567-e89b-12d3-a456-426614174008",
                "user123",
                libraryBook,
                LocalDate.now()
        );

        mockMvc.perform(put("/api/checkout/423e4567-e89b-12d3-a456-426614174003")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(mismatchedCheckout)))
                .andExpect(status().isConflict());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldNotUpdateInvalidCheckout() throws Exception {
        Result<Checkout> result = new Result<>();
        result.addMessage("Invalid checkout data", ResultType.BAD_REQUEST);
        when(checkoutService.update(any(Checkout.class))).thenReturn(result);

        mockMvc.perform(put("/api/checkout/423e4567-e89b-12d3-a456-426614174003")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(checkout)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldDeleteCheckout() throws Exception {
        when(checkoutService.deleteById("423e4567-e89b-12d3-a456-426614174003")).thenReturn(true);

        mockMvc.perform(delete("/api/checkout/423e4567-e89b-12d3-a456-426614174003"))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldReturnNotFoundForDeleteInvalidCheckout() throws Exception {
        when(checkoutService.deleteById("999e4567-e89b-12d3-a456-426614174999")).thenReturn(false);

        mockMvc.perform(delete("/api/checkout/999e4567-e89b-12d3-a456-426614174999"))
                .andExpect(status().isNotFound());
    }
}