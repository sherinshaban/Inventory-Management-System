/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inventory.management.system;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author DELL
 */
public class Warehouse {
    private String name;
    private String location;
    private Map<String, Product> products;
    
    public Warehouse(String name){
        this.name = name;
        this.products = new HashMap<>();
    }
    public void addProduct(Product product,int quantity){
        String sku = product.getSku();
        if(products.containsKey(sku)){
            Product existingProduct = products.get(sku);
            existingProduct.setQuantity(existingProduct.getQuantity()+quantity);
        }
        else{
            product.setQuantity(quantity);
            products.put(sku, product);
        }
        System.out.println(quantity+" units of "+product.getName()+" added to "+name);
    }
    public void removeProduct(String sku) {
   ;
}
    public Product getProductBySku(String sku){
        return products.get(sku);
    }
    public Collection<Product> getAllProducts(){
       return products.values();
    }
}
