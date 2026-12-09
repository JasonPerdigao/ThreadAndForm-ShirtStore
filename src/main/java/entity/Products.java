package entity;

import java.math.BigDecimal;

/** Entity representing one row in the Derby PRODUCT table. */
public class Products {
    private int productId;
    private String productName;
    private String productDescription;
    private String productColor;
    private double productSize;
    private BigDecimal productPrice;

    public Products() { }
    public Products(int productId, String productName, String productDescription,
                    String productColor, double productSize, BigDecimal productPrice) {
        this.productId = productId;
        this.productName = productName;
        this.productDescription = productDescription;
        this.productColor = productColor;
        this.productSize = productSize;
        this.productPrice = productPrice;
    }
    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public String getProductDescription() { return productDescription; }
    public void setProductDescription(String productDescription) { this.productDescription = productDescription; }
    public String getProductColor() { return productColor; }
    public void setProductColor(String productColor) { this.productColor = productColor; }
    public double getProductSize() { return productSize; }
    public void setProductSize(double productSize) { this.productSize = productSize; }
    public BigDecimal getProductPrice() { return productPrice; }
    public void setProductPrice(BigDecimal productPrice) { this.productPrice = productPrice; }
}
