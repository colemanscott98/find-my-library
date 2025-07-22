package learn.library.domain;

import learn.library.data.BookRepository;
import learn.library.models.Book;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> findAll(){
        return bookRepository.findAll();
    }

    public Book findByIsbn(String isbn){
        return bookRepository.findByIsbn(isbn);
    }

    public Result<Book> add(Book book){
        Result<Book> result = validate(book);
        if(!result.isSuccess()){
            return result;
        }
        if(!Validations.isNullOrBlank(book.getBookId())){
            result.addMessage("Book ID should not be set for add operation", ResultType.BAD_REQUEST);
            return result;
        }

        book = bookRepository.add(book);
        result.setPayload(book);
        return result;
    }

    public Result<Book> update(Book book) {
        Result<Book> result = validate(book);
        if(!result.isSuccess()){
            return result;
        }
        if(Validations.isNullOrBlank(book.getBookId())){
            result.addMessage("Book ID is required for update operation", ResultType.BAD_REQUEST);
            return result;
        }

        if(!bookRepository.update(book)){
            result.addMessage(String.format("Book with ID %s not found", book.getBookId()),
                    ResultType.NOT_FOUND);
        }
        return result;
    }

    public boolean deleteById(String bookId){
        return bookRepository.deleteById(bookId);
    }

    private Result<Book> validate(Book book){
        Result<Book> result = new Result<>();
        if(book == null){
            result.addMessage("Book cannot be null", ResultType.BAD_REQUEST);
            return result;
        }
        if(Validations.isNullOrBlank(book.getTitle())){
            result.addMessage("Title is required", ResultType.BAD_REQUEST);
        }
        if(Validations.isNullOrBlank(book.getIsbn())){
            result.addMessage("ISBN is required", ResultType.BAD_REQUEST);
        }
        if(Validations.isNullOrBlank(book.getAuthor())){
            result.addMessage("Author is required", ResultType.BAD_REQUEST);
        }
        if(book.getPublicationYear() > LocalDate.now().getYear()){
            result.addMessage("Publication year must be in the past", ResultType.BAD_REQUEST);
        }
        if(!result.isSuccess()){
            return result;
        }
        //checks if there's a book with a duplicate ISBN and verifies that it isn't the book being updated
        Book possibleDuplicate = bookRepository.findByIsbn(book.getIsbn());
        if(possibleDuplicate != null && !possibleDuplicate.getBookId().equals(book.getBookId())){
            result.addMessage("ISBN must be unique", ResultType.BAD_REQUEST);
        }
        return result;
    }
}
