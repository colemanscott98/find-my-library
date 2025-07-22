package learn.library.data.mappers;

import learn.library.models.Donation;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class DonationMapper implements RowMapper<Donation> {


    @Override
    public Donation mapRow(ResultSet rs, int i) throws SQLException {
        Donation donation = new Donation();
        donation.setDonationId(rs.getString("donation_id"));
        donation.setAppUserId(rs.getString("app_user_id"));
        donation.setLibraryId(rs.getString("library_id"));
        donation.setIsbn(rs.getString("isbn"));
        donation.setDonationDate(rs.getObject("donation_date", LocalDate.class));

        donation.setLibraryBook(null);

        return donation;
    }
}
