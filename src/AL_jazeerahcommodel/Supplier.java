package AL_jazeerahcommodel;

public class Supplier extends Person {
    private int supID;
    private String companyName;
    private String companyPhone;

    public Supplier( int supID,String name, String phone, String companyName, String companyPhone) {
        super(name, phone);
        this.companyName = companyName;
        this.companyPhone = companyPhone;
        this.supID = supID;
    }
    public Supplier( String name, String phone, String companyName, String companyPhone) {
        super(name, phone);
        this.companyName = companyName;
        this.companyPhone = companyPhone;

    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCompanyPhone() {
        return companyPhone;
    }

    public void setCompanyPhone(String companyPhone) {
        this.companyPhone = companyPhone;
    }

    public int getSupID() {
        return supID;
    }

    public void setSupID(int supID) {
        this.supID = supID;
    }

    @Override
    public boolean displayInfo() {
        System.out.println("Supplier: " + getName() + " Company: " + companyName);
        return false;
    }
}

