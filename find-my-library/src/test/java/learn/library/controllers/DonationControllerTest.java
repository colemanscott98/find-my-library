package learn.library.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import learn.library.domain.DonationService;
import learn.library.domain.Result;
import learn.library.domain.ResultType;
import learn.library.models.Book;
import learn.library.models.Donation;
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
class DonationControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockBean
    DonationService donationService;

    @Autowired
    ObjectMapper objectMapper;

    private Donation donation;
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
        donation = new Donation(
                "423e4567-e89b-12d3-a456-426614174003",
                "user123",
                mainLibrary.getLibraryId(),
                bookOne.getIsbn(),
                libraryBook,
                LocalDate.now()
        );
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldFindById() throws Exception {
        when(donationService.findById("423e4567-e89b-12d3-a456-426614174003")).thenReturn(donation);

        mockMvc.perform(get("/api/donation/423e4567-e89b-12d3-a456-426614174003"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.donationId").value("423e4567-e89b-12d3-a456-426614174003"))
                .andExpect(jsonPath("$.appUserId").value("user123"))
                .andExpect(jsonPath("$.libraryId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$.isbn").value("1234567890123"))
                .andExpect(jsonPath("$.libraryBook.libraryBookId").value("323e4567-e89b-12d3-a456-426614174002"))
                .andExpect(jsonPath("$.libraryBook.library.libraryId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$.libraryBook.library.name").value("Main Library"))
                .andExpect(jsonPath("$.libraryBook.book.bookId").value("223e4567-e89b-12d3-a456-426614174001"))
                .andExpect(jsonPath("$.libraryBook.book.isbn").value("1234567890123"))
                .andExpect(jsonPath("$.libraryBook.status").value("AVAILABLE"))
                .andExpect(jsonPath("$.donationDate").value(LocalDate.now().toString()));
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldReturnNotFoundForInvalidDonationId() throws Exception {
        when(donationService.findById("999e4567-e89b-12d3-a456-426614174999")).thenReturn(null);

        mockMvc.perform(get("/api/donation/999e4567-e89b-12d3-a456-426614174999"))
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

        List<Donation> donations = List.of(
                donation,
                new Donation(
                        "823e4567-e89b-12d3-a456-426614174007",
                        "user123",
                        secondLibrary.getLibraryId(),
                        bookTwo.getIsbn(),
                        libraryBookTwo,
                        LocalDate.now()
                )
        );

        when(donationService.findByAppUserId("user123")).thenReturn(donations);

        mockMvc.perform(get("/api/donation/user/user123"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].donationId").value("423e4567-e89b-12d3-a456-426614174003"))
                .andExpect(jsonPath("$[0].appUserId").value("user123"))
                .andExpect(jsonPath("$[0].libraryId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$[0].isbn").value("1234567890123"))
                .andExpect(jsonPath("$[0].libraryBook.libraryBookId").value("323e4567-e89b-12d3-a456-426614174002"))
                .andExpect(jsonPath("$[0].libraryBook.library.libraryId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$[0].libraryBook.book.bookId").value("223e4567-e89b-12d3-a456-426614174001"))
                .andExpect(jsonPath("$[0].libraryBook.status").value("AVAILABLE"))
                .andExpect(jsonPath("$[0].donationDate").value(LocalDate.now().toString()))
                .andExpect(jsonPath("$[1].donationId").value("823e4567-e89b-12d3-a456-426614174007"))
                .andExpect(jsonPath("$[1].appUserId").value("user123"))
                .andExpect(jsonPath("$[1].libraryId").value("523e4567-e89b-12d3-a456-426614174004"))
                .andExpect(jsonPath("$[1].isbn").value("9801234151123"))
                .andExpect(jsonPath("$[1].libraryBook.libraryBookId").value("723e4567-e89b-12d3-a456-426614174006"))
                .andExpect(jsonPath("$[1].libraryBook.library.libraryId").value("523e4567-e89b-12d3-a456-426614174004"))
                .andExpect(jsonPath("$[1].libraryBook.book.bookId").value("623e4567-e89b-12d3-a456-426614174005"))
                .andExpect(jsonPath("$[1].libraryBook.status").value("NOT_AVAILABLE"))
                .andExpect(jsonPath("$[1].donationDate").value(LocalDate.now().toString()));
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldFindByLibraryId() throws Exception {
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

        List<Donation> donations = List.of(
                donation,
                new Donation(
                        "823e4567-e89b-12d3-a456-426614174007",
                        "user456",
                        secondLibrary.getLibraryId(),
                        bookTwo.getIsbn(),
                        libraryBookTwo,
                        LocalDate.now()
                )
        );

        when(donationService.findByLibraryId("123e4567-e89b-12d3-a456-426614174000")).thenReturn(List.of(donation));

        mockMvc.perform(get("/api/donation/library/123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].donationId").value("423e4567-e89b-12d3-a456-426614174003"))
                .andExpect(jsonPath("$[0].appUserId").value("user123"))
                .andExpect(jsonPath("$[0].libraryId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$[0].isbn").value("1234567890123"))
                .andExpect(jsonPath("$[0].libraryBook.libraryBookId").value("323e4567-e89b-12d3-a456-426614174002"))
                .andExpect(jsonPath("$[0].libraryBook.library.libraryId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$[0].libraryBook.book.bookId").value("223e4567-e89b-12d3-a456-426614174001"))
                .andExpect(jsonPath("$[0].libraryBook.status").value("AVAILABLE"))
                .andExpect(jsonPath("$[0].donationDate").value(LocalDate.now().toString()));
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldFindByIsbn() throws Exception {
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

        List<Donation> donations = List.of(
                donation,
                new Donation(
                        "823e4567-e89b-12d3-a456-426614174007",
                        "user456",
                        secondLibrary.getLibraryId(),
                        bookTwo.getIsbn(),
                        libraryBookTwo,
                        LocalDate.now()
                )
        );

        when(donationService.findByIsbn("1234567890123")).thenReturn(List.of(donation));

        mockMvc.perform(get("/api/donation/book/1234567890123"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].donationId").value("423e4567-e89b-12d3-a456-426614174003"))
                .andExpect(jsonPath("$[0].appUserId").value("user123"))
                .andExpect(jsonPath("$[0].libraryId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$[0].isbn").value("1234567890123"))
                .andExpect(jsonPath("$[0].libraryBook.libraryBookId").value("323e4567-e89b-12d3-a456-426614174002"))
                .andExpect(jsonPath("$[0].libraryBook.library.libraryId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$[0].libraryBook.book.bookId").value("223e4567-e89b-12d3-a456-426614174001"))
                .andExpect(jsonPath("$[0].libraryBook.status").value("AVAILABLE"))
                .andExpect(jsonPath("$[0].donationDate").value(LocalDate.now().toString()));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldAddDonation() throws Exception {
        Result<Donation> result = new Result<>();
        result.setPayload(donation);
        result.setType(ResultType.SUCCESS);

        when(donationService.add(any(Donation.class))).thenReturn(result);

        mockMvc.perform(post("/api/donation")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(donation)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.donationId").value("423e4567-e89b-12d3-a456-426614174003"))
                .andExpect(jsonPath("$.appUserId").value("user123"))
                .andExpect(jsonPath("$.libraryId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$.isbn").value("1234567890123"))
                .andExpect(jsonPath("$.libraryBook.libraryBookId").value("323e4567-e89b-12d3-a456-426614174002"))
                .andExpect(jsonPath("$.libraryBook.library.libraryId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$.libraryBook.book.bookId").value("223e4567-e89b-12d3-a456-426614174001"))
                .andExpect(jsonPath("$.libraryBook.status").value("AVAILABLE"))
                .andExpect(jsonPath("$.donationDate").value(LocalDate.now().toString()));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldNotAddInvalidDonation() throws Exception {
        Result<Donation> result = new Result<>();
        result.addMessage("Invalid donation data", ResultType.BAD_REQUEST);
        when(donationService.add(any(Donation.class))).thenReturn(result);

        mockMvc.perform(post("/api/donation")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(donation)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldUpdateDonation() throws Exception {
        Result<Donation> result = new Result<>();
        result.setPayload(donation);
        result.setType(ResultType.SUCCESS);

        when(donationService.update(any(Donation.class))).thenReturn(result);

        mockMvc.perform(put("/api/donation/423e4567-e89b-12d3-a456-426614174003")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(donation)))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldReturnConflictForMismatchedDonationId() throws Exception {
        Donation mismatchedDonation = new Donation(
                "923e4567-e89b-12d3-a456-426614174008",
                "user123",
                mainLibrary.getLibraryId(),
                bookOne.getIsbn(),
                libraryBook,
                LocalDate.now()
        );

        mockMvc.perform(put("/api/donation/423e4567-e89b-12d3-a456-426614174003")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(mismatchedDonation)))
                .andExpect(status().isConflict());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldNotUpdateInvalidDonation() throws Exception {
        Result<Donation> result = new Result<>();
        result.addMessage("Invalid donation data", ResultType.BAD_REQUEST);
        when(donationService.update(any(Donation.class))).thenReturn(result);

        mockMvc.perform(put("/api/donation/423e4567-e89b-12d3-a456-426614174003")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(donation)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldDeleteDonation() throws Exception {
        when(donationService.deleteById("423e4567-e89b-12d3-a456-426614174003")).thenReturn(true);

        mockMvc.perform(delete("/api/donation/423e4567-e89b-12d3-a456-426614174003"))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldReturnNotFoundForDeleteInvalidDonation() throws Exception {
        when(donationService.deleteById("999e4567-e89b-12d3-a456-426614174999")).thenReturn(false);

        mockMvc.perform(delete("/api/donation/999e4567-e89b-12d3-a456-426614174999"))
                .andExpect(status().isNotFound());
    }
}