package learn.library.data;

import learn.library.models.Book;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface BookRepository {
    @Transactional
    List<Book> findAll();

    @Transactional
    Book findByIsbn(String isbn);

    @Transactional
    Book add(Book book);

    @Transactional
    boolean update(Book book);

    @Transactional
    boolean deleteById(String bookId);
}
