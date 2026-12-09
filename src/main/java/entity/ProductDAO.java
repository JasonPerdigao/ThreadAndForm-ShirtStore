package entity;
import core.DB;
import java.sql.*;
import java.util.*;
/** Backward-compatible DAO used by the original Week 14 storefront pages. */
public class ProductDAO {
    private Product read(ResultSet rs) throws SQLException {
        return new Product(rs.getInt("PRODUCT_ID"), rs.getString("PRODUCT_NAME"),
                rs.getString("PRODUCT_DESCRIPTION"), rs.getString("PRODUCT_COLOR"),
                rs.getDouble("PRODUCT_SIZE"), rs.getDouble("PRODUCT_PRICE"));
    }
    public Optional<Product> get(int id) {
        try(Connection c=DB.getInstance().connect();PreparedStatement p=c.prepareStatement("SELECT * FROM PRODUCT WHERE PRODUCT_ID=?")){
            p.setInt(1,id);try(ResultSet rs=p.executeQuery()){return rs.next()?Optional.of(read(rs)):Optional.empty();}
        }catch(SQLException e){throw new IllegalStateException("Database read failed",e);}
    }
    public List<Product> getAll(){List<Product> rows=new ArrayList<>();try(Connection c=DB.getInstance().connect();PreparedStatement p=c.prepareStatement("SELECT * FROM PRODUCT ORDER BY PRODUCT_ID");ResultSet rs=p.executeQuery()){while(rs.next())rows.add(read(rs));return rows;}catch(SQLException e){throw new IllegalStateException("Database read failed",e);}}
    public void insert(Product v){String sql="INSERT INTO PRODUCT(PRODUCT_NAME,PRODUCT_DESCRIPTION,PRODUCT_COLOR,PRODUCT_SIZE,PRODUCT_PRICE) VALUES(?,?,?,?,?)";try(Connection c=DB.getInstance().connect();PreparedStatement p=c.prepareStatement(sql)){p.setString(1,v.getName());p.setString(2,v.getDescription()==null?"":v.getDescription());p.setString(3,v.getColor()==null?"":v.getColor());p.setDouble(4,v.getSize());p.setDouble(5,v.getPrice());p.executeUpdate();}catch(SQLException e){throw new IllegalStateException("Database insert failed",e);}}
    public void update(Product v){String sql="UPDATE PRODUCT SET PRODUCT_NAME=?,PRODUCT_DESCRIPTION=?,PRODUCT_COLOR=?,PRODUCT_SIZE=?,PRODUCT_PRICE=? WHERE PRODUCT_ID=?";try(Connection c=DB.getInstance().connect();PreparedStatement p=c.prepareStatement(sql)){p.setString(1,v.getName());p.setString(2,v.getDescription());p.setString(3,v.getColor());p.setDouble(4,v.getSize());p.setDouble(5,v.getPrice());p.setInt(6,v.getID());p.executeUpdate();}catch(SQLException e){throw new IllegalStateException("Database update failed",e);}}
    public void delete(Product v){try(Connection c=DB.getInstance().connect();PreparedStatement p=c.prepareStatement("DELETE FROM PRODUCT WHERE PRODUCT_ID=?")){p.setInt(1,v.getID());p.executeUpdate();}catch(SQLException e){throw new IllegalStateException("Database delete failed",e);}}
    public List<String> getColumnNames(){return Arrays.asList("PRODUCT_ID","PRODUCT_NAME","PRODUCT_DESCRIPTION","PRODUCT_COLOR","PRODUCT_SIZE","PRODUCT_PRICE");}
}
