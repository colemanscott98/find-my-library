package learn.library.data.mappers;

import learn.library.models.Checkout;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CheckoutMapper implements RowMapper<Checkout> {

    @Override
    public Checkout mapRow(ResultSet rs, int i) throws SQLException {
        Checkout checkout = new Checkout();
        checkout.setCheckoutId(rs.getString("checkout_id"));
        checkout.setAppUserId(rs.getString("app_user_id"));
        checkout.getLibraryBook().setLibraryBookId(rs.getString("library_book_id"));
        checkout.setCheckoutDate(rs.getDate("checkout_date").toLocalDate());
        return checkout;
    }
}
