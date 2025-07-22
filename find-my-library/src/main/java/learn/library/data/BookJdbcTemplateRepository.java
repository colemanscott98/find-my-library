package learn.library.data;

import learn.library.data.mappers.BookMapper;
import learn.library.data.mappers.LibraryMapper;
import learn.library.models.Book;
import learn.library.models.Library;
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
public class BookJdbcTemplateRepository implements BookRepository {

    private final JdbcTemplate jdbcTemplate;

    public BookJdbcTemplateRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Book> findAll() {
        final String sql = "select book_id, isbn, title, author, publisher, publication_year, genre, description " +
                "from books;";

        List<Book> books = jdbcTemplate.query(sql, new BookMapper());
        books.forEach(this::addLibraries);
        return books;
    }

    @Override
    @Transactional
    public Book findByIsbn(String isbn) {

        final String sql = "select book_id, isbn, title, author, publisher, publication_year, genre, description "
                + "from books "
                + "where isbn = ?;";

        Book book = jdbcTemplate.query(sql, new BookMapper(), isbn).stream().findFirst().orElse(null);

        if (book != null) {
            addLibraries(book);
        }

        return book;
    }

    @Override
    public Book add(Book book) {

        final String sql = "insert into books (book_id, isbn, title, author, publisher, publication_year, genre, description) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?);";

        KeyHolder keyHolder = new GeneratedKeyHolder();
        int rowsAffected = jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, java.util.UUID.randomUUID().toString());
            ps.setString(2, book.getIsbn());
            ps.setString(3, book.getTitle());
            ps.setString(4, book.getAuthor());
            ps.setString(5, book.getPublisher());
            ps.setInt(6, book.getPublicationYear());
            ps.setString(7, book.getGenre());
            ps.setString(8, book.getDescription());
            return ps;
        }, keyHolder);

        if (rowsAffected <= 0) {
            return null;
        }

        return book;
    }

    @Override
    public boolean update(Book book) {
        final String sql = "update books set " +
                "isbn = ?, title = ?, author = ?, publisher = ?, " +
                "publication_year = ?, genre = ?, description = ? " +
                "where book_id = ?;";

        return jdbcTemplate.update(sql,
                book.getIsbn(),
                book.getTitle(),
                book.getAuthor(),
                book.getPublisher(),
                book.getPublicationYear(),
                book.getGenre(),
                book.getDescription(),
                book.getBookId()) > 0;
    }

    @Override
    @Transactional
    public boolean deleteById(String bookId) {
        jdbcTemplate.update("delete from library_books where book_id = ?;", bookId);
        return jdbcTemplate.update("delete from books where book_id = ?;", bookId) > 0;
    }

    // Mappers in separate class - Map Row to Book and Map Row to Library

    private void addLibraries(Book book) {
        final String sql = "select l.library_id, l.name, l.address, l.latitude, l.longitude " +
                "from libraries l " +
                "join library_books lb ON l.library_id = lb.library_id " +
                "where lb.book_id = ?;";

        List<Library> libraries = jdbcTemplate.query(sql, new LibraryMapper(), book.getBookId());
        book.setLibraries(libraries);
    }
}
