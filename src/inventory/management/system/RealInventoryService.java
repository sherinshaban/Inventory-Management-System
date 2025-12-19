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
public class RealInventoryService implements InventoryService {

    public RealInventoryService() {
        System.out.println("Loading Inventory System...");
    }

    @Override
    public void addProduct(String name, int qty) {
        System.out.println("Product Added: " + name + " | Qty: " + qty);
    }

    @Override
    public void updateStock(String name, int qty) {
        System.out.println("Stock Updated: " + name + " | New Qty: " + qty);
    }
}
