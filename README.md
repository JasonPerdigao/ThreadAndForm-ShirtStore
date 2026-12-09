# Thread & Form — Shirt Store with Derby CRUD

This project adapts the Week 14 Java web store into a shirt store. It runs as a Java WAR on **Tomcat 10.0+** (Jakarta Servlet 5) and uses an embedded Apache Derby database.

## Shirt product details
The required Derby `PRODUCT` table keeps the six assignment columns:

- `PRODUCT_ID`
- `PRODUCT_NAME`
- `PRODUCT_DESCRIPTION`
- `PRODUCT_COLOR`
- `PRODUCT_SIZE`
- `PRODUCT_PRICE`

For this shirt catalog, `PRODUCT_SIZE` stores the garment chest measurement in inches. `PRODUCT_DESCRIPTION` stores the construction details, such as fabric composition, fit, sleeve style, neckline, stitching, and care instructions. This preserves the exact required table structure while allowing the inventory to describe what makes up each shirt.

## Features
- Admin login and session-protected management pages.
- Create, read, update, and delete shirts in Derby's `PRODUCT` table.
- Required JSP pages: `product_create.jsp`, `product_read.jsp`, `product_update.jsp`, and `product_delete.jsp`.
- Separate CRUD servlets, `Products` entity, and `ProductsDAO`.
- Prepared SQL statements and POST requests for database-changing actions.
- Thread & Form storefront pages with shirt information and quantity-discount calculation.

## Requirements
- JDK 17
- IntelliJ IDEA Ultimate (or another Jakarta EE-capable IDE)
- Tomcat 10.0 or newer
- Maven 3.8+

## Run in IntelliJ with Tomcat
1. Extract the ZIP and open the `ThreadAndForm-ShirtStore` folder in IntelliJ as a Maven project.
2. Set the Project SDK to JDK 17 and allow Maven to import dependencies.
3. Add a Tomcat 10.x server: **Run → Edit Configurations → + → Tomcat Server → Local**.
4. In **Deployment**, add the `shirtstore:war exploded` artifact. Set the application context to `/shirtstore`.
5. Start Tomcat and open `http://localhost:8080/shirtstore/`.
6. Derby creates the database automatically in `data/shirtstoredb` when the application starts for the first time.

## Admin login
- Username: `admin`
- Password: `shirtadmin123`

For a custom password, set the environment variable `SHIRTSTORE_PASSWORD`. The demo password is for local coursework demonstration only.

## CRUD routes
| Action | Route | Method |
|---|---|---|
| Create | `/admin/products/create` | GET displays form; POST inserts |
| Read | `/admin/products/read` | GET displays list; POST refreshes list |
| Update | `/admin/products/update?id=ID` | GET displays form; POST updates |
| Delete | `/admin/products/delete?id=ID` | GET confirmation; POST deletes |

## Database migration
The SQL schema is at `src/main/resources/db/migrations/V1__Create_HD_Product.sql`. The `core.DB` class creates the table if it does not already exist. Derby stores unquoted identifiers in uppercase, so `product` and `PRODUCT` refer to the same table.

## GitHub submission
From the project directory, use GitHub Desktop or run:

```bash
git init
git add .
git commit -m "Convert web store to shirt catalog with Derby CRUD"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```

Submit the repository URL shown on GitHub.
