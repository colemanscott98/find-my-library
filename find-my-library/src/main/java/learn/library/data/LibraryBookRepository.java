package learn.library.data;

import learn.library.models.LibraryBook;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface LibraryBookRepository {
    @Transactional
    LibraryBook findById(String libraryBookId);

    @Transactional
    List<LibraryBook> findByLibraryId(String libraryId);

    @Transactional
    List<LibraryBook> findByBookId(String bookId);

    @Transactional
    LibraryBook add(LibraryBook libraryBook);

    @Transactional
    boolean update(LibraryBook libraryBook);

    @Transactional
    boolean deleteById(String libraryBookId);
}
