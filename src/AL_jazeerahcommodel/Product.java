package AL_jazeerahcommodel;

public class Product {

    private int productId;
    private double price;
    private int quantityInStock;
    private ProductDetails details;

    // 🔹 Constructor كامل
    public Product(int productId, double price, int quantityInStock, ProductDetails details) {
        this.productId = productId;
        this.price = price;
        this.quantityInStock = quantityInStock;
        this.details = details;
    }

    // 🔹 Constructor فارغ (لـ DAO / GUI)
    public Product() {
    }

    public int getProductId() {
        return productId;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantityInStock() {
        return quantityInStock;
    }

    public ProductDetails getDetails() {
        return details;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantityInStock(int quantityInStock) {
        this.quantityInStock = quantityInStock;
    }

    public void setDetails(ProductDetails details) {
        this.details = details;
    }

    // ====== منطق إدارة المخزون ======

    public void addStock(int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("Quantity to add must be positive");
        }
        quantityInStock += qty;
    }

    public void reduceStock(int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("Quantity to reduce must be positive");
        }
        if (qty > quantityInStock) {
            throw new IllegalArgumentException(
                    "Not enough stock for product " + productId
            );
        }
        quantityInStock -= qty;
    }

    public void displayProduct() {
        System.out.println(
                "Product #" + productId +
                        " - " + (details != null ? details.getName() : "") +
                        " Price: " + price +
                        " InStock: " + quantityInStock
        );
    }
}