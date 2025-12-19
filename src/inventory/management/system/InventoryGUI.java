/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inventory.management.system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;

public class InventoryGUI extends JFrame {

    private JTextField txtSku, txtName, txtPrice, txtQty, txtThreshold;
    private JComboBox<ProductCategory> comboType;
    private JTable table;
    private DefaultTableModel tableModel;

    private InventoryManager manager;
    private Warehouse mainWarehouse; 
    private ProductFactory factory;

    public InventoryGUI() {
        // Init core logic
         manager = InventoryManager.getInstance();// Singleton
        mainWarehouse = new Warehouse("Main Store");
        manager.addWarehouse(mainWarehouse);
        factory = new ProductFactory(); // Factory

        setTitle("Inventory Management System (Design Patterns Project)");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- Input Panel ---
        JPanel inputPanel = new JPanel(new GridLayout(3, 4, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add New Product"));

        inputPanel.add(new JLabel("Type:"));
        comboType = new JComboBox<>(ProductCategory.values());
        inputPanel.add(comboType);

        inputPanel.add(new JLabel("SKU:"));
        txtSku = new JTextField();
        inputPanel.add(txtSku);

        inputPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        inputPanel.add(txtName);

        inputPanel.add(new JLabel("Price:"));
        txtPrice = new JTextField();
        inputPanel.add(txtPrice);

        inputPanel.add(new JLabel("Quantity:"));
        txtQty = new JTextField();
        inputPanel.add(txtQty);

        inputPanel.add(new JLabel("Threshold:"));
        txtThreshold = new JTextField();
        inputPanel.add(txtThreshold);

        add(inputPanel, BorderLayout.NORTH);

        // --- Table ---
        String[] columnNames = {"SKU", "Type", "Name", "Price", "Qty", "Threshold"};
        tableModel = new DefaultTableModel(columnNames, 0);
        table = new JTable(tableModel);
        
       
table.addMouseListener(new java.awt.event.MouseAdapter() {
    @Override
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            txtSku.setText(tableModel.getValueAt(selectedRow, 0).toString());
            
            txtSku.setEditable(false); 
            
            comboType.setSelectedItem(tableModel.getValueAt(selectedRow, 1)); // النوع
            txtName.setText(tableModel.getValueAt(selectedRow, 2).toString());
            txtPrice.setText(tableModel.getValueAt(selectedRow, 3).toString());
            txtQty.setText(tableModel.getValueAt(selectedRow, 4).toString());
            txtThreshold.setText(tableModel.getValueAt(selectedRow, 5).toString());
        }
    }
});
        
        add(new JScrollPane(table), BorderLayout.CENTER);

        // --- Button Panel ---
        JPanel buttonPanel = new JPanel();
        
        JButton btnAdd = new JButton("Add Product (Factory)");
        JButton btnClone = new JButton("Clone Selected (Prototype)");
       
        JButton btnDelete = new JButton("Delete Selected"); // NEW BUTTON
        JButton btnLoad = new JButton("Load Data form DB");
        JButton btnUpdate = new JButton("Update Selected");


        // Coloring
        btnAdd.setBackground(new Color(144, 238, 144)); // Light green
        btnClone.setBackground(new Color(173, 216, 230)); // Light blue
        btnDelete.setBackground(new Color(255, 182, 193)); // Light red/pink
        btnLoad.setBackground(Color.lightGray);
        btnUpdate.setBackground(Color.magenta);
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnClone);
       
        buttonPanel.add(btnDelete); // ADDED TO PANEL
        buttonPanel.add(btnLoad);
        buttonPanel.add(btnUpdate);
        add(buttonPanel, BorderLayout.SOUTH);

        // ==========================================
        //           (LOGIC) Action Listeners
        // ==========================================

        // 1. Factory Logic
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addProductUsingFactory();
            }
        });

        // 2. Prototype Logic
        btnClone.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cloneSelectedProduct();
            }
        });
        
        // 3. Singleton & Strategy Logic


        // 4. Delete Logic
        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteSelectedProduct();
            }
        });
        
        btnLoad.addActionListener(e -> {
    
    tableModel.setRowCount(0);

    java.util.List<Product> products = manager.loadAllProductsFromDB();

 
    for (Product p : products) {
        Object[] row = {
            p.getSku(), p.getProductCategory(), p.getName(), 
            p.getPrice(), p.getQuantity(), p.getThreshold()
        };
        tableModel.addRow(row);
        
        mainWarehouse.addProduct(p, p.getQuantity());
    }
    JOptionPane.showMessageDialog(this, "Data Loaded Successfully!");
});
        
        btnUpdate.addActionListener(e -> {
    int selectedRow = table.getSelectedRow();
    
    
    if (selectedRow != -1) {
        try {
            
            String sku = txtSku.getText(); 
            String name = txtName.getText();
            double price = Double.parseDouble(txtPrice.getText());
            int qty = Integer.parseInt(txtQty.getText());
            int threshold = Integer.parseInt(txtThreshold.getText());
            ProductCategory type = (ProductCategory) comboType.getSelectedItem();

            Product updatedProduct = factory.createProduct(type, sku, name, price, qty, threshold);

            manager.updateProductInDB(updatedProduct);

            
            tableModel.setValueAt(type, selectedRow, 1);
            tableModel.setValueAt(name, selectedRow, 2);
            tableModel.setValueAt(price, selectedRow, 3);
            tableModel.setValueAt(qty, selectedRow, 4);
            tableModel.setValueAt(threshold, selectedRow, 5);

            txtSku.setEditable(true);
            txtSku.setText(""); txtName.setText(""); txtPrice.setText("");
            txtQty.setText(""); txtThreshold.setText("");

            JOptionPane.showMessageDialog(this, "Product Updated Successfully!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error in updating: " + ex.getMessage());
        }
    } else {
        JOptionPane.showMessageDialog(this, "Please select a product from the table first!");
    }
});
    }

    private void addProductUsingFactory() {
        try {
            ProductCategory type = (ProductCategory) comboType.getSelectedItem();
            String sku = txtSku.getText();
            String name = txtName.getText();
            double price = Double.parseDouble(txtPrice.getText());
            int qty = Integer.parseInt(txtQty.getText());
            int threshold = Integer.parseInt(txtThreshold.getText());

            Product p = factory.createProduct(type, sku, name, price, qty, threshold);
            mainWarehouse.addProduct(p, qty);
            

            Object[] row = {p.getSku(), p.getProductCategory(), p.getName(), p.getPrice(), p.getQuantity(), p.getThreshold()};
            tableModel.addRow(row);
            manager.saveProductToDB(p);

            // Clear fields
            txtSku.setText(""); txtName.setText(""); txtPrice.setText("");
            txtQty.setText(""); txtThreshold.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: Please check inputs! " + ex.getMessage());
        }
    }

    private void cloneSelectedProduct() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a product to clone!");
            return;
        }

        String sku = (String) tableModel.getValueAt(selectedRow, 0);
        Product originalProduct = mainWarehouse.getProductBySku(sku);

        if (originalProduct != null) {
            Product clonedProduct = originalProduct.clone();
            clonedProduct.setSku(sku + "-COPY");
            
            mainWarehouse.addProduct(clonedProduct, clonedProduct.getQuantity());
            manager.saveProductToDB(clonedProduct);
            
            Object[] row = {
                clonedProduct.getSku(), 
                clonedProduct.getProductCategory(), 
                clonedProduct.getName(), 
                clonedProduct.getPrice(), 
                clonedProduct.getQuantity(), 
                clonedProduct.getThreshold()
            };
            tableModel.addRow(row);
            JOptionPane.showMessageDialog(this, "Product Cloned Successfully!");
        }
    }

    private void deleteSelectedProduct() {
        int selectedRow = table.getSelectedRow();
        
        // 1. Check if selection exists
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a product to delete!");
            return;
        }

        // 2. Get identifying info (SKU is in column 0)
        String sku = (String) tableModel.getValueAt(selectedRow, 0);

        // 3. Confirm with user
        int response = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete product: " + sku + "?", 
            "Confirm Deletion", 
            JOptionPane.YES_NO_OPTION);

        if (response == JOptionPane.YES_OPTION) {
            // 4. Remove from backend Warehouse
            // (Note: Ensure your Warehouse class has a removeProduct(String sku) method)
            mainWarehouse.removeProduct(sku); 

            // 5. Remove from UI Table
            tableModel.removeRow(selectedRow);
            manager.deleteProductFromDB(sku);
            JOptionPane.showMessageDialog(this, "Product deleted successfully.");
        }
    }
}