package learn.library.domain;

import learn.library.data.AppUserRepository;
import learn.library.data.DonationRepository;
import learn.library.data.LibraryRepository;
import learn.library.models.Donation;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DonationService {

    private final DonationRepository donationRepository;
    private final AppUserRepository appUserRepository;
    private final LibraryRepository libraryRepository;

    public DonationService(DonationRepository donationRepository, AppUserRepository appUserRepository,
                           LibraryRepository libraryRepository) {
        this.donationRepository = donationRepository;
        this.appUserRepository = appUserRepository;
        this.libraryRepository = libraryRepository;
    }

    public Donation findById(String donationId) {
        return donationRepository.findById(donationId);
    }

    public List<Donation> findByAppUserId(String appUserId) {
        return donationRepository.findByAppUserId(appUserId);
    }

    public List<Donation> findByLibraryId(String libraryId) {
        return donationRepository.findByLibraryId(libraryId);
    }

    public List<Donation> findByIsbn(String isbn) {
        return donationRepository.findByIsbn(isbn);
    }

    public Result<Donation> add(Donation donation) {
        Result<Donation> result = validate(donation);
        if(!result.isSuccess()){
            return result;
        }
        if(!Validations.isNullOrBlank(donation.getDonationId())){
            result.addMessage("Donation ID should not be set for add operation",
                    ResultType.BAD_REQUEST);
            return result;
        }
        donation = donationRepository.add(donation);
        result.setPayload(donation);
        return result;
    }

    public Result<Donation> update(Donation donation) {
        Result<Donation> result = validate(donation);
        if(!result.isSuccess()){
            return result;
        }
        if(Validations.isNullOrBlank(donation.getDonationId())){
            result.addMessage("Donation ID should be set for update operation",
                    ResultType.BAD_REQUEST);
            return result;
        }
        if(!donationRepository.update(donation)){
            result.addMessage(String.format("Donation with ID %s not found", donation.getDonationId()),
            ResultType.NOT_FOUND);
        }
        return result;
    }

    public boolean deleteById(String donationId) {
        return donationRepository.deleteById(donationId);
    }

    private Result<Donation> validate(Donation donation){
        Result<Donation> result = new Result<>();
        if(donation == null){
            result.addMessage("Donation cannot be null", ResultType.BAD_REQUEST);
            return result;
        }
        if(appUserRepository.findByAppUserId(donation.getAppUserId()) == null){
            result.addMessage("Donation must be associated with a valid user",
                    ResultType.BAD_REQUEST);
        }
        if(libraryRepository.findById(donation.getLibraryId()) == null){
            result.addMessage("Donation must be associated with a valid library",
                    ResultType.BAD_REQUEST);
        }
        if (donation.getIsbn() == null || donation.getIsbn().trim().isEmpty()) {
            result.addMessage("ISBN is required", ResultType.INVALID);
        }
        if(donation.getLibraryBook() == null ||
                Validations.isNullOrBlank(donation.getLibraryBook().getLibraryBookId())){
            result.addMessage("Donation must contain a Library Book", ResultType.BAD_REQUEST);
        }
        if(donation.getDonationDate() == null){
            result.addMessage("Donation date is required", ResultType.BAD_REQUEST);
        }
        if(!result.isSuccess()){
            return result;
        }
        if(donation.getDonationDate().isAfter(LocalDate.now())){
            result.addMessage("Donation date must be in the past", ResultType.BAD_REQUEST);
        }
        return result;
    }
}
