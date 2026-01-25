package AL_jazeerahcomGUI;

import AL_jazeerahcommodel.InvoiceLine;
import AL_jazeerahcommodel.Product;
import AI_jazeerahcomDAO.InvoiceLineDao;
import AI_jazeerahcomDAO.ProductDAO;

import javax.swing.*;
import java.awt.*;

public class SalePurchaseFrame extends JFrame {
    private final JFrame parent;
    private final boolean isSale; // true = Sale, false = Purchase
    private JTextField txtProductId, txtQuantity, txtUnitPrice;
    private InvoiceLineDao lineDao = new InvoiceLineDao();
    private ProductDAO productDAO = new ProductDAO();

    public SalePurchaseFrame(JFrame parent, boolean isSale) {
        this.parent = parent;
        this.isSale = isSale;
        setTitle(isSale ? "Sale" : "Purchase");
        setSize(420, 300);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(8,8));

        JPanel form = new JPanel(new GridLayout(3,2,6,6));
        form.setBorder(BorderFactory.createTitledBorder(isSale ? "Sale Invoice" : "Purchase Invoice"));
        form.add(new JLabel("Product ID (number):"));
        txtProductId = new JTextField(); form.add(txtProductId);
        form.add(new JLabel("Quantity (number):"));
        txtQuantity = new JTextField(); form.add(txtQuantity);
        form.add(new JLabel("Unit Price (number):"));
        txtUnitPrice = new JTextField(); form.add(txtUnitPrice);
        add(form, BorderLayout.CENTER);

        JPanel btns = new JPanel();
        JButton btnSave = new JButton("Save");
        JButton btnBack = new JButton("Back");
        btns.add(btnSave); btns.add(btnBack);
        add(btns, BorderLayout.SOUTH);

        btnSave.addActionListener(e -> save());
        btnBack.addActionListener(e -> {
            int r = JOptionPane.showConfirmDialog(this, "Are you sure you want to back?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (r == JOptionPane.YES_OPTION) dispose();
        });
    }

    private boolean required() {
        if (txtProductId.getText().trim().isEmpty() || txtQuantity.getText().trim().isEmpty() || txtUnitPrice.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "You should fill all", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        try { Integer.parseInt(txtProductId.getText().trim()); } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Product ID must be a number!", "Error", JOptionPane.ERROR_MESSAGE); return false; }
        try { Integer.parseInt(txtQuantity.getText().trim()); } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Quantity must be a number!", "Error", JOptionPane.ERROR_MESSAGE); return false; }
        try { Double.parseDouble(txtUnitPrice.getText().trim()); } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Unit Price must be a number!", "Error", JOptionPane.ERROR_MESSAGE); return false; }
        return true;
    }

    private void save() {
        if (!required()) return;
        int productId = Integer.parseInt(txtProductId.getText().trim());
        int qty = Integer.parseInt(txtQuantity.getText().trim());
        double up = Double.parseDouble(txtUnitPrice.getText().trim());

        // احفظ سطر الفاتورة
        InvoiceLine line = new InvoiceLine(0, new Product(productId, 0.0, 0, null), qty, up);
        InvoiceLineDao p=new InvoiceLineDao();
        p.addInvoiceLine(line, productId);

        // عدل المخزون
        int delta = isSale ? -qty : qty;
        Product a=new Product();
        a.reduceStock(qty);
        JOptionPane.showMessageDialog(this, (isSale ? "Sale" : "Purchase") + " saved and stock adjusted.");
        txtProductId.setText(""); txtQuantity.setText(""); txtUnitPrice.setText("");
    }
}
