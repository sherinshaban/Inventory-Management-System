package inventory.management.system;

/**
 * Factory Design Pattern to create different types of Products.
 */
public class ProductFactory {
    // تم حذف المعاملات الإضافية التي لم تكن موجودة في تعريف الدالة الأصلي
    public Product createProduct(ProductCategory category, String sku, String name, double price, int quantity, int threshold){
        switch(category){
            case ELECTRONICS:
                return new ElectronicsProduct(sku, name, price, quantity, threshold);
            case CLOTHING:
                return new ClothingProduct(sku, name, price, quantity, threshold);
            case GROCERY:
                return new GroceryProduct(sku, name, price, quantity, threshold);
                
            // === الحالة الجديدة 1: FURNITURE ===
            case FURNITURE:
                // هنا نستخدم قيم افتراضية مؤقتة للخصائص الفريدة
                return new Furniture(sku, name, price, quantity, threshold, "Wood/Metal Mix", "Standard Chair");
                
            // === الحالة الجديدة 2: OTHER ===
            case OTHER:
                // هنا نستخدم قيم افتراضية مؤقتة للخصائص الفريدة
                return new Other(sku, name, price, quantity, threshold, "Miscellaneous", "General Item");
                
            default:
                throw new IllegalArgumentException("Unsupported category: " + category);
        }
    }
}