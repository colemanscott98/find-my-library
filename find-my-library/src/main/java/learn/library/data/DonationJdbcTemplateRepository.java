package learn.library.data;

import learn.library.data.mappers.DonationMapper;
import learn.library.models.Donation;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;

@Repository
public class DonationJdbcTemplateRepository implements DonationRepository {

    private final JdbcTemplate jdbcTemplate;
    private final DonationMapper donationMapper;

    public DonationJdbcTemplateRepository(JdbcTemplate jdbcTemplate, DonationMapper donationMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.donationMapper = donationMapper;
    }

    @Transactional
    @Override
    public Donation findById(String donationId) {
        final String sql = "select donation_id, app_user_id, library_id, isbn, donation_date " +
                "from donations " +
                "where donation_id = ?;";
        return jdbcTemplate.query(sql, donationMapper, donationId)
                .stream()
                .findFirst()
                .orElse(null);
    }

    @Transactional
    @Override
    public List<Donation> findByAppUserId(String appUserId) {
        final String sql = "select donation_id, app_user_id, library_id, isbn, donation_date " +
                "from donations " +
                "where app_user_id = ?;";
        return jdbcTemplate.query(sql, donationMapper, appUserId);
    }

    @Transactional
    @Override
    public List<Donation> findByLibraryId(String libraryId) {
        final String sql = "select donation_id, app_user_id, library_id, isbn, donation_date " +
                "from donations " +
                "where library_id = ?;";
        return jdbcTemplate.query(sql, donationMapper, libraryId);
    }

    @Transactional
    @Override
    public List<Donation> findByIsbn(String isbn) {
        final String sql = "select donation_id, app_user_id, library_id, isbn, donation_date " +
                "from donations " +
                "where isbn = ?;";
        return jdbcTemplate.query(sql, donationMapper, isbn);
    }

    @Transactional
    @Override
    public Donation add(Donation donation) {
        final String sql = "insert into donations (donation_id, app_user_id, library_id, isbn, donation_date) " +
                "values (?, ?, ?, ?, ?);";

        KeyHolder keyHolder = new GeneratedKeyHolder();
        int rowsAffected = jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, donation.getDonationId()); // UUID string
            ps.setString(2, donation.getAppUserId());
            ps.setString(3, donation.getLibraryId());
            ps.setString(4, donation.getIsbn());
            ps.setDate(5, Date.valueOf(donation.getDonationDate()));
            return ps;
        }, keyHolder);

        if (rowsAffected <= 0) {
            return null;
        }

        return donation;
    }

    @Transactional
    @Override
    public boolean update(Donation donation) {
        final String sql = "update donations set " +
                "app_user_id = ?, library_id = ?, isbn = ?, donation_date = ? " +
                "where donation_id = ?;";

        return jdbcTemplate.update(sql,
                donation.getAppUserId(),
                donation.getLibraryId(),
                donation.getIsbn(),
                Date.valueOf(donation.getDonationDate()),
                donation.getDonationId()) > 0;
    }

    @Transactional
    @Override
    public boolean deleteById(String donationId) {
        return jdbcTemplate.update("delete from donations where donation_id = ?;", donationId) > 0;
    }

    // Mappers in separate class - Map row to AppUser, Map row to Library, Map row to Book,


}
