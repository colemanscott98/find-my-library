package learn.library.domain;

import learn.library.models.Checkout;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CheckoutService {

     public Checkout findById(String checkoutId) {
        return null;
    }

    public List<Checkout> findByAppUserId(String userId) {
         return null;
    }

    public List<Checkout> findByLibraryBookId(String libraryBookId){
         return null;
    }

    public Result<Checkout> add(Checkout checkout) {
         return null;
    }

    public Result<Checkout> update(Checkout checkout) {
         return null;
    }

    public boolean deleteById(String checkoutId) {
         return false;
    }
}
