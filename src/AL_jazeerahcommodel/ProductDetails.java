
package AL_jazeerahcommodel;

public class ProductDetails {
    private int dID;
    private String name;
    private String type;
    private String model;
    private String brand;
    private String color;
    private String manufacture;
    private String storageCapacity;
    private String ramCapacity;

    public ProductDetails(int dID, String name,String type, String model, String brand,
                          String color, String manufacture,String storageCapacity, String ramCapacity) {
        this.dID = dID;
        this.name = name;
        this.type = type;
        this.model = model;
        this.brand = brand;
        this.color = color;
        this.manufacture = manufacture;
        this.storageCapacity = storageCapacity;
        this.ramCapacity = ramCapacity;
    }

    public String getBrand() { return brand; }
    public String getModel() { return model; }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getColor() {
        return color;
    }

    public String getManufacture() {
        return manufacture;
    }

    public String getStorageCapacity() {
        return storageCapacity;
    }

    public String getRamCapacity() {
        return ramCapacity;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setManufacture(String manufacture) {
        this.manufacture = manufacture;
    }

    public void setStorageCapacity(String storageCapacity) {
        this.storageCapacity = storageCapacity;
    }

    public void setRamCapacity(String ramCapacity) {
        this.ramCapacity = ramCapacity;
    }

    public int getdID() {
        return dID;
    }

    public void setdID(int dID) {
        this.dID = dID;
    }

}


