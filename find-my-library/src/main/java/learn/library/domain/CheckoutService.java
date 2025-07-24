package learn.library.domain;

import learn.library.data.AppUserRepository;
import learn.library.data.CheckoutRepository;
import learn.library.models.Checkout;
import learn.library.models.LibraryBook;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CheckoutService {

    private final CheckoutRepository checkoutRepository;
    private final AppUserRepository userRepository;

    public CheckoutService(CheckoutRepository checkoutRepository, AppUserRepository userRepository) {
        this.checkoutRepository = checkoutRepository;
        this.userRepository = userRepository;
    }

    public Checkout findById(String checkoutId) {
        return checkoutRepository.findById(checkoutId);
    }

    public List<Checkout> findByAppUserId(String userId) {
         return checkoutRepository.findByAppUserId(userId);
    }

    public List<Checkout> findByLibraryBookId(String libraryBookId){
         return checkoutRepository.findByLibraryBookId(libraryBookId);
    }

    public Result<Checkout> add(Checkout checkout) {
         Result<Checkout> result = validate(checkout);
         if(!result.isSuccess()){
             return result;
         }
         if(!Validations.isNullOrBlank(checkout.getCheckoutId())){
             result.addMessage("Checkout ID should not be set for add operation",
                     ResultType.BAD_REQUEST);
             return result;
         }
         checkout = checkoutRepository.add(checkout);
         result.setPayload(checkout);
         return result;
    }

    public Result<Checkout> update(Checkout checkout) {
        Result<Checkout> result = validate(checkout);
        if(!result.isSuccess()){
            return result;
        }
        if(Validations.isNullOrBlank(checkout.getCheckoutId())){
            result.addMessage("Checkout ID should be set for update operation",
                    ResultType.BAD_REQUEST);
            return result;
        };
        if(!checkoutRepository.update(checkout)){
            result.addMessage(String.format("Checkout with ID %s not found", checkout.getCheckoutId()),
                    ResultType.NOT_FOUND);
        }
        return result;
    }

    public boolean deleteById(String checkoutId) {
         return checkoutRepository.deleteById(checkoutId);
    }

    private Result<Checkout> validate(Checkout checkout){
        Result<Checkout> result = new Result<>();
        if(checkout == null){
            result.addMessage("Checkout cannot be null", ResultType.BAD_REQUEST);
            return result;
        }
        if(userRepository.findByAppUserId(checkout.getAppUserId()) == null){
            result.addMessage("Checkout must be attached to a valid user", ResultType.BAD_REQUEST);
        }
        if(checkout.getLibraryBook() == null ||
                Validations.isNullOrBlank(checkout.getLibraryBook().getLibraryBookId())){
            result.addMessage("Checkout must contain a valid library book", ResultType.BAD_REQUEST);
        }
        if(checkout.getCheckoutDate() == null){
            result.addMessage("Checkout date is required", ResultType.BAD_REQUEST);
        }
        if(!result.isSuccess()){
            return result;
        }
        if(checkout.getCheckoutDate().isAfter(LocalDate.now())){
            result.addMessage("Checkout date must be in the past", ResultType.BAD_REQUEST);
        }
        return result;
    }
}
