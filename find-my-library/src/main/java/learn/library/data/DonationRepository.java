package learn.library.data;

import learn.library.models.Donation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface DonationRepository {
    @Transactional
    Donation findById(String donationId);

    @Transactional
    List<Donation> findByAppUserId(String appUserId);

    @Transactional
    List<Donation> findByLibraryId(String libraryId);

    @Transactional
    List<Donation> findByIsbn(String isbn);

    @Transactional
    Donation add(Donation donation);

    @Transactional
    boolean update(Donation donation);

    @Transactional
    boolean deleteById(String donationId);
}
