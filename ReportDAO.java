package org.assignment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;

public class ReportDAO {

    private DataSource dataSource;

    public List<ReportEntry> fetchMonthlyReport(String accountId,
                                                int month, int year)
            throws SQLException {

        // FIX: wrapped Connection, PreparedStatement, and ResultSet in
        // try-with-resources. Before this fix none of the three were ever
        // closed — after ~6 hours the connection pool exhausted and app hung.
        // try-with-resources closes them automatically in reverse order:
        // ResultSet first, then PreparedStatement, then Connection.
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT * FROM report_entries " +
                             "WHERE account_id = ? AND MONTH(entry_date) = ? " +
                             "AND YEAR(entry_date) = ?"
             )) {

            ps.setString(1, accountId);
            ps.setInt(2, month);
            ps.setInt(3, year);

            // FIX: ResultSet also in try-with-resources
            try (ResultSet rs = ps.executeQuery()) {
                List<ReportEntry> entries = new ArrayList<>();
                while (rs.next()) {
                    entries.add(mapRow(rs));
                }
                return entries;
            }
        }
    }

    private ReportEntry mapRow(ResultSet rs) throws SQLException {
        // existing logic — not changed
        return new ReportEntry();
    }
}
