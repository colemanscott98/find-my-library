package learn.library.data;

import learn.library.data.mappers.BookMapper;
import learn.library.data.mappers.LibraryBookMapper;
import learn.library.data.mappers.LibraryMapper;
import learn.library.models.LibraryBook;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.UUID;

@Repository
public class LibraryBookJdbcTemplateRepository implements LibraryBookRepository {

    private final JdbcTemplate jdbcTemplate;

    public LibraryBookJdbcTemplateRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Transactional
    @Override
    public LibraryBook findById(String libraryBookId) {
        final String sql = "select library_book_id, library_id, book_id, status_id, added_on " +
                "from library_books " +
                "where library_book_id = ?;";
        return jdbcTemplate.query(sql, new LibraryBookMapper(), libraryBookId)
                .stream()
                .findFirst()
                .orElse(null);
    }

    @Transactional
    @Override
    public List<LibraryBook> findByLibraryId(String libraryId) {
        final String sql = "select library_book_id, library_id, book_id, status_id, added_on " +
                "from library_books " +
                "where library_id = ?;";
        return jdbcTemplate.query(sql, new LibraryBookMapper(), libraryId);
    }

    @Transactional
    @Override
    public List<LibraryBook> findByBookId(String bookId) {
        final String sql = "select library_book_id, library_id, book_id, status_id, added_on " +
                "from library_books " +
                "where book_id = ?;";
        return jdbcTemplate.query(sql, new LibraryBookMapper(), bookId);
    }

    @Transactional
    @Override
    public LibraryBook add(LibraryBook libraryBook) {
        String libraryBookId = UUID.randomUUID().toString();
        libraryBook.setLibraryBookId(libraryBookId);

        final String sql = "insert into library_books (library_book_id, library_id, book_id, status_id, added_on) " +
                "values (?, ?, ?, ?, ?);";

        int rowsAffected = jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, libraryBookId);
            ps.setString(2, libraryBook.getLibrary().getLibraryId());
            ps.setString(3, libraryBook.getBook().getBookId());
            ps.setInt(4, libraryBook.getStatus().getId());
            ps.setDate(5, Date.valueOf(libraryBook.getAddedOn()));
            return ps;
        });

        if (rowsAffected <= 0) {
            return null;
        }

        return libraryBook;
    }

    @Transactional
    @Override
    public boolean update(LibraryBook libraryBook) {
        final String sql = "update library_books set " +
                "library_id = ?, book_id = ?, status_id = ?, added_on = ? " +
                "where library_book_id = ?;";

        return jdbcTemplate.update(sql,
                libraryBook.getLibrary().getLibraryId(),
                libraryBook.getBook().getBookId(),
                libraryBook.getStatus().getId(),
                Date.valueOf(libraryBook.getAddedOn()),
                libraryBook.getLibraryBookId()) > 0;
    }

    @Transactional
    @Override
    public boolean deleteById(String libraryBookId) {
        return jdbcTemplate.update("delete from library_books where library_book_id = ?;", libraryBookId) > 0;
    }
}
