package learn.library.data;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

@Repository
public class CheckoutJdbcTemplateRepository {

    private final JdbcTemplate jdbcTemplate;

    public CheckoutJdbcTemplateRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Transactional
    public Checkout findById(String checkoutId) {
        final String sql = "select checkout_id, app_user_id, library_book_id, checkout_date " +
                "from checkouts " +
                "where checkout_id = ?;";
        return jdbcTemplate.query(sql, this::map, checkoutId)
                .stream()
                .findFirst()
                .orElse(null);
    }

    @Transactional
    public List<Checkout> findByAppUserId(String appUserId) {
        final String sql = "SELECT checkout_id, app_user_id, library_book_id, checkout_date " +
                "from checkouts " +
                "where app_user_id = ?;";
        return jdbcTemplate.query(sql, this::map, appUserId);
    }

    @Transactional
    public List<Checkout> findByLibraryBookId(String libraryBookId) {
        final String sql = "select checkout_id, app_user_id, library_book_id, checkout_date " +
                "from checkouts " +
                "where library_book_id = ?;";
        return jdbcTemplate.query(sql, this::map, libraryBookId);
    }

    @Transactional
    public Checkout add(Checkout checkout) {
        final String sql = "insert into checkouts (checkout_id, app_user_id, library_book_id, checkout_date) " +
                "values (?, ?, ?, ?);";

        KeyHolder keyHolder = new GeneratedKeyHolder();
        int rowsAffected = jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, checkout.getCheckoutId());
            ps.setString(2, checkout.getAppUserId());
            ps.setString(3, checkout.getLibraryBookId());
            ps.setDate(4, Date.valueOf(checkout.getCheckoutDate()));
            return ps;
        }, keyHolder);

        if (rowsAffected <= 0) {
            return null;
        }

        return checkout;
    }

    @Transactional
    public boolean update(Checkout checkout) {
        final String sql = "update checkouts set " +
                "app_user_id = ?, library_book_id = ?, checkout_date = ? " +
                "where checkout_id = ?;";

        return jdbcTemplate.update(sql,
                checkout.getAppUserId(),
                checkout.getLibraryBookId(),
                Date.valueOf(checkout.getCheckoutDate()),
                checkout.getCheckoutId()) > 0;
    }

    @Transactional
    public boolean deleteById(String checkoutId) {
        return jdbcTemplate.update("DELETE FROM checkouts WHERE checkout_id = ?;", checkoutId) > 0;
    }

    // Mappers in separate class - Map row to Checkout, Map row to AppUser, Map Row to Book, Map row to Library
}
