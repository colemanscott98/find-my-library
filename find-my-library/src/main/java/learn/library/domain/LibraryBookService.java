package learn.library.domain;

import learn.library.data.LibraryBookRepository;
import learn.library.models.LibraryBook;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibraryBookService {

    private LibraryBookRepository libraryBookRepository;

    public LibraryBookService(LibraryBookRepository libraryBookRepository) {
        this.libraryBookRepository = libraryBookRepository;
    }

    public List<LibraryBook> findByLibraryId(String libraryId){
        return null;
    }

    public LibraryBook findByLibraryBookId(String libraryBookId){
        return null;
    }

    public Result<LibraryBook> add(LibraryBook libraryBook){
        return null;
    }

    public Result<LibraryBook> update(LibraryBook libraryBook){
        return null;
    }

    public boolean deleteById(String libraryBookId){
        return false;
    }
}
