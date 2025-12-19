/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inventory.management.system;

import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.*;
/**
 *
 * @author DELL
 */
public class InventoryManager {
    // --------------------Singleton Pattern-------------------------------
    private static InventoryManager instance;
    
    private List <Warehouse> warehouses;
    private ProductFactory productFactory;
   
    
    private InventoryManager(){
        warehouses = new ArrayList<>();
        productFactory = new ProductFactory();
        
    }
    public static synchronized InventoryManager getInstance(){
        if(instance == null){
            instance = new InventoryManager();
        }
        return instance;
    }

    
    
    public void addWarehouse(Warehouse warehouse){
        warehouses.add(warehouse);
    }
    public void CheckAndReplenish(String sku){
        for(Warehouse w : warehouses){
            Product p = w.getProductBySku(sku);
            if(p != null && p.getQuantity() < p.getThreshold()){
                System.out.println("Warning: Product " + p.getName() + " is Low Stock! (Qty: " + p.getQuantity() + ")");
                }
            }
        }       
    
    
    public void performInventoryCheck(){
        System.out.println("\n--- Performing Global Inventory Check ---");
        for(Warehouse warehouse: warehouses){
            for(Product product: warehouse.getAllProducts()){
                if(product.getQuantity() < product.getThreshold()){
                   
                    System.out.println("ALERT: Refill needed for " + product.getName());
                
                
                }
            }
        }
    }
    public void saveProductToDB(Product product) {
 
    String url = "jdbc:sqlserver://DESKTOP-UOH80G4;databaseName=InventoryDB;encrypt=true;trustServerCertificate=true;";
    String user = "sa";          
    String password = "123";     

   
    String sql = "INSERT INTO Products (sku, name, price, quantity, threshold, category) VALUES (?, ?, ?, ?, ?, ?)";

    try (Connection conn = DriverManager.getConnection(url, user, password);
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, product.getSku());
        stmt.setString(2, product.getName());
        stmt.setDouble(3, product.getPrice());
        stmt.setInt(4, product.getQuantity());
        stmt.setInt(5, product.getThreshold());
        stmt.setString(6, product.getProductCategory().toString()); // بنحول الـ Enum لنص

        
        stmt.executeUpdate();
        System.out.println("[Database] Product " + product.getName() + " saved successfully!");

    } catch (SQLException e) {
        System.out.println("[Database Error] Could not save product: " + e.getMessage());
    }
    
    }

public void deleteProductFromDB(String sku) {
    String sql = "DELETE FROM Products WHERE sku = ?";
    String url = "jdbc:sqlserver://DESKTOP-UOH80G4;databaseName=InventoryDB;encrypt=true;trustServerCertificate=true;";
    String user = "sa";     
    String password ="123"; 

    try (Connection conn = DriverManager.getConnection(url, user, password);
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, sku);
        int rows = stmt.executeUpdate();
        if(rows > 0) {
            System.out.println("[Database] Product deleted: " + sku);
        }

    } catch (SQLException e) {
        System.out.println("[DB Error]: " + e.getMessage());
    }
}

public void updateProductInDB(Product product){
    String sql = "UPDATE Products SET name=?,price=?,quantity=?,threshold=?,category=? WHERE sku =?";
    String url = "jdbc:sqlserver://DESKTOP-UOH80G4;databaseName=InventoryDB;encrypt=true;trustServerCertificate=true;";
    String user = "sa"; 
    String password = "123";
    try (Connection conn = DriverManager.getConnection(url, user, password);
         PreparedStatement stmt = conn.prepareStatement(sql)){
        stmt.setString(1, product.getName());
        stmt.setDouble(2, product.getPrice());
        stmt.setInt(3, product.getQuantity());
        stmt.setInt(4, product.getThreshold());
        stmt.setString(5, product.getProductCategory().toString());
        
        stmt.setString(6, product.getSku());
        int rows = stmt.executeUpdate();
        if(rows > 0){
            System.out.println("[Database] Product update Successfully : " +product.getSku());
        }
        else{
            System.out.println("[Database] Product not found for update : " +product.getSku());
        }
        
        
    }catch(SQLException e){
        System.out.println("[DB Update Error]: " +e.getMessage());
    }

}


public List<Product> loadAllProductsFromDB() {
    List<Product> dbList = new ArrayList<>();
    String sql = "SELECT * FROM Products";
    String url = "jdbc:sqlserver://DESKTOP-UOH80G4;databaseName=InventoryDB;encrypt=true;trustServerCertificate=true;";
    String user = "sa"; String password = "123";

    try (Connection conn = DriverManager.getConnection(url, user, password);
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            
            String sku = rs.getString("sku");
            String name = rs.getString("name");
            double price = rs.getDouble("price");
            int qty = rs.getInt("quantity");
            int threshold = rs.getInt("threshold");
            String typeStr = rs.getString("category");

            
            ProductCategory category = ProductCategory.valueOf(typeStr);
            Product p = productFactory.createProduct(category, sku, name, price, qty, threshold);
            
            dbList.add(p);
        }

    } catch (Exception e) {
        System.out.println("[DB Error]: " + e.getMessage());
    }
    return dbList;
}

}
    

