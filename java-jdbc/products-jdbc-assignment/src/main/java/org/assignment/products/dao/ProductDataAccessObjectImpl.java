package org.assignment.products.dao;

import org.assignment.products.Entity.Product;
import org.assignment.products.db.MySQLDatabase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

public class ProductDataAccessObjectImpl implements ProductDAO{
    @Override
    public void addProduct(Product p) {
        String sqlStmt = "INSERT INTO product(name, cost, brand, category, rating, discount_percent) VALUES (?, ?, ?, ?, ?, ?);";
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ps.setString(1, p.getName());
            ps.setDouble(2, p.getCost());
            ps.setString(3,p.getBrand());
            ps.setString(4, p.getCategory());
            ps.setDouble(5, p.getRating());
            ps.setDouble(6,p.getDiscountPercent());
            int rows = ps.executeUpdate();
            System.out.println("Inserted Rows : "+rows);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateById(Integer id, Product updatedProduct) {
        String sqlStmt = "UPDATE product SET name = ?, cost = ?, brand = ?, category = ?, rating = ?, discount_percent = ? WHERE id = ?;";
        try(Connection con = new MySQLDatabase().connectDB()){
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ps.setString(1, updatedProduct.getName());
            ps.setDouble(2, updatedProduct.getCost());
            ps.setString(3, updatedProduct.getBrand());
            ps.setString(4, updatedProduct.getCategory());
            ps.setDouble(5, updatedProduct.getRating());
            ps.setDouble(6, updatedProduct.getDiscountPercent());
            ps.setInt(7, id);
            int rows = ps.executeUpdate();
            System.out.println("Modified Rows : "+rows);
        } catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteById(Integer id) {
        String sqlStmt = "DELETE FROM product WHERE id = ?;";
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println("Deleted Rows : "+rows);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Product mapToProduct(ResultSet rs){
        try{
            return new Product(rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("cost"),
                    rs.getString("brand"),
                    rs.getString("category"),
                    rs.getDouble("rating"),
                    rs.getDouble("discount_percent"));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Product> findAll() {
        List<Product> productList = new LinkedList<>();
        String sqlStmt = "SELECT * FROM product;";
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                productList.add(mapToProduct(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return productList;
    }

    @Override
    public Product findById(Integer id) {
        String sqlStmt = "SELECT * FROM product WHERE id = ?;";
        try(Connection con = new MySQLDatabase().connectDB()){
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ResultSet rs = ps.executeQuery();
            return mapToProduct(rs);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Product> sortByCostAsc() {
        String sqlStmt = "SELECT * FROM product ORDER BY cost;";
        List<Product> sortedList = new LinkedList<>();
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                sortedList.add(mapToProduct(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return sortedList;
    }

    @Override
    public List<Product> sortByCostDesc() {
        String sqlStmt = "SELECT * FROM product ORDER BY cost DESC;";
        List<Product> sortedList = new LinkedList<>();
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                sortedList.add(mapToProduct(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return sortedList;
    }

    @Override
    public List<Product> sortByDiscountPercentAsc() {
        String sqlStmt = "SELECT * FROM product ORDER BY discount_percent;";
        List<Product> sortedList = new LinkedList<>();
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                sortedList.add(mapToProduct(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return sortedList;    }

    @Override
    public List<Product> sortByDiscountPercentDesc() {
        String sqlStmt = "SELECT * FROM product ORDER BY discount_percent DESC;";
        List<Product> sortedList = new LinkedList<>();
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                sortedList.add(mapToProduct(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return sortedList;
    }

    @Override
    public List<Product> sortByRatingAsc() {
        String sqlStmt = "SELECT * FROM product ORDER BY rating;";
        List<Product> sortedList = new LinkedList<>();
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                sortedList.add(mapToProduct(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return sortedList;
    }

    @Override
    public List<Product> sortByRatingDesc() {
        String sqlStmt = "SELECT * FROM product ORDER BY rating DESC;";
        List<Product> sortedList = new LinkedList<>();
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                sortedList.add(mapToProduct(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return sortedList;
    }

    @Override
    public List<Product> findByNameContaining(String name) {
        String sqlStmt = "SELECT * FROM product WHERE name LIKE ?;";
        String pattern = "%" + name + "%";
        List<Product> filteredList = new LinkedList<>();
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ps.setString(1, pattern);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                filteredList.add(mapToProduct(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return filteredList;
    }

    @Override
    public List<Product> findByBrand(String brand) {
        String sqlStmt = "SELECT * FROM product WHERE brand = ?;";
        List<Product> filteredList = new LinkedList<>();
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ps.setString(1, brand);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                filteredList.add(mapToProduct(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return filteredList;
    }

    @Override
    public List<Product> findByCostBelow(Double cost) {
        String sqlStmt = "SELECT * FROM product WHERE cost <= ?;";
        List<Product> filteredList = new LinkedList<>();
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ps.setDouble(1, cost);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                filteredList.add(mapToProduct(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return filteredList;    }

    @Override
    public List<Product> findByRatingAbove(Double rating) {
        String sqlStmt = "SELECT * FROM product WHERE rating >= ?;";
        List<Product> filteredList = new LinkedList<>();
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ps.setDouble(1, rating);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                filteredList.add(mapToProduct(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return filteredList;
    }

    @Override
    public List<Product> findByCostBetween(Double minValue, Double maxValue) {
        String sqlStmt = "SELECT * FROM product WHERE cost <= ? AND cost >= ?;";
        List<Product> filteredList = new LinkedList<>();
        try(Connection con = new MySQLDatabase().connectDB()) {
            PreparedStatement ps = con.prepareStatement(sqlStmt);
            ps.setDouble(1, maxValue);
            ps.setDouble(2, minValue);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                filteredList.add(mapToProduct(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return filteredList;
    }
}
