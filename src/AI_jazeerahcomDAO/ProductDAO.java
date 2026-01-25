package AI_jazeerahcomDAO;

import AL_jazeerahcommodel.Product;
import Data.SinglyLinkedList;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

public class ProductDAO {

    // 🔹 هيكل البيانات
    private SinglyLinkedList<Product> productList;

    public ProductDAO() {
        productList = new SinglyLinkedList<>();
    }

    // إضافة منتج (تفاصيل موجودة مسبقًا)
    public void addProduct(Product product) {

        // 1️⃣ إضافة إلى هيكل البيانات
        productList.addLast(product);

        // 2️⃣ إضافة إلى قاعدة البيانات
        String sql = "INSERT INTO product (price, quantityInStock, detaisID) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, product.getPrice());
            stmt.setInt(2, product.getQuantityInStock());
            stmt.setInt(3, product.getDetails().getdID());
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // استرجاع كل المنتجات
    public List<Product> getAllProducts() {

        // إعادة تحميل الهيكل من قاعدة البيانات
        productList = new SinglyLinkedList<>();

        String sql = "SELECT * FROM product";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Product product = new Product(
                        rs.getInt("id"),
                        rs.getDouble("price"),
                        rs.getInt("quantityInStock"),
                        null   // التفاصيل تُدار في ProductDetails DAO
                );
                productList.addLast(product);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // تحويل الهيكل إلى List للواجهة
        return productList.toList();
    }

    // تحديث المنتج (السعر والكمية)
    public void updateProduct(Product product) {

        // 1️⃣ تحديث داخل هيكل البيانات
        productList.updateIf(
                p -> p.getProductId() == product.getProductId(),
                product
        );

        // 2️⃣ تحديث في قاعدة البيانات
        String sql = "UPDATE product SET price = ?, quantityInStock = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, product.getPrice());
            stmt.setInt(2, product.getQuantityInStock());
            stmt.setInt(3, product.getProductId());
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // حذف المنتج
    public void deleteProduct(int productId) {

        // 1️⃣ حذف من هيكل البيانات
        productList.removeIf(p -> p.getProductId() == productId);

        // 2️⃣ حذف من قاعدة البيانات
        String sql = "DELETE FROM product WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, productId);
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void display() {
        getAllProducts().forEach(p ->
                System.out.println(
                        p.getProductId() + " | " +
                                p.getPrice() + " | " +
                                p.getQuantityInStock()
                )
        );
    }
}