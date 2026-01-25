package AI_jazeerahcomDAO;

import AL_jazeerahcommodel.ProductDetails;
import Data.SinglyLinkedList;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

public class PDDAO {

    // 🔹 هيكل البيانات
    private SinglyLinkedList<ProductDetails> pdList;

    public PDDAO() {
        pdList = new SinglyLinkedList<>();
    }

    // إضافة تفاصيل منتج
    public void addPD(ProductDetails pd) {

        // 1️⃣ إضافة إلى هيكل البيانات
        pdList.addLast(pd);

        // 2️⃣ إضافة إلى قاعدة البيانات
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO ProductDetails(dID, name, type, model, brand, color, manufacture, storageCapacity, ramCapacity) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, pd.getdID());
            stmt.setString(2, pd.getName());
            stmt.setString(3, pd.getType());
            stmt.setString(4, pd.getModel());
            stmt.setString(5, pd.getBrand());
            stmt.setString(6, pd.getColor());
            stmt.setString(7, pd.getManufacture());
            stmt.setString(8, pd.getStorageCapacity());
            stmt.setString(9, pd.getRamCapacity());
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // جلب كل تفاصيل المنتجات
    public List<ProductDetails> getAllEPDs() {

        // إعادة تحميل الهيكل من قاعدة البيانات
        pdList = new SinglyLinkedList<>();

        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM ProductDetails";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                ProductDetails pd = new ProductDetails(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("type"),
                        rs.getString("model"),
                        rs.getString("brand"),
                        rs.getString("color"),
                        rs.getString("manufacture"),
                        rs.getString("storageCapacity"),
                        rs.getString("ramCapacity")
                );
                pd.setdID(rs.getInt("id"));
                pdList.addLast(pd);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // تحويل الهيكل إلى List للواجهة
        return pdList.toList();
    }

    // حذف تفاصيل منتج
    public void deletePD(int id) {

        // 1️⃣ حذف من هيكل البيانات
        pdList.removeIf(pd -> pd.getdID() == id);

        // 2️⃣ حذف من قاعدة البيانات
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "DELETE FROM ProductDetails WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // تحديث تفاصيل منتج
    public void updatePD(ProductDetails pd) {

        // 1️⃣ تحديث داخل الهيكل
        pdList.updateIf(
                p -> p.getdID() == pd.getdID(),
                pd
        );

        // 2️⃣ تحديث في قاعدة البيانات
        String sql = "UPDATE ProductDetails SET name = ?, type = ?, model = ?, brand = ?, color = ?, manufacture = ?, storageCapacity = ?, ramCapacity = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, pd.getName());
            stmt.setString(2, pd.getType());
            stmt.setString(3, pd.getModel());
            stmt.setString(4, pd.getBrand());
            stmt.setString(5, pd.getColor());
            stmt.setString(6, pd.getManufacture());
            stmt.setString(7, pd.getStorageCapacity());
            stmt.setString(8, pd.getRamCapacity());
            stmt.setInt(9, pd.getdID());
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void display() {
        getAllEPDs().forEach(pd ->
                System.out.println(
                        pd.getdID() + " | " +
                                pd.getName() + " | " +
                                pd.getBrand()
                )
        );
    }
}