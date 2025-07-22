package learn.library.data;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BookJdbcTemplateRepositoryTest {

    @Autowired
    BookJdbcTemplateRepository repository;

    @Autowired
    KnownGoodState knownGoodState;

    @Test
    void shouldFindBooks() {

    }

    @Test
    void findByIsbn() {
    }

    @Test
    void add() {
    }

    @Test
    void update() {
    }

    @Test
    void deleteById() {
    }
}