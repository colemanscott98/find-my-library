package learn.library.controllers;

import learn.library.domain.LibraryService;
import learn.library.domain.Result;
import learn.library.models.Library;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin()
@RequestMapping("/api/library")
public class LibraryController {

    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService){
        this.libraryService = libraryService;
    }

    @GetMapping
    public List<Library> findAll(){
        return libraryService.findAll();
    }

    @GetMapping("/{libraryId}")
    public ResponseEntity<Library> findById(@PathVariable String libraryId){
        Library library = libraryService.findById(libraryId);
        if(library == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(library);
    }

    @PostMapping
    public ResponseEntity<Object> add(@RequestBody Library library){
        Result<Library> result = libraryService.add(library);
        if(result.isSuccess()){
            return new ResponseEntity<>(result.getPayload(), HttpStatus.CREATED);
        }
        return new ResponseEntity<>(result.getMessages(), HttpStatus.BAD_REQUEST);
    }

    @PutMapping("/{libraryId}")
    public ResponseEntity<Object> update(@PathVariable String libraryId, @RequestBody Library library){
        if(!library.getLibraryId().equals(libraryId)){
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
        Result<Library> result = libraryService.update(library);
        if(result.isSuccess()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(result.getMessages(), HttpStatus.BAD_REQUEST);
    }

    @DeleteMapping("/{libraryId}")
    public ResponseEntity<Void> deleteById(@PathVariable String libraryId){
        if(libraryService.deleteById(libraryId)){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
