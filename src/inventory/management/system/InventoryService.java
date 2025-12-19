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
public interface InventoryService {
    void addProduct(String name, int qty);
    void updateStock(String name, int qty);
}
