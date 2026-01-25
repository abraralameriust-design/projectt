package AI_jazeerahcomDAO;

import AL_jazeerahcommodel.InvoiceLine;
import AL_jazeerahcommodel.Product;
import Data.SLinkedQueue;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

public class InvoiceLineDao {

    // 🔹 هيكل البيانات (Queue)
    private SLinkedQueue<InvoiceLine> invoiceLines;

    public InvoiceLineDao() {
        invoiceLines = new SLinkedQueue<>();
    }

    // إضافة سطر فاتورة
    public void addInvoiceLine(InvoiceLine line, int invoiceId) {

        // 1️⃣ إضافة إلى هيكل البيانات
        invoiceLines.enqueue(line);

        // 2️⃣ إضافة إلى قاعدة البيانات
        String sql = "INSERT INTO invoice_line (productId, Quantity, unitPrice, id) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, line.getProduct().getProductId());
            stmt.setInt(2, line.getQuantity());
            stmt.setDouble(3, line.getUnitPrice());
            stmt.setInt(4, invoiceId);
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // استرجاع كل أسطر فاتورة معينة
    public List<InvoiceLine> getInvoiceLines(int invoiceId) {

        // إعادة تحميل الهيكل من DB
        invoiceLines = new SLinkedQueue<>();

        String sql =
                "SELECT il.id, il.quantity, il.unitPrice, " +
                        "p.id AS productId, p.price, p.quantityInStock " +
                        "FROM invoiceline il " +
                        "JOIN product p ON il.productid = p.id " +
                        "WHERE il.id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, invoiceId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Product product = new Product(
                        rs.getInt("productId"),
                        rs.getDouble("price"),
                        rs.getInt("quantityInStock"),
                        null
                );

                InvoiceLine line = new InvoiceLine(
                        rs.getInt("id"),
                        product,
                        rs.getInt("quantity"),
                        rs.getDouble("unitPrice")
                );

                invoiceLines.enqueue(line);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // تحويل الهيكل إلى List للواجهة
        return invoiceLines.toList();
    }

    // حذف سطر فاتورة
    public void deleteInvoiceLine(int lineId) {

        // 1️⃣ حذف من الهيكل
        invoiceLines.removeIf(line -> line.getInLnId() == lineId);

        // 2️⃣ حذف من قاعدة البيانات
        String sql = "DELETE FROM invoiceline WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, lineId);
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // تحديث سطر فاتورة
    public void updateInvoiceLine(int lineId, InvoiceLine line) {

        // 1️⃣ تحديث داخل الهيكل
        invoiceLines.updateIf(
                l -> l.getInLnId() == lineId,
                line
        );

        // 2️⃣ تحديث في قاعدة البيانات
        String sql = "UPDATE invoiceline SET productId=?, Quantity=?, unitPrice=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, line.getProduct().getProductId());
            stmt.setInt(2, line.getQuantity());
            stmt.setDouble(3, line.getUnitPrice());
            stmt.setInt(4, lineId);
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void display(int invoiceId) {
        getInvoiceLines(invoiceId).forEach(line ->
                System.out.println(
                        line.getInLnId() + " | " +
                                line.getQuantity() + " | " +
                                line.getUnitPrice()
                )
        );
    }
}