package inventory.management.system; // 🛑 تم توحيد اسم الحزمة

public class Other extends Product {
    private String department; // تغيير اسم الخاصية لتتوافق مع Factory
    private String notes;      // إضافة خاصية أخرى ليتوافق مع Factory

    public Other(String sku, String name, double price, int quantity, int threshold, String department, String notes) {
        super();
        
        super.setSku(sku);
        super.setName(name);
        super.setPrice(price);
        super.setQuantity(quantity);
        super.setThreshold(threshold);
        super.setCategory(ProductCategory.OTHER); // تعيين الفئة

        this.department = department;
        this.notes = notes;
    }

    // إضافة Getter/Setter
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    @Override
    public String toString() {
        return super.toString() + ", Department: " + department + ", Notes: " + notes;
    }
    
    @Override
    public Product clone() {
        // تنفيذ عملية الاستنساخ
        return new Other(this.getSku(), this.getName(), this.getPrice(), this.getQuantity(), this.getThreshold(), this.department, this.notes);
    }
}