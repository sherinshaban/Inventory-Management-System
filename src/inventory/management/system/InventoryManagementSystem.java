/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package inventory.management.system;

import javax.swing.SwingUtilities;

/**
 *
 * @author DELL
 */
public class InventoryManagementSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        // 1- Singleton
        
        Warehouse w1 = new Warehouse("Central Warehouse");
       
       // 2 - Factory 
       ProductFactory factory = new ProductFactory();
       Product laptop = factory.createProduct(ProductCategory.ELECTRONICS, "LP-100", "Dell Laptop", 21000, 5, 10);
       w1.addProduct(laptop, 5);
       
       // 3 - Prototype
       
       Product clonedLaptop = laptop.clone();// copy from original laptop
       clonedLaptop.setSku("LP-100-Copy"); // change only serial
       System.out.println("Original: "+ laptop.getSku());
       System.out.println("Cloned: "+ clonedLaptop.getSku());
       w1.addProduct(clonedLaptop, 3);
       
        // 4 - Builder
        Product specialProduct = new Product.Builder()
                .setName("Gaming Mouse")
                .setPrice(500)
                .setCategory(ProductCategory.ELECTRONICS)
                .setSku("MS-99")
                .setQuantity(50)
                .setThreshold(10)
                .build();
        w1.addProduct(specialProduct, 50);
        
        // 5- Strategy
      
        
         SwingUtilities.invokeLater(() -> {
            new InventoryGUI().setVisible(true);
            // 6- proxy
            InventoryService admin =
                new InventoryProxy("ADMIN");

        InventoryService staff =
                new InventoryProxy("STAFF");
        admin.addProduct("Laptop", 10);
        staff.updateStock("Laptop", 20);// STAFF is not allowed  admin.updateStock("Laptop", 20); if you want to update
        
        
        
        
        });
        
    }
    
}
