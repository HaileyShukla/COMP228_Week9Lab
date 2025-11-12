/*
 * Applicant class for the form that communicates with the database
 * Author: HaileyShukla
 * COMP228 Lab6 Fall 2025
 */
package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ApplicantDao {

    private static final String TABLE = "employmentform";

    //check if an applicant already exists by email
    public boolean applicantExists(String email) {
        String sql = "SELECT 1 FROM " + TABLE + " WHERE email = ?";

        try (Connection conn = Database.getDBConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();  // returns true if found
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }

    //insert a new applicant; return 1 on success, 0 if failed
    public int saveApplicant(Applicant a) {

        String sql = "INSERT INTO " + TABLE + " (" +
                "first_name, last_name, email, website, position_applied, " +
                "salary_req, start_date, phone, fax, relocate, last_company, comments" +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Database.getDBConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            int c = 1;
            stmt.setString(c++, a.getFirstName());
            stmt.setString(c++, a.getLastName());
            stmt.setString(c++, a.getEmail());
            stmt.setString(c++, a.getWebsite());
            stmt.setString(c++, a.getPositionApplied());
            stmt.setString(c++, a.getSalaryReq());
            stmt.setString(c++, a.getStartDate());
            stmt.setString(c++, a.getPhone());
            stmt.setString(c++, a.getFax());
            stmt.setString(c++, a.getRelocate());
            stmt.setString(c++, a.getLastCompany());
            stmt.setString(c++, a.getComments());

            int rows = stmt.executeUpdate();
            System.out.println("Rows inserted: " + rows);
            return rows;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return 0;
        }
    }

    //read all rows and format them for the TextArea 
    public List<String> readAllLines() {
        List<String> out = new ArrayList<>();

        String sql = "SELECT id, first_name, last_name, email, " +
                     "position_applied, start_date " +
                     "FROM " + TABLE + " ORDER BY id DESC";

        try (Connection conn = Database.getDBConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String line = String.format(
                    "#%d | %s %s | %s | %s | %s",
                    rs.getInt("id"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getString("email"),
                    rs.getString("position_applied"),
                    String.valueOf(rs.getDate("start_date"))
                );
                out.add(line);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return out;
    }
}
