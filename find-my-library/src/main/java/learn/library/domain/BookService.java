package learn.library.domain;

import learn.library.models.Book;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    public List<Book> findAll(){
        return null;
    }

    public Book findByIsbn(String isbn){
        return null;
    }

    public Result<Book> add(Book book){
        return null;
    }

    public Result<Book> update(Book book) {
        return null;
    }

    public boolean deleteBookById(String bookId){
        return false;
    }
}
