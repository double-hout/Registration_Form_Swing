package dao;

import model.Students;
import db.DBConnection;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class DAOStudent {

    public boolean insert(Students s) {
        //stu_id is auto_increment, so we omit it from the insert list
        String sql = "INSERT INTO students"
                + " (stu_name, stu_gender, dateOfBirth, stu_phone, stu_email, province, major, year_level, marital, payment_status, shift, photoPath) "
                + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, s.getName());
            pst.setString(2, s.getGender());
            pst.setString(3, s.getDOB());
            pst.setString(4, s.getPhone());
            pst.setString(5, s.getEmail());
            pst.setString(6, s.getProvince());
            pst.setString(7, s.getMajor());
            pst.setString(8, s.getYearLevel());
            pst.setString(9, s.getMarital());
            pst.setString(10, s.getPayment());
            pst.setString(11, s.getShift());
            pst.setString(12, s.getPhotoPath());
            return pst.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(Students s) {
        String sql = "UPDATE students"
                + " SET stu_name = ?,"
                + " stu_gender = ?,"
                + " dateOfBirth = ?,"
                + " stu_phone = ?,"
                + " stu_email = ?,"
                + " province = ?,"
                + " major = ?,"
                + " year_level = ?,"
                + " marital = ?,"
                + " payment_status = ?,"
                + " shift = ?,"
                + " photoPath = ?"
                + " WHERE stu_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, s.getName());
            pst.setString(2, s.getGender());
            pst.setString(3, s.getDOB());
            pst.setString(4, s.getPhone());
            pst.setString(5, s.getEmail());
            pst.setString(6, s.getProvince());
            pst.setString(7, s.getMajor());
            pst.setString(8, s.getYearLevel());
            pst.setString(9, s.getMarital());
            pst.setString(10, s.getPayment());
            pst.setString(11, s.getShift());
            pst.setString(12, s.getPhotoPath());
            pst.setString(13, s.getId());
            return pst.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(Students s) {
        String sql = "DELETE FROM students WHERE stu_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, s.getId());
            return pst.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void showTable(DefaultTableModel model) throws Exception {
        String sql = "SELECT * FROM students";
        model.setRowCount(0);
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("stu_id"),
                    rs.getString("stu_name"),
                    rs.getString("stu_gender"),
                    rs.getString("dateOfBirth"),
                    rs.getString("stu_phone"),
                    rs.getString("stu_email"),
                    rs.getString("province"),
                    rs.getString("major"),
                    rs.getString("year_level"),
                    rs.getString("marital"),
                    rs.getString("payment_status"),
                    rs.getString("shift")
                });
            }
        }
    }

    public void searchByName(DefaultTableModel model, String name) throws Exception {
        String sql = "SELECT * FROM students WHERE stu_name LIKE ?";
        model.setRowCount(0);
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, "%" + name + "%");
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getString("stu_id"),
                        rs.getString("stu_name"),
                        rs.getString("stu_gender"),
                        rs.getString("dateOfBirth"),
                        rs.getString("stu_phone"),
                        rs.getString("stu_email"),
                        rs.getString("province"),
                        rs.getString("major"),
                        rs.getString("year_level"),
                        rs.getString("marital"),
                        rs.getString("payment_status"),
                        rs.getString("shift")
                    });
                }
            }
        }
    }

    public void sortTable(DefaultTableModel model, String column) throws Exception {
        String allowed;
        switch (column) {
            case "stu_name": allowed = "stu_name"; break;
            case "year_level": allowed = "year_level"; break;
            case "major": allowed = "major"; break;
            case "province": allowed = "province"; break;
            default: allowed = "stu_id";
        }
        String sql = "SELECT * FROM students ORDER BY " + allowed;
        model.setRowCount(0);
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("stu_id"),
                    rs.getString("stu_name"),
                    rs.getString("stu_gender"),
                    rs.getString("dateOfBirth"),
                    rs.getString("stu_phone"),
                    rs.getString("stu_email"),
                    rs.getString("province"),
                    rs.getString("major"),
                    rs.getString("year_level"),
                    rs.getString("marital"),
                    rs.getString("payment_status"),
                    rs.getString("shift")
                });
            }
        }
    }

    public Students getById(String id) throws Exception {
        String sql = "SELECT * FROM students WHERE stu_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    Students s = new Students();
                    s.setId(rs.getString("stu_id"));
                    s.setName(rs.getString("stu_name"));
                    s.setGender(rs.getString("stu_gender"));
                    s.setDOB(rs.getString("dateOfBirth"));
                    s.setPhone(rs.getString("stu_phone"));
                    s.setEmail(rs.getString("stu_email"));
                    s.setProvince(rs.getString("province"));
                    s.setMajor(rs.getString("major"));
                    s.setYearLevel(rs.getString("year_level"));
                    s.setMarital(rs.getString("marital"));
                    s.setPayment(rs.getString("payment_status"));
                    s.setShift(rs.getString("shift"));
                    s.setPhotoPath(rs.getString("photoPath"));
                    return s;
                }
            }
        }
        return null;
    }

    public int getNextId() throws Exception {
        String sql = "SELECT COALESCE(MAX(stu_id), 0) + 1 FROM students";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 1;
    }
}
