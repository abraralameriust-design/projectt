package AL_jazeerahcommodel;

import Data.SinglyLinkedList;
import java.time.LocalDate;
import java.util.List;

public class PurchaseInvoice {

    private int invoiceId;
    private LocalDate date;
    private Supplier supplier;
    private Employee employee;

    // هيكل البيانات
    private SinglyLinkedList<InvoiceLine> items;

    public PurchaseInvoice(int invoiceId, LocalDate date, Supplier supplier, Employee employee) {
        this.invoiceId = invoiceId;
        this.date = date;
        this.supplier = supplier;
        this.employee = employee;
        this.items = new SinglyLinkedList<>();
    }

    public int getInvoiceId() {
        return invoiceId;
    }

    public LocalDate getDate() {
        return date;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public Employee getEmployee() {
        return employee;
    }

    // نحافظ على التوقيع (لـ DAO / GUI)
    public List<InvoiceLine> getItems() {
        return items.toList();
    }

    public void setInvoiceId(int invoiceId) {
        this.invoiceId = invoiceId;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public void setItems(List<InvoiceLine> newItems) {
        items = new SinglyLinkedList<>();
        for (InvoiceLine line : newItems) {
            items.addLast(line);
        }
    }

    public void addItem(int id, Product p, int qty, double unitPrice) {
        p.addStock(qty);
        items.addLast(new InvoiceLine(id, p, qty, unitPrice));
    }

    public double calculateTotal() {
        double total = 0;
        for (InvoiceLine line : items.toList()) {
            total += line.getLineTotal();
        }
        return total;
    }

    public void printInvoice() {
        System.out.println("Purchase Invoice #" + invoiceId + " Date: " + date);
        System.out.println("Supplier: " + supplier.getName());
        for (InvoiceLine line : items.toList()) {
            line.displayLine();
        }
        System.out.println("Total: " + calculateTotal());
    }
}