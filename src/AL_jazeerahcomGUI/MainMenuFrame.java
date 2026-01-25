package AL_jazeerahcomGUI;

import javax.swing.*;
import java.awt.*;

public class MainMenuFrame extends JFrame {
    public MainMenuFrame() {
        setTitle("AljazeeraCom - Main Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 380);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 12, 12));
        ((JComponent)getContentPane()).setBorder(BorderFactory.createEmptyBorder(14,14,14,14));

        JButton btnEmployee = new JButton("Employee");
        JButton btnProduct = new JButton("Product");
        JButton btnProductDetails = new JButton("Product Details");
        JButton btnSale = new JButton("Sale");
        JButton btnPurchase = new JButton("Purchase");
        JButton btnViewProducts = new JButton("View Products");

        add(btnEmployee);
        add(btnProduct);
        add(btnProductDetails);
        add(btnSale);
        add(btnPurchase);
        add(btnViewProducts);

        btnEmployee.addActionListener(e -> new EmployeeManagementGUI(this).setVisible(true));
        btnProduct.addActionListener(e -> new ProductFrame(this).setVisible(true));
        btnProductDetails.addActionListener(e -> new ProductDetailsFrame(this).setVisible(true));
        btnSale.addActionListener(e -> new SalePurchaseFrame(this, true).setVisible(true));
        btnPurchase.addActionListener(e -> new SalePurchaseFrame(this, false).setVisible(true));
        btnViewProducts.addActionListener(e -> new ProductFrame(this).viewProducts());
    }
}
