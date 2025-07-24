package learn.library.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import learn.library.domain.LibraryService;
import learn.library.domain.Result;
import learn.library.domain.ResultType;
import learn.library.models.Library;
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
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class LibraryControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockBean
    LibraryService libraryService;

    @Autowired
    ObjectMapper objectMapper;

    private Library library;

    @BeforeEach
    void setUp() {
        library = new Library();
        library.setLibraryId("123e4567-e89b-12d3-a456-426614174000");
        library.setName("Main Library");
        library.setAddress("123 Main St");
        library.setLatitude(BigDecimal.valueOf(28.415938));
        library.setLongitude(BigDecimal.valueOf(-81.342027));
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldFindAllLibraries() throws Exception {
        List<Library> libraries = List.of(
                library,
                new Library("223e4567-e89b-12d3-a456-426614174001",
                        "Second Library",
                        "765 First St",
                        BigDecimal.valueOf(39.875195),
                        BigDecimal.valueOf(-82.953626)),
                new Library("323e4567-e89b-12d3-a456-426614174002",
                        "Secret Library",
                        "1800 Temple Lane",
                        BigDecimal.valueOf(38.986693),
                        BigDecimal.valueOf(-104.807186))
        );
        when(libraryService.findAll()).thenReturn(libraries);

        mockMvc.perform(get("/api/library"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].libraryId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$[0].name").value("Main Library"))
                .andExpect(jsonPath("$[0].address").value("123 Main St"))
                .andExpect(jsonPath("$[0].latitude").value(28.415938))
                .andExpect(jsonPath("$[0].longitude").value(-81.342027))
                .andExpect(jsonPath("$[1].name").value("Second Library"))
                .andExpect(jsonPath("$[2].name").value("Secret Library"));
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldFindLibraryById() throws Exception {
        when(libraryService.findById("123e4567-e89b-12d3-a456-426614174000")).thenReturn(library);

        mockMvc.perform(get("/api/library/123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.libraryId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$.name").value("Main Library"))
                .andExpect(jsonPath("$.address").value("123 Main St"))
                .andExpect(jsonPath("$.latitude").value(28.415938))
                .andExpect(jsonPath("$.longitude").value(-81.342027));
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldReturnNotFoundForInvalidLibraryId() throws Exception {
        when(libraryService.findById("999e4567-e89b-12d3-a456-426614174999")).thenReturn(null);

        mockMvc.perform(get("/api/library/999e4567-e89b-12d3-a456-426614174999"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldAddLibrary() throws Exception {
        Result<Library> result = new Result<>();
        result.setPayload(library);
        result.setType(ResultType.SUCCESS);

        when(libraryService.add(any(Library.class))).thenReturn(result);

        mockMvc.perform(post("/api/library")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(library)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.libraryId").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$.name").value("Main Library"))
                .andExpect(jsonPath("$.address").value("123 Main St"))
                .andExpect(jsonPath("$.latitude").value(28.415938))
                .andExpect(jsonPath("$.longitude").value(-81.342027));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldNotAddInvalidLibrary() throws Exception {
        Result<Library> result = new Result<>();
        result.addMessage("Invalid library data", ResultType.BAD_REQUEST);
        when(libraryService.add(any(Library.class))).thenReturn(result);

        mockMvc.perform(post("/api/library")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(library)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldUpdateLibrary() throws Exception {
        Result<Library> result = new Result<>();
        result.setPayload(library);
        result.setType(ResultType.SUCCESS);

        when(libraryService.update(any(Library.class))).thenReturn(result);

        mockMvc.perform(put("/api/library/123e4567-e89b-12d3-a456-426614174000")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(library)))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldReturnConflictForMismatchedLibraryId() throws Exception {
        Library mismatchedLibrary = new Library();
        mismatchedLibrary.setLibraryId("223e4567-e89b-12d3-a456-426614174001");
        mismatchedLibrary.setName("Second Library");
        mismatchedLibrary.setAddress("765 First St");
        mismatchedLibrary.setLatitude(BigDecimal.valueOf(39.875195));
        mismatchedLibrary.setLongitude(BigDecimal.valueOf(-82.953626));

        mockMvc.perform(put("/api/library/123e4567-e89b-12d3-a456-426614174000")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(mismatchedLibrary)))
                .andExpect(status().isConflict());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldNotUpdateInvalidLibrary() throws Exception {
        Result<Library> result = new Result<>();
        result.addMessage("Invalid library data", ResultType.BAD_REQUEST);
        when(libraryService.update(any(Library.class))).thenReturn(result);

        mockMvc.perform(put("/api/library/123e4567-e89b-12d3-a456-426614174000")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(library)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldDeleteLibrary() throws Exception {
        when(libraryService.deleteById("123e4567-e89b-12d3-a456-426614174000")).thenReturn(true);

        mockMvc.perform(delete("/api/library/123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldReturnNotFoundForDeleteInvalidLibrary() throws Exception {
        when(libraryService.deleteById("999e4567-e89b-12d3-a456-426614174999")).thenReturn(false);

        mockMvc.perform(delete("/api/library/999e4567-e89b-12d3-a456-426614174999"))
                .andExpect(status().isNotFound());
    }
}