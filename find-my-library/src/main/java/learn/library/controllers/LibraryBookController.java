package learn.library.controllers;

import learn.library.domain.LibraryBookService;
import learn.library.domain.Result;
import learn.library.models.LibraryBook;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin()
@RequestMapping("/api/library-book")
public class LibraryBookController {

    private final LibraryBookService libraryBookService;

    public LibraryBookController(LibraryBookService libraryBookService) {
        this.libraryBookService = libraryBookService;
    }

    @GetMapping("/library/{libraryId}")
    public List<LibraryBook> findByLibraryId(@PathVariable String libraryId){
        return libraryBookService.findByLibraryId(libraryId);
    }

    @GetMapping("/{libraryBookId}")
    public ResponseEntity<LibraryBook> findByLibraryBookId(@PathVariable String libraryBookId){
        LibraryBook libraryBook = libraryBookService.findByLibraryBookId(libraryBookId);
        if(libraryBook == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(libraryBook);
    }

    @PostMapping
    public ResponseEntity<Object> add(@RequestBody LibraryBook libraryBook){
        Result<LibraryBook> result = libraryBookService.add(libraryBook);
        if(result.isSuccess()){
            return new ResponseEntity<>(result.getPayload(), HttpStatus.CREATED);
        }
        return new ResponseEntity<>(result.getMessages(), HttpStatus.BAD_REQUEST);
    }

    @PutMapping("/{libraryBookId}")
    public ResponseEntity<Object> update(@PathVariable String libraryBookId, @RequestBody LibraryBook libraryBook){
        if(!libraryBook.getLibraryBookId().equals(libraryBookId)){
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
        Result<LibraryBook> result = libraryBookService.update(libraryBook);
        if(result.isSuccess()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(result.getMessages(), HttpStatus.BAD_REQUEST);
    }

    @DeleteMapping("/{libraryBookId}")
    public ResponseEntity<Void> deleteById(@PathVariable String libraryBookId){
        if(libraryBookService.deleteById(libraryBookId)){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
