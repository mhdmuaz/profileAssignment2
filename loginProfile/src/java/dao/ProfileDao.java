/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

/**
 *
 * @author mhdmu
 */

import bean.ProfileBean;
import java.sql.*;
import java.util.ArrayList;
import util.DBConnection;

public class ProfileDao {

    public String saveProfile(ProfileBean profile) {

        try {
            Connection con = DBConnection.createConnection();
            String sql = "INSERT INTO profiles(student_id, name, programme, hobby, email) VALUES (?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, profile.getStudentId());
            ps.setString(2, profile.getName());
            ps.setString(3, profile.getProgramme());
            ps.setString(4, profile.getHobby());
            ps.setString(5, profile.getEmail());

            ps.executeUpdate();
            return "SUCCESS";

        } catch (Exception e) {
            e.printStackTrace();
        }
        return "ERROR";
    }

    public ArrayList<ProfileBean> getAllProfiles() {

        ArrayList<ProfileBean> list = new ArrayList<>();

        try {
            Connection con = DBConnection.createConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM profiles");

            while (rs.next()) {
                ProfileBean p = new ProfileBean();
                p.setId(rs.getInt("id"));
                p.setStudentId(rs.getString("student_id"));
                p.setName(rs.getString("name"));
                p.setProgramme(rs.getString("programme"));
                p.setHobby(rs.getString("hobby"));
                p.setEmail(rs.getString("email"));
                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public ArrayList<ProfileBean> searchProfile(String keyword) {

        ArrayList<ProfileBean> list = new ArrayList<>();

        try {
            Connection con = DBConnection.createConnection();
            String sql = "SELECT * FROM profiles WHERE name LIKE ? OR student_id LIKE ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ProfileBean p = new ProfileBean();
                p.setStudentId(rs.getString("student_id"));
                p.setName(rs.getString("name"));
                p.setProgramme(rs.getString("programme"));
                p.setHobby(rs.getString("hobby"));
                p.setEmail(rs.getString("email"));
                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}

