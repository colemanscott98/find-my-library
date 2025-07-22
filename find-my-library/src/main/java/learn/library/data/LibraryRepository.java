package learn.library.data;

import learn.library.models.Library;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface LibraryRepository {
    @Transactional
    List<Library> findAll();

    @Transactional
    Library findById(String libraryId);

    @Transactional
    Library add(Library library);

    @Transactional
    boolean update(Library library);

    @Transactional
    boolean deleteById(String libraryId);
}
