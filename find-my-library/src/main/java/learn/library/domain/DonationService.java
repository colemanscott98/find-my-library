package learn.library.domain;

import learn.library.models.Donation;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonationService {
    public Donation findById(String donationId) {
        return null;
    }

    public List<Donation> findByAppUserId(String appUserId) {
        return null;
    }

    public List<Donation> findByLibraryId(String libraryId) {
        return null;
    }

    public List<Donation> findByIsbn(String isbn) {
        return null;
    }

    public Result<Donation> add(Donation donation) {
        return null;
    }

    public Result<Donation> update(Donation donation) {
        return null;
    }

    public boolean deleteById(String donationId) {
        return false;
    }
}
