package entity;
import core.DB;
import java.sql.*;
import java.util.*;
public class CustomerDAO implements DAO<Customer> {
    private Customer read(ResultSet rs) throws SQLException { return new Customer(rs.getInt("Customer_ID"), rs.getString("Customer_First_Name"), rs.getString("Customer_Last_Name")); }
    public Optional<Customer> get(int id) {
        try (Connection c = DB.getInstance().connect(); PreparedStatement stmt = c.prepareStatement("SELECT * FROM SS_Customer WHERE Customer_ID = ?")) {
            stmt.setInt(1,id);
            try (ResultSet rs = stmt.executeQuery()) { return rs.next() ? Optional.of(read(rs)) : Optional.empty(); }
        } catch (SQLException e) { throw new IllegalStateException("Database read failed",e); }
    }
    public List<Customer> getAll() {
        List<Customer> result = new ArrayList<>();
        try (Connection c = DB.getInstance().connect(); PreparedStatement stmt = c.prepareStatement("SELECT * FROM SS_Customer ORDER BY Customer_ID"); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) result.add(read(rs));
            return result;
        } catch (SQLException e) { throw new IllegalStateException("Database read failed",e); }
    }
    public void insert(Customer value) {
        try (Connection c = DB.getInstance().connect(); PreparedStatement stmt = c.prepareStatement("INSERT INTO SS_Customer (Customer_First_Name, Customer_Last_Name) VALUES (?, ?)")) {
            stmt.setString(1, value.getFirstName());
            stmt.setString(2, value.getLastName());
            stmt.executeUpdate();
        } catch (SQLException e) { throw new IllegalStateException("Database insert failed",e); }
    }
    public void update(Customer value) {
        try (Connection c = DB.getInstance().connect(); PreparedStatement stmt = c.prepareStatement("UPDATE SS_Customer SET Customer_First_Name=?, Customer_Last_Name=? WHERE Customer_ID=?")) {
            stmt.setString(1, value.getFirstName());
            stmt.setString(2, value.getLastName());
            stmt.setInt(3,value.getID());
            stmt.executeUpdate();
        } catch (SQLException e) { throw new IllegalStateException("Database update failed",e); }
    }
    public void delete(Customer value) {
        try (Connection c = DB.getInstance().connect(); PreparedStatement stmt = c.prepareStatement("DELETE FROM SS_Customer WHERE Customer_ID=?")) {
            stmt.setInt(1,value.getID()); stmt.executeUpdate();
        } catch (SQLException e) { throw new IllegalStateException("Database delete failed",e); }
    }
    public List<String> getColumnNames() { return Arrays.asList("Customer_ID", "Customer_First_Name", "Customer_Last_Name"); }
}
