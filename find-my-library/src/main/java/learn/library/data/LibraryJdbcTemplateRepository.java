package learn.library.data;

import learn.library.data.mappers.BookMapper;
import learn.library.data.mappers.LibraryBookMapper;
import learn.library.data.mappers.LibraryMapper;
import learn.library.models.Library;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class LibraryJdbcTemplateRepository implements LibraryRepository {

    private final JdbcTemplate jdbcTemplate;
    private final LibraryMapper libraryMapper;

    public LibraryJdbcTemplateRepository(JdbcTemplate jdbcTemplate, LibraryMapper libraryMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.libraryMapper = libraryMapper;
    }

    @Transactional
    @Override
    public List<Library> findAll() {
        final String sql = "select library_id, name, address, latitude, longitude " +
                "from libraries;";
        List<Library> libraries = jdbcTemplate.query(sql, libraryMapper);
        libraries.forEach(this::addBooks);
        return libraries;
    }

    @Transactional
    @Override
    public Library findById(String libraryId) {
        final String sql = "select library_id, name, address, latitude, longitude " +
                "from libraries " +
                "where library_id = ?;";

        Library library = jdbcTemplate.query(sql, libraryMapper, libraryId)
                .stream()
                .findFirst()
                .orElse(null);

        if (library != null) {
            addBooks(library);
        }

        return library;
    }

    @Transactional
    @Override
    public Library add(Library library) {
        final String sql = "insert into libraries (library_id, name, address, latitude, longitude) " +
                "values (?, ?, ?, ?, ?);";

        KeyHolder keyHolder = new GeneratedKeyHolder();
        int rowsAffected = jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, library.getLibraryId()); // Assuming libraryId is a UUID string
            ps.setString(2, library.getName());
            ps.setString(3, library.getAddress());
            ps.setBigDecimal(4, library.getLatitude());
            ps.setBigDecimal(5, library.getLongitude());
            return ps;
        }, keyHolder);

        if (rowsAffected <= 0) {
            return null;
        }

        return library;
    }

    @Transactional
    @Override
    public boolean update(Library library) {
        final String sql = "update libraries set " +
                "name = ?, address = ?, latitude = ?, longitude = ? " +
                "where library_id = ?;";

        return jdbcTemplate.update(sql,
                library.getName(),
                library.getAddress(),
                library.getLatitude(),
                library.getLongitude(),
                library.getLibraryId()) > 0;
    }

    @Transactional
    @Override
    public boolean deleteById(String libraryId) {

        jdbcTemplate.update("delete from library_books where library_id = ?;", libraryId);

        return jdbcTemplate.update("delete from libraries where library_id = ?;", libraryId) > 0;
    }

    // Mappers in separate class - Map Row to Library, Row to Book

    private void addBooks(Library library) {
        // TODO
    }
}
