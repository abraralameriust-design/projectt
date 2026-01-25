package AI_jazeerahcomDAO;

import AL_jazeerahcommodel.Supplier;
import Data.CircularLinkedList;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

public class SupplierDAO {

    // 🔹 هيكل البيانات (Circular)
    private CircularLinkedList<Supplier> supplierList;

    public SupplierDAO() {
        supplierList = new CircularLinkedList<>();
    }

    // إضافة مورد
    public void addSupplier(Supplier supplier) {

        // 1️⃣ إضافة إلى هيكل البيانات
        supplierList.addLast(supplier);

        // 2️⃣ إضافة إلى قاعدة البيانات
        try (Connection conn = DBConnection.getConnection()) {
            String sql =
                    "INSERT INTO Supplier(name, Phone, comanyName, comanyPhone) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, supplier.getName());
            stmt.setString(2, supplier.getPhone());
            stmt.setString(3, supplier.getCompanyName());
            stmt.setString(4, supplier.getCompanyPhone());
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // جلب جميع الموردين
    public List<Supplier> getAllSuppliers() {

        // إعادة تحميل الهيكل
        supplierList = new CircularLinkedList<>();

        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM Supplier";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Supplier supplier = new Supplier(
                        rs.getString("name"),
                        rs.getString("Phone"),
                        rs.getString("comanyName"),
                        rs.getString("comanyPhone")
                );
                supplierList.addLast(supplier);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // تحويل الهيكل إلى List للواجهة
        return supplierList.toList();
    }

    // حذف مورد
    public void deleteSupplier(String name) {

        // 1️⃣ حذف من هيكل البيانات
        supplierList.removeIf(s -> s.getName().equals(name));

        // 2️⃣ حذف من قاعدة البيانات
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "DELETE FROM Supplier WHERE name = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, name);
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // تحديث مورد
    public void updateSupplier(Supplier supplier) {

        // 1️⃣ تحديث داخل هيكل البيانات
        supplierList.updateIf(
                s -> s.getName().equals(supplier.getName()),
                supplier
        );

        // 2️⃣ تحديث في قاعدة البيانات
        String sql =
                "UPDATE Supplier SET Phone = ?, comanyName = ?, comanyPhone = ? WHERE name = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, supplier.getPhone());
            stmt.setString(2, supplier.getCompanyName());
            stmt.setString(3, supplier.getCompanyPhone());
            stmt.setString(4, supplier.getName());
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void display() {
        getAllSuppliers().forEach(s ->
                System.out.println(
                        s.getName() + " | " +
                                s.getCompanyName() + " | " +
                                s.getPhone()
                )
        );
    }
}