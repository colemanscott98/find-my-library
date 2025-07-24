package learn.library.domain;

import learn.library.data.LibraryBookRepository;
import learn.library.models.LibraryBook;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LibraryBookService {

    private final LibraryBookRepository libraryBookRepository;

    public LibraryBookService(LibraryBookRepository libraryBookRepository) {
        this.libraryBookRepository = libraryBookRepository;
    }

    public List<LibraryBook> findByLibraryId(String libraryId){
        return libraryBookRepository.findByLibraryId(libraryId);
    }

    public LibraryBook findByLibraryBookId(String libraryBookId){
        return libraryBookRepository.findById(libraryBookId);
    }

    public Result<LibraryBook> add(LibraryBook libraryBook){
        Result<LibraryBook> result = validate(libraryBook);
        if(!result.isSuccess()){
            return result;
        }
        if(!Validations.isNullOrBlank(libraryBook.getLibraryBookId())){
            result.addMessage("Library Book ID should not be set for add operation",
                    ResultType.BAD_REQUEST);
            return result;
        }
        libraryBook = libraryBookRepository.add(libraryBook);
        result.setPayload(libraryBook);
        return result;
    }

    public Result<LibraryBook> update(LibraryBook libraryBook){
        Result<LibraryBook> result = validate(libraryBook);
        if(!result.isSuccess()){
            return result;
        }
        if(Validations.isNullOrBlank(libraryBook.getLibraryBookId())){
            result.addMessage("Library Book ID should be set for update operation",
                    ResultType.BAD_REQUEST);
            return result;
        }
        if(!libraryBookRepository.update(libraryBook)){
            result.addMessage(String.format("Library book with ID %s not found", libraryBook.getLibraryBookId()),
                    ResultType.NOT_FOUND);
        }
        return result;
    }

    public boolean deleteById(String libraryBookId){
        return libraryBookRepository.deleteById(libraryBookId);
    }

    private Result<LibraryBook> validate(LibraryBook libraryBook){
        Result<LibraryBook> result = new Result<>();
        if(libraryBook == null){
            result.addMessage("Library book cannot be null", ResultType.BAD_REQUEST);
            return result;
        }
        if(libraryBook.getLibrary() == null || Validations.isNullOrBlank(libraryBook.getLibrary().getLibraryId())){
            result.addMessage("Library is required", ResultType.BAD_REQUEST);
        }
        if(libraryBook.getBook() == null || Validations.isNullOrBlank(libraryBook.getBook().getBookId())){
            result.addMessage("Book is required", ResultType.BAD_REQUEST);
        }
        if(libraryBook.getStatus() == null){
            result.addMessage("Status is required", ResultType.BAD_REQUEST);
        }
        if(libraryBook.getAddedOn() == null){
            result.addMessage("Date added on is required", ResultType.BAD_REQUEST);
        }
        if(!result.isSuccess()){
            return result;
        }
        if(libraryBook.getAddedOn().isAfter(LocalDate.now())){
            result.addMessage("Date added on must be in the past", ResultType.BAD_REQUEST);
        }
        return result;
    }
}
