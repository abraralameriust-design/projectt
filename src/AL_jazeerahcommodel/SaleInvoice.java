package AL_jazeerahcommodel;

import Data.SinglyLinkedList;
import java.time.LocalDate;
import java.util.List;

public class SaleInvoice {

    private int invoiceId;
    private LocalDate date;
    private Employee employee;
    private Customer customer;
    private String paymentType;

    // هيكل البيانات
    private SinglyLinkedList<InvoiceLine> items;

    public SaleInvoice(int invoiceId, LocalDate date, Employee employee,
                       Customer customer, String paymentType) {
        this.invoiceId = invoiceId;
        this.date = date;
        this.employee = employee;
        this.customer = customer;
        this.paymentType = paymentType;
        this.items = new SinglyLinkedList<>();
    }

    public int getInvoiceId() {
        return invoiceId;
    }

    public LocalDate getDate() {
        return date;
    }

    public Employee getEmployee() {
        return employee;
    }

    public Customer getCustomer() {
        return customer;
    }

    // نحافظ على التوقيع
    public List<InvoiceLine> getItems() {
        return items.toList();
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setInvoiceId(int invoiceId) {
        this.invoiceId = invoiceId;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public void setItems(List<InvoiceLine> newItems) {
        items = new SinglyLinkedList<>();
        for (InvoiceLine line : newItems) {
            items.addLast(line);
        }
    }

    public void addItem(int id, Product p, int qty, double unitPrice) {
        // عند البيع ننقص المخزون
        p.reduceStock(qty);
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
        System.out.println("Sale Invoice #" + invoiceId + " Date: " + date);
        System.out.println("Customer: " + customer.getName());
        for (InvoiceLine line : items.toList()) {
            line.displayLine();
        }
        System.out.println("Total: " + calculateTotal() + " Payment: " + paymentType);
    }
}