package AL_jazeerahcomGUI;

import AL_jazeerahcommodel.Product;
import AL_jazeerahcommodel.ProductDetails;
//import AL_jazeerah.com.DAO.ProductDAO;
import AI_jazeerahcomDAO.ProductDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProductFrame extends JFrame {
    private final JFrame parent;
    private JTextField txtId, txtPrice, txtQty, txtDetailsId;
    private JTable table;
    private DefaultTableModel model;
    private ProductDAO dao = new ProductDAO();

    public ProductFrame(JFrame parent) {
        this.parent = parent;
        setTitle("Product");
        setSize(720, 480);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(8,8));

        JPanel form = new JPanel(new GridLayout(4,2,6,6));
        form.setBorder(BorderFactory.createTitledBorder("Product Info"));
        form.add(new JLabel("ID (auto):"));
        txtId = new JTextField(); txtId.setEditable(false); form.add(txtId);
        form.add(new JLabel("Price (number):"));
        txtPrice = new JTextField(); form.add(txtPrice);
        form.add(new JLabel("Quantity (number):"));
        txtQty = new JTextField(); form.add(txtQty);
        form.add(new JLabel("detailsID (number):"));
        txtDetailsId = new JTextField(); form.add(txtDetailsId);
        add(form, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"ID","Price","Quantity","detailsID"},0){public boolean isCellEditable(int r,int c){return false;}};
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btns = new JPanel();
        JButton btnAdd = new JButton("Add");
        JButton btnView = new JButton("View");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnBack = new JButton("Back");
        btns.add(btnAdd); btns.add(btnView); btns.add(btnUpdate); btns.add(btnDelete); btns.add(btnBack);
        add(btns, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> addProduct());
        btnView.addActionListener(e -> viewProducts());
        btnUpdate.addActionListener(e -> updateProduct());
        btnDelete.addActionListener(e -> deleteProduct());
        btnBack.addActionListener(e -> back());
    }

    public void viewProducts() {
        model.setRowCount(0);
        List<Product> list = dao.getAllProducts();
        for (Product p: list) {
            model.addRow(new Object[]{p.getProductId(), p.getPrice(), p.getQuantityInStock(), (p.getDetails()==null? "" : p.getDetails().getdID())});
        }
    }

    private boolean required() {
        if (txtPrice.getText().trim().isEmpty() || txtQty.getText().trim().isEmpty() || txtDetailsId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "You should fill all", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        try { Double.parseDouble(txtPrice.getText().trim()); } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Price must be a number!", "Error", JOptionPane.ERROR_MESSAGE); return false; }
        try { Integer.parseInt(txtQty.getText().trim()); } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Quantity must be a number!", "Error", JOptionPane.ERROR_MESSAGE); return false; }
        try { Integer.parseInt(txtDetailsId.getText().trim()); } catch (Exception ex) { JOptionPane.showMessageDialog(this, "detailsID must be a number!", "Error", JOptionPane.ERROR_MESSAGE); return false; }
        return true;
    }

    private void addProduct() {
        if (!required()) return;
        ProductDetails d = new ProductDetails(Integer.parseInt(txtDetailsId.getText().trim()), "", "", "", "", "", "", "", "");
        Product p = new Product(0, Double.parseDouble(txtPrice.getText().trim()), Integer.parseInt(txtQty.getText().trim()), d);
        dao.addProduct(p);
        JOptionPane.showMessageDialog(this, "Saved.");
        viewProducts();
    }

    private void updateProduct() {
        int row = table.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Please select a row."); return; }
        if (!required()) return;

        int id = Integer.parseInt(model.getValueAt(row, 0).toString());
        Product p = new Product(id, Double.parseDouble(txtPrice.getText().trim()), Integer.parseInt(txtQty.getText().trim()), null);
        dao.updateProduct(p);
        JOptionPane.showMessageDialog(this, "Updated.");
        viewProducts();
    }

    private void deleteProduct() {
        int row = table.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Please select a row."); return; }
        int id = Integer.parseInt(model.getValueAt(row, 0).toString());
        int r = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete product ID "+id+"?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) {
            dao.deleteProduct(id);
            JOptionPane.showMessageDialog(this, "Deleted.");
            viewProducts();
        }
    }

    private void back() {
        int r = JOptionPane.showConfirmDialog(this, "Are you sure you want to back?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) dispose();
    }
}
