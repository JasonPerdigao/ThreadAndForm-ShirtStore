-- Thread & Form shirt inventory. Shirt construction details (fabric, fit, sleeve,
-- neckline, stitching, and care) are stored in PRODUCT_DESCRIPTION.
CREATE TABLE product (
    product_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    product_name VARCHAR(100) NOT NULL,
    product_description VARCHAR(500),
    product_color VARCHAR(50),
    product_size DECIMAL(5,2) NOT NULL,
    product_price DECIMAL(10,2) NOT NULL
);
