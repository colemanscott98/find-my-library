package learn.library.domain;

import learn.library.data.LibraryRepository;
import learn.library.models.Library;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class LibraryService {

    private final LibraryRepository libraryRepository;

    public LibraryService(LibraryRepository libraryRepository) {
        this.libraryRepository = libraryRepository;
    }

    public List<Library> findAll() {
        return libraryRepository.findAll();
    }

    public Library findById(String libraryId){
        return libraryRepository.findById(libraryId);
    }

    public Result<Library> add(Library library){
        Result<Library> result = validate(library);
        if(!result.isSuccess()){
            return result;
        }
        if(!Validations.isNullOrBlank(library.getLibraryId())){
            result.addMessage("Library ID should not be set for add operation",
                    ResultType.BAD_REQUEST);
            return result;
        }
        library = libraryRepository.add(library);
        result.setPayload(library);
        return result;
    }

    public Result<Library> update(Library library){
        Result<Library> result = validate(library);
        if(!result.isSuccess()){
            return result;
        }
        if(Validations.isNullOrBlank(library.getLibraryId())){
            result.addMessage("Library ID should be set for update operation",
                    ResultType.BAD_REQUEST);
            return result;
        }
        if(!libraryRepository.update(library)){
            result.addMessage(String.format("Library with ID %s not found", library.getLibraryId()),
                    ResultType.NOT_FOUND);
        }
        return result;
    }

    public boolean deleteById(String libraryID){
        return libraryRepository.deleteById(libraryID);
    }

    private Result<Library> validate(Library library){
        Result<Library> result = new Result<>();
        if(library == null){
            result.addMessage("Library cannot be null", ResultType.BAD_REQUEST);
            return result;
        }
        if(Validations.isNullOrBlank(library.getName())){
            result.addMessage("Library name is required", ResultType.BAD_REQUEST);
        }
        if(Validations.isNullOrBlank(library.getAddress())){
            result.addMessage("Library address is required", ResultType.BAD_REQUEST);
        }
        if(library.getLatitude() == null || library.getLongitude() == null){
            result.addMessage("Latitude and longitude are required", ResultType.BAD_REQUEST);
        }
        if(!result.isSuccess()){
            return result;
        }
        if(library.getLatitude().compareTo(new BigDecimal(-90)) < 0
                || (library.getLatitude().compareTo(new BigDecimal(90)) > 0)){
            result.addMessage("Latitude must be between -90° and 90°", ResultType.BAD_REQUEST);
        }
        if(library.getLongitude().compareTo(new BigDecimal(-180)) < 0
                || (library.getLongitude().compareTo(new BigDecimal(180)) > 0)){
            result.addMessage("Longitude must be between -180° and 180°", ResultType.BAD_REQUEST);
        }
        return result;
    }
}
