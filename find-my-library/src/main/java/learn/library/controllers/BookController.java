package learn.library.controllers;

import learn.library.domain.BookService;
import learn.library.domain.Result;
import learn.library.models.Book;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin()
@RequestMapping("api/book")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService){
        this.bookService = bookService;
    }

    @GetMapping
    public List<Book> findAll(){
        return bookService.findAll();
    }

    @GetMapping("/{isbn}")
    public ResponseEntity<Book> findByIsbn(@PathVariable String isbn){
        Book book = bookService.findByIsbn(isbn);
        if(book == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else{
            return ResponseEntity.ok(book);
        }
    }

    @PostMapping
    public ResponseEntity<Object> add(@RequestBody Book book){
        Result<Book> result = bookService.add(book);
        if(result.isSuccess()){
            return new ResponseEntity<>(result.getPayload(), HttpStatus.CREATED);
        }
        return new ResponseEntity<>(result.getMessages(), HttpStatus.BAD_REQUEST);
    }

    @PutMapping("/{bookId}")
    public ResponseEntity<Object> update(@PathVariable String bookId, @RequestBody Book book){
        if(!book.getBookId().equals(bookId)){
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
        Result<Book> result = bookService.update(book);
        if(result.isSuccess()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(result.getMessages(), HttpStatus.BAD_REQUEST);
    }

    @DeleteMapping("/{bookId}")
    public ResponseEntity<Void> deleteById(@PathVariable String bookId){
        if(bookService.deleteBookById(bookId)){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
