package AI_jazeerahcomDAO;

import AL_jazeerahcommodel.SaleInvoice;
import AL_jazeerahcommodel.InvoiceLine;
import AL_jazeerahcommodel.Product;
import Data.SLinkedQueue;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;

public class SaleInvoiceDao {

    // 🔹 هيكل البيانات (Queue)
    private SLinkedQueue<SaleInvoice> invoiceList;

    public SaleInvoiceDao() {
        invoiceList = new SLinkedQueue<>();
    }

    // إضافة فاتورة بيع كاملة مع الأسطر
    public void addSaleInvoice(SaleInvoice invoice) {
        try (Connection conn = DBConnection.getConnection()) {

            // 1️⃣ إضافة الفاتورة الأساسية
            String sqlInvoice =
                    "INSERT INTO sale_invoice (date, employee_id, paymentType) VALUES (?, ?, ?)";

            PreparedStatement stmtInvoice =
                    conn.prepareStatement(sqlInvoice, Statement.RETURN_GENERATED_KEYS);

            stmtInvoice.setDate(1, java.sql.Date.valueOf(invoice.getDate()));
            stmtInvoice.setInt(2, invoice.getEmployee().getEmployeeId());
            stmtInvoice.setString(3, invoice.getPaymentType());
            stmtInvoice.executeUpdate();

            ResultSet rs = stmtInvoice.getGeneratedKeys();
            if (rs.next()) {
                invoice.setInvoiceId(rs.getInt(1));
            }

            // 2️⃣ إضافة الأسطر
            String sqlLine =
                    "INSERT INTO invoice_line (product_id, quantity, unitPrice, invoice_id) VALUES (?, ?, ?, ?)";

            for (InvoiceLine line : invoice.getItems()) {
                try (PreparedStatement stmtLine = conn.prepareStatement(sqlLine)) {
                    Product p = line.getProduct();
                    stmtLine.setInt(1, p.getProductId());
                    stmtLine.setInt(2, line.getQuantity());
                    stmtLine.setDouble(3, line.getUnitPrice());
                    stmtLine.setInt(4, invoice.getInvoiceId());
                    stmtLine.executeUpdate();
                }
            }

            // 3️⃣ إضافة الفاتورة إلى هيكل البيانات
            invoiceList.enqueue(invoice);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // استرجاع كل فواتير البيع
    public List<SaleInvoice> getAllSaleInvoices() {

        // إعادة تحميل الهيكل
        invoiceList = new SLinkedQueue<>();

        String sqlInvoice =
                "SELECT si.id AS invoiceId, si.date, si.paymentType " +
                        "FROM sale_invoice si";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmtInvoice = conn.prepareStatement(sqlInvoice);
             ResultSet rsInvoice = stmtInvoice.executeQuery()) {

            while (rsInvoice.next()) {

                SaleInvoice invoice = new SaleInvoice(
                        rsInvoice.getInt("invoiceId"),
                        rsInvoice.getDate("date").toLocalDate(),
                        null, // Employee
                        null, // Customer
                        rsInvoice.getString("paymentType")
                );

                // جلب أسطر الفاتورة
                String sqlLines =
                        "SELECT il.product_id, il.quantity, il.unitPrice, p.price, p.quantityInStock " +
                                "FROM invoice_line il " +
                                "JOIN product p ON il.product_id = p.id " +
                                "WHERE il.invoice_id = ?";

                try (PreparedStatement stmtLine = conn.prepareStatement(sqlLines)) {
                    stmtLine.setInt(1, invoice.getInvoiceId());
                    ResultSet rsLine = stmtLine.executeQuery();

                    while (rsLine.next()) {
                        Product product = new Product(
                                rsLine.getInt("product_id"),
                                rsLine.getDouble("price"),
                                rsLine.getInt("quantityInStock"),
                                null
                        );

                        InvoiceLine line = new InvoiceLine(
                                product,
                                rsLine.getInt("quantity"),
                                rsLine.getDouble("unitPrice")
                        );

                        invoice.getItems().add(line);
                    }
                }

                invoiceList.enqueue(invoice);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // تحويل الهيكل إلى List للواجهة
        return invoiceList.toList();
    }

    // حذف فاتورة بيع كاملة
    public void deleteSaleInvoice(int invoiceId) {

        // 1️⃣ حذف من هيكل البيانات
        invoiceList.removeIf(inv -> inv.getInvoiceId() == invoiceId);

        try (Connection conn = DBConnection.getConnection()) {

            // حذف الأسطر
            String sqlLines = "DELETE FROM invoice_line WHERE invoice_id = ?";
            try (PreparedStatement stmtLine = conn.prepareStatement(sqlLines)) {
                stmtLine.setInt(1, invoiceId);
                stmtLine.executeUpdate();
            }

            // حذف الفاتورة
            String sqlInvoice = "DELETE FROM sale_invoice WHERE id = ?";
            try (PreparedStatement stmtInvoice = conn.prepareStatement(sqlInvoice)) {
                stmtInvoice.setInt(1, invoiceId);
                stmtInvoice.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void display() {
        getAllSaleInvoices().forEach(inv -> {
            System.out.println("Invoice #" + inv.getInvoiceId()
                    + " Payment: " + inv.getPaymentType());
            inv.getItems().forEach(line ->
                    System.out.println(
                            "  Product: " + line.getProduct().getProductId() +
                                    " Qty: " + line.getQuantity()
                    )
            );
        });
    }
}