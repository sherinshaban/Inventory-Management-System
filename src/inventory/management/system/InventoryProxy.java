/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package inventory.management.system;

/**
 *
 * @author Hp ETC
 */
public class InventoryProxy implements InventoryService {

    private RealInventoryService realInventory;
    private String userRole;

    public InventoryProxy(String userRole) {
        this.userRole = userRole;
    }

    @Override
    public void addProduct(String name, int qty) {
        if (userRole.equals("ADMIN")) {
            if (realInventory == null) {
                realInventory = new RealInventoryService();
            }
            System.out.println("LOG: Add Product");
            realInventory.addProduct(name, qty);
        } else {
            System.out.println("Access Denied: Only Admin can add products.");
        }
    }

    @Override
    public void updateStock(String name, int qty) {
        if (userRole.equals("ADMIN")) {
            if (realInventory == null) {
                realInventory = new RealInventoryService();
            }
            System.out.println("LOG: Update Stock");
            realInventory.updateStock(name, qty);
        } else {
            System.out.println("Access Denied: Only Admin can update stock.");
        }
    }
}


