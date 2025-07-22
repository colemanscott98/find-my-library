package learn.library.data.mappers;

import learn.library.models.Library;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class LibraryMapper implements RowMapper<Library> {

    @Override
    public Library mapRow(ResultSet rs, int rowNum) throws SQLException {
        Library library = new Library();
        library.setLibraryId(rs.getString("library_id"));
        library.setName(rs.getString("name"));
        library.setAddress(rs.getString("address"));
        library.setLatitude(rs.getBigDecimal("latitude"));
        library.setLongitude(rs.getBigDecimal("longitude"));
        return library;
    }
}
