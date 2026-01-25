package AL_jazeerahcomGUI;

import AL_jazeerahcommodel.ProductDetails;
//import AL_jazeerah.com.DAO.PDDAO;
import AI_jazeerahcomDAO.PDDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProductDetailsFrame extends JFrame {
    private  JFrame parent;
    private JTextField txtDID, txtName, txtType, txtModel, txtBrand, txtColor, txtManufacture, txtStorage, txtRam;
    private JTable table;
    private DefaultTableModel model;
    private PDDAO dao;

    public ProductDetailsFrame(){
        dao = new PDDAO();
    }

    public ProductDetailsFrame(JFrame parent) {
        this.parent = parent;
        setTitle("Product Details");
        setSize(900, 520);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(8,8));

        JPanel form = new JPanel(new GridLayout(9,2,6,6));
        form.setBorder(BorderFactory.createTitledBorder("Details"));
        form.add(new JLabel("dID (number):"));
        txtDID = new JTextField(); form.add(txtDID);
        form.add(new JLabel("Name:")); txtName = new JTextField(); form.add(txtName);
        form.add(new JLabel("Type:")); txtType = new JTextField(); form.add(txtType);
        form.add(new JLabel("Model:")); txtModel = new JTextField(); form.add(txtModel);
        form.add(new JLabel("Brand:")); txtBrand = new JTextField(); form.add(txtBrand);
        form.add(new JLabel("Color:")); txtColor = new JTextField(); form.add(txtColor);
        form.add(new JLabel("Manufacture:")); txtManufacture = new JTextField(); form.add(txtManufacture);
        form.add(new JLabel("Storage Capacity:")); txtStorage = new JTextField(); form.add(txtStorage);
        form.add(new JLabel("RAM Capacity:")); txtRam = new JTextField(); form.add(txtRam);
        add(form, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"dID","name","type","model","brand","color","manufacture","storage","ram"},0){
            public boolean isCellEditable(int r,int c){return false;}
        };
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

        btnAdd.addActionListener(e -> addPD());
        btnView.addActionListener(e -> viewPD());
        btnUpdate.addActionListener(e -> updatePD());
        btnDelete.addActionListener(e -> deletePD());
        btnBack.addActionListener(e -> back());
    }

    private boolean required() {
        if (txtDID.getText().trim().isEmpty() || txtName.getText().trim().isEmpty() || txtType.getText().trim().isEmpty()
                || txtModel.getText().trim().isEmpty() || txtBrand.getText().trim().isEmpty() || txtColor.getText().trim().isEmpty()
                || txtManufacture.getText().trim().isEmpty() || txtStorage.getText().trim().isEmpty() || txtRam.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "You should fill all", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        try { Integer.parseInt(txtDID.getText().trim()); } catch (Exception ex) { JOptionPane.showMessageDialog(this, "dID must be a number!", "Error", JOptionPane.ERROR_MESSAGE); return false; }
        return true;
    }

    private void addPD() {
        if (!required()) return;
        ProductDetails p = new ProductDetails(
                Integer.parseInt(txtDID.getText().trim()),
                txtName.getText().trim(),
                txtType.getText().trim(),
                txtModel.getText().trim(),
                txtBrand.getText().trim(),
                txtColor.getText().trim(),
                txtManufacture.getText().trim(),
                txtStorage.getText().trim(),
                txtRam.getText().trim()
        );
        dao.addPD(p);

        JOptionPane.showMessageDialog(this, "Saved.");
        viewPD();
    }

    private void viewPD() {
        model.setRowCount(0);
        PDDAO q= new PDDAO();
        List<ProductDetails> list = q.getAllEPDs();
        for (ProductDetails p: list) {
            model.addRow(new Object[]{p.getdID(), p.getName(), p.getType(), p.getModel(), p.getBrand(), p.getColor(), p.getManufacture(), p.getStorageCapacity(), p.getRamCapacity()});
        }
    }

    private void updatePD() {
        if (!required()) return;
        ProductDetails pd = new ProductDetails(
                Integer.parseInt(txtDID.getText().trim()),
                txtName.getText().trim(),
                txtType.getText().trim(),
                txtModel.getText().trim(),
                txtBrand.getText().trim(),
                txtColor.getText().trim(),
                txtManufacture.getText().trim(),
                txtStorage.getText().trim(),
                txtRam.getText().trim()
        );
        PDDAO s=new PDDAO();
        s.updatePD(pd);
        JOptionPane.showMessageDialog(this, "Updated.");
        viewPD();
    }

    private void deletePD() {
        String s = JOptionPane.showInputDialog(this, "Enter dID to delete:");
        if (s == null) return;
        try {
            int id = Integer.parseInt(s.trim());
            PDDAO d=new PDDAO();
            d.deletePD(id);
            JOptionPane.showMessageDialog(this, "Deleted.");
            viewPD();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "dID must be a number!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void back() {
        int r = JOptionPane.showConfirmDialog(this, "Are you sure you want to back?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) dispose();
    }
}