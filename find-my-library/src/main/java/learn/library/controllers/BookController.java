package learn.library.controllers;

import learn.library.domain.BookService;
import learn.library.domain.GoogleBooksService;
import learn.library.domain.Result;
import learn.library.models.Book;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin()
@RequestMapping("/api/book")
public class BookController {

    private final BookService bookService;
    private final GoogleBooksService googleBooksService;

    public BookController(BookService bookService, GoogleBooksService googleBooksService){
        this.bookService = bookService;
        this.googleBooksService = googleBooksService;
    }

    @GetMapping
    public List<Book> findAll(){
        return bookService.findAll();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Book>> searchBooks(@RequestParam(name="q") String q) throws Exception {
        List<Book> data = googleBooksService.searchBooks(q);
        return ResponseEntity.ok(data);
    }

    @GetMapping("/{isbn}")
    public ResponseEntity<Book> findByIsbn(@PathVariable String isbn){
        Book book = bookService.findByIsbn(isbn);
        if(book == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(book);
    }

    @PostMapping
    public ResponseEntity<Object> add(@RequestBody Book book){
        Result<Book> result = bookService.add(book);
        if(result.isSuccess()){
            return new ResponseEntity<>(result.getPayload(), HttpStatus.CREATED);
        }
        return ErrorResponse.build(result);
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
        return ErrorResponse.build(result);
    }

    @DeleteMapping("/{bookId}")
    public ResponseEntity<Void> deleteById(@PathVariable String bookId){
        if(bookService.deleteById(bookId)){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
