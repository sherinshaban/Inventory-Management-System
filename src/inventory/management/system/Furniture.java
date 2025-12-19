package inventory.management.system; // 🛑 تم توحيد اسم الحزمة

public class Furniture extends Product {
    private String material; 
    private String furnitureType; // إضافة خاصية أخرى ليتوافق مع Factory

    // المنشئ الجديد: يجب أن يقبل نفس خصائص الأب + الخصائص الفريدة
    public Furniture(String sku, String name, double price, int quantity, int threshold, String material, String furnitureType) {
        super(); // استدعاء منشئ الأب الافتراضي
        
        // تعيين خصائص الأب (Product)
        super.setSku(sku);
        super.setName(name);
        super.setPrice(price);
        super.setQuantity(quantity);
        super.setThreshold(threshold);
        super.setCategory(ProductCategory.FURNITURE); // تعيين الفئة

        // تعيين الخصائص الفريدة
        this.material = material;
        this.furnitureType = furnitureType;
    }

    // إضافة Getter/Setter لـ furnitureType
    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }
    public String getFurnitureType() { return furnitureType; }
    public void setFurnitureType(String furnitureType) { this.furnitureType = furnitureType; }


    @Override
    public String toString() {
        return super.toString() + ", Material: " + material + ", Type: " + furnitureType;
    }
    
    @Override
    public Product clone() {
        // تنفيذ عملية الاستنساخ
        return new Furniture(this.getSku(), this.getName(), this.getPrice(), this.getQuantity(), this.getThreshold(), this.material, this.furnitureType);
    }
}