package learn.library.data;

import learn.library.models.Checkout;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface CheckoutRepository {
    @Transactional
    Checkout findById(String checkoutId);

    @Transactional
    List<Checkout> findByAppUserId(String appUserId);

    @Transactional
    List<Checkout> findByLibraryBookId(String libraryBookId);

    @Transactional
    Checkout add(Checkout checkout);

    @Transactional
    boolean update(Checkout checkout);

    @Transactional
    boolean deleteById(String checkoutId);
}
