package learn.library.domain;

import learn.library.models.Library;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibraryService {

    public List<Library> findAll() {
        return null;
    }

    public Library findById(String libraryId){
        return null;
    }

    public Result<Library> add(Library library){
        return null;
    }

    public Result<Library> update(Library library){
        return null;
    }

    public boolean deleteById(String libraryID){
        return false;
    }
}
