package learn.library.data.mappers;

import learn.library.models.Book;
import learn.library.models.Library;
import learn.library.models.LibraryBook;
import learn.library.models.Status;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class LibraryBookMapper implements RowMapper<LibraryBook> {

    private final BookMapper bookMapper = new BookMapper();
    private final LibraryMapper libraryMapper = new LibraryMapper();

    @Override
    public LibraryBook mapRow(ResultSet rs, int i) throws SQLException {
        LibraryBook libraryBook = new LibraryBook();
        libraryBook.setLibraryBookId(rs.getString("library_book_id"));

        Book book = bookMapper.mapRow(rs, i);
        libraryBook.setBook(book);

        Library library = libraryMapper.mapRow(rs,i);
        libraryBook.setLibrary(library);

        int statusId = rs.getInt("status_id");
        libraryBook.setStatus(mapStatus(statusId));

        return libraryBook;
    }

    private Status mapStatus(int statusId) {
        switch (statusId) {
            case 1:
                return Status.AVAILABLE;
            case 2:
                return Status.NOT_AVAILABLE;
            default: throw new IllegalArgumentException("Unknown status_id: " + statusId);
        }
    }
}
