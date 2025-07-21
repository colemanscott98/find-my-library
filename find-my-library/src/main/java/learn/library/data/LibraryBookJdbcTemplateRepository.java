package learn.library.data;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;

@Repository
public class LibraryBookJdbcTemplateRepository {

    private final JdbcTemplate jdbcTemplate;

    public LibraryBookJdbcTemplateRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Transactional
    public LibraryBook findById(String libraryBookId) {
        final String sql = "select library_book_id, library_id, book_id, status_id, added_on " +
                "from library_books " +
                "where library_book_id = ?;";
        return jdbcTemplate.query(sql, this::map, libraryBookId)
                .stream()
                .findFirst()
                .orElse(null);
    }

    @Transactional
    public List<LibraryBook> findByLibraryId(String libraryId) {
        final String sql = "select library_book_id, library_id, book_id, status_id, added_on " +
                "from library_books " +
                "where library_id = ?;";
        return jdbcTemplate.query(sql, this::map, libraryId);
    }

    @Transactional
    public List<LibraryBook> findByBookId(String bookId) {
        final String sql = "select library_book_id, library_id, book_id, status_id, added_on " +
                "from library_books " +
                "where book_id = ?;";
        return jdbcTemplate.query(sql, this::map, bookId);
    }

    @Transactional
    public LibraryBook add(LibraryBook libraryBook) {
        final String sql = "insert into library_books (library_book_id, library_id, book_id, status_id, added_on) " +
                "values (?, ?, ?, ?, ?);";

        KeyHolder keyHolder = new GeneratedKeyHolder();
        int rowsAffected = jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, libraryBook.getLibraryBookId()); // UUID string
            ps.setString(2, libraryBook.getLibraryId());
            ps.setString(3, libraryBook.getBookId());
            ps.setInt(4, libraryBook.getStatusId());
            ps.setDate(5, Date.valueOf(libraryBook.getAddedOn()));
            return ps;
        }, keyHolder);

        if (rowsAffected <= 0) {
            return null;
        }

        return libraryBook;
    }

    @Transactional
    public boolean update(LibraryBook libraryBook) {
        final String sql = "update library_books set " +
                "library_id = ?, book_id = ?, status_id = ?, added_on = ? " +
                "where library_book_id = ?;";

        return jdbcTemplate.update(sql,
                libraryBook.getLibraryId(),
                libraryBook.getBookId(),
                libraryBook.getStatusId(),
                Date.valueOf(libraryBook.getAddedOn()),
                libraryBook.getLibraryBookId()) > 0;
    }

    @Transactional
    public boolean deleteById(String libraryBookId) {
        return jdbcTemplate.update("delete from library_books where library_book_id = ?;", libraryBookId) > 0;
    }

    // Mappers in separate class - Map Row to LibraryBook, Map row to Book, Map Row to Libary



}
