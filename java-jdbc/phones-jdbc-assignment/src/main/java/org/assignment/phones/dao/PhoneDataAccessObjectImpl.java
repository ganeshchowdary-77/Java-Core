package org.assignment.phones.dao;

import org.assignment.phones.db.MySQLDatabase;
import org.assignment.phones.entity.Phone;

import java.sql.*;
import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;

public class PhoneDataAccessObjectImpl implements PhoneDAO {
    @Override
    public void addPhone(Phone p) {
        String sqlStmt = "INSERT INTO phone(name, brand, cost, camera_pixels, date_of_release) VALUES ( ?, ?, ?, ?, ?);";
        try(Connection con = new MySQLDatabase().connectDB()){
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ps.setString(1,p.getName());
            ps.setString(2, p.getBrand());
            ps.setDouble(3,p.getCost());
            ps.setInt(4,p.getCameraPixels());
            ps.setDate(5, Date.valueOf(p.getDateOfRelease()));
            int rows = ps.executeUpdate();
            System.out.println("Inserted Rows : "+rows);
        } catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteById(Integer id) {
        String sqlStmt = "DELETE FROM phone WHERE id = ?;";
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ps.setInt(1,id);
            int rows = ps.executeUpdate();
            System.out.println("Deleted Rows : "+rows);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateById(Integer id, Phone p) {
        String sqlStmt = "UPDATE phone SET name = ?, brand = ?, cost = ?, camera_pixels = ?, date_of_release = ? WHERE id = ?;";
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ps.setString(1,p.getName());
            ps.setString(2, p.getBrand());
            ps.setDouble(3, p.getCost());
            ps.setInt(4, p.getCameraPixels());
            ps.setDate(5, Date.valueOf(p.getDateOfRelease()));
            ps.setInt(6,id);
            int rows = ps.executeUpdate();
            System.out.println("Updated Rows : "+rows);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Phone> findAll() {
        List<Phone> phonesList = new LinkedList<>();
        String sqlStmt = "SELECT * FROM phone;";
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                phonesList.add(mapToPhone(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return phonesList;
    }

    public Phone mapToPhone(ResultSet rs){
        try {
            return new Phone(rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("brand"),
                    rs.getDouble("cost"),
                    rs.getInt("camera_pixels"),
                    rs.getObject("date_of_release", LocalDate.class)
                    // // Assuming you get this from a database ResultSet
                    //java.sql.Date sqlDate = resultSet.getDate("column_name");
                    //
                    //if (sqlDate != null) {
                    //    // Direct conversion
                    //    LocalDate localDate = sqlDate.toLocalDate();
                    //}
            );
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public Phone findById(Integer id) {
        String sqlStmt = "SELECT * FORM phone WHERE id = ?;";
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return mapToPhone(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public boolean existsById(Integer id) {
        String sqlStmt = "SELECT * FROM phone WHERE id = ?;";
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return true;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    @Override
    public List<Phone> sortByCostAsc() {
        List<Phone> sortedList = new LinkedList<>();
        String sqlStmt = "SELECT * FROM phone ORDER BY cost;";
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                sortedList.add(mapToPhone(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return sortedList;
    }

    @Override
    public List<Phone> sortByCostDesc() {
        List<Phone> sortedList = new LinkedList<>();
        String sqlStmt = "SELECT * FROM phone ORDER BY cost DESC;";
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                sortedList.add(mapToPhone(rs));
            }
        } catch (SQLException e){
            throw new RuntimeException(e);
        }
        return sortedList;
    }

    @Override
    public List<Phone> sortByDateOfReleaseDesc() {
        List<Phone> sortedList = new LinkedList<>();
        String sqlStmt = "SELECT * FROM phone ORDER BY date_of_release DESC;";
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                sortedList.add(mapToPhone(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return sortedList;
    }

    @Override
    public List<Phone> findByBrand(String brand) {
        List<Phone> filteredList = new LinkedList<>();
        String sqlStmt = "SELECT * FROM phone WHERE brand = ? ;";
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ps.setString(1,brand);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                filteredList.add(mapToPhone(rs));
            }
        } catch ( SQLException e){
            throw new RuntimeException(e);
        }
        return filteredList;
    }

    @Override
    public List<Phone> findByNameContaining(String keyWord) {
        List<Phone> filteredList = new LinkedList<>();
        String sqlStmt = "SELECT * FROM phone WHERE name LIKE ?;";
        String searchPattern = "%" + keyWord + "%";
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ps.setString(1, searchPattern);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                filteredList.add(mapToPhone(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return filteredList;
    }
}
