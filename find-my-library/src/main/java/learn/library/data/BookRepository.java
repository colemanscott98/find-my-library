package learn.library.data;

import learn.library.models.Book;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface BookRepository {

    List<Book> findAll();

    @Transactional
    Book findByIsbn(String isbn);

    Book add(Book book);

    boolean update(Book book);

    @Transactional
    boolean deleteById(String bookId);
}
