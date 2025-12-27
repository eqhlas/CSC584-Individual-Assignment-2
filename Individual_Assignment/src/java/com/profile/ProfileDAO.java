package com.profile;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfileDAO {

    private static final String DB_URL = "jdbc:derby://localhost:1527/profiledb";
    private static final String USER = "app";
    private static final String PASS = "app";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, USER, PASS);
    }

    // Insert profile
    public void addProfile(ProfileBean profile) {
        String sql = "INSERT INTO profile (name, student_id, program, email, hobbies, intro) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, profile.getName());
            ps.setString(2, profile.getStudentId());
            ps.setString(3, profile.getProgram());
            ps.setString(4, profile.getEmail());
            ps.setString(5, profile.getHobbies());
            ps.setString(6, profile.getIntro());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void deleteProfile(int id) {
    String sql = "DELETE FROM profile WHERE id = ?";

    try (Connection con = getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);
        ps.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    
    public void updateProfile(ProfileBean profile) {
    String sql = "UPDATE profile SET name=?, student_id=?, program=?, email=?, hobbies=?, intro=? WHERE id=?";

    try (Connection con = getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, profile.getName());
        ps.setString(2, profile.getStudentId());
        ps.setString(3, profile.getProgram());
        ps.setString(4, profile.getEmail());
        ps.setString(5, profile.getHobbies());
        ps.setString(6, profile.getIntro());
        ps.setInt(7, profile.getId());

        ps.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

    // Get all profiles
    public List<ProfileBean> getAllProfiles() {
        List<ProfileBean> list = new ArrayList<>();
        String sql = "SELECT * FROM profile ORDER BY id DESC";

        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                ProfileBean p = new ProfileBean();
                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setStudentId(rs.getString("student_id"));
                p.setProgram(rs.getString("program"));
                p.setEmail(rs.getString("email"));
                p.setHobbies(rs.getString("hobbies"));
                p.setIntro(rs.getString("intro"));
                list.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Get single profile by ID
    public ProfileBean getProfileById(int id) {
        String sql = "SELECT * FROM profile WHERE id = ?";
        ProfileBean p = null;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                p = new ProfileBean();
                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setStudentId(rs.getString("student_id"));
                p.setProgram(rs.getString("program"));
                p.setEmail(rs.getString("email"));
                p.setHobbies(rs.getString("hobbies"));
                p.setIntro(rs.getString("intro"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }
}