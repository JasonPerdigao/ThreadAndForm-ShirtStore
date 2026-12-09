package entity;

import core.DB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Data access object for CRUD operations on Derby's PRODUCT table. */
public class ProductsDAO {
    private Products map(ResultSet rs) throws SQLException {
        return new Products(rs.getInt("PRODUCT_ID"), rs.getString("PRODUCT_NAME"),
                rs.getString("PRODUCT_DESCRIPTION"), rs.getString("PRODUCT_COLOR"),
                rs.getDouble("PRODUCT_SIZE"), rs.getBigDecimal("PRODUCT_PRICE"));
    }
    public List<Products> findAll() throws SQLException {
        List<Products> products = new ArrayList<>();
        String sql = "SELECT * FROM PRODUCT ORDER BY PRODUCT_ID";
        try (Connection c = DB.getInstance().connect(); PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) { while (rs.next()) products.add(map(rs)); }
        return products;
    }
    public Optional<Products> findById(int id) throws SQLException {
        try (Connection c = DB.getInstance().connect();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM PRODUCT WHERE PRODUCT_ID=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? Optional.of(map(rs)) : Optional.empty(); }
        }
    }
    public int create(Products p) throws SQLException {
        String sql = "INSERT INTO PRODUCT (PRODUCT_NAME, PRODUCT_DESCRIPTION, PRODUCT_COLOR, PRODUCT_SIZE, PRODUCT_PRICE) VALUES (?,?,?,?,?)";
        try (Connection c = DB.getInstance().connect();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            bind(ps, p); ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) { return keys.next() ? keys.getInt(1) : -1; }
        }
    }
    public boolean update(Products p) throws SQLException {
        String sql = "UPDATE PRODUCT SET PRODUCT_NAME=?, PRODUCT_DESCRIPTION=?, PRODUCT_COLOR=?, PRODUCT_SIZE=?, PRODUCT_PRICE=? WHERE PRODUCT_ID=?";
        try (Connection c = DB.getInstance().connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            bind(ps, p); ps.setInt(6, p.getProductId()); return ps.executeUpdate() == 1;
        }
    }
    public boolean delete(int id) throws SQLException {
        try (Connection c = DB.getInstance().connect(); PreparedStatement ps = c.prepareStatement("DELETE FROM PRODUCT WHERE PRODUCT_ID=?")) {
            ps.setInt(1, id); return ps.executeUpdate() == 1;
        }
    }
    private void bind(PreparedStatement ps, Products p) throws SQLException {
        ps.setString(1, p.getProductName()); ps.setString(2, p.getProductDescription());
        ps.setString(3, p.getProductColor()); ps.setDouble(4, p.getProductSize());
        ps.setBigDecimal(5, p.getProductPrice());
    }
}
