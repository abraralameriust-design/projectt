package AL_jazeerahcommodel;

public class InvoiceLine {

    public int inLnId;
    private Product product;
    private int quantity;
    private double unitPrice;

    // constructor مع ID
    public InvoiceLine(int inLnId, Product product, int quantity, double unitPrice) {
        this.inLnId = inLnId;
        this.product = product;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    // constructor بدون ID
    public InvoiceLine(Product product, int quantity, double unitPrice) {
        this.product = product;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public double getLineTotal() {
        return product.getPrice() * quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getInLnId() {
        return inLnId;
    }

    public void setInLnId(int inLnId) {
        this.inLnId = inLnId;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public void displayLine() {
        product.displayProduct();
        System.out.println(
                "Qty: " + quantity +
                        " Unit Price: " + unitPrice +
                        " Total: " + getLineTotal()
        );
    }
}