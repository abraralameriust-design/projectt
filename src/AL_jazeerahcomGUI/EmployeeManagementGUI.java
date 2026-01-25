package AL_jazeerahcomGUI;
import AI_jazeerahcomDAO.EmployeeDAO;
import AL_jazeerahcommodel.Employee;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EmployeeManagementGUI extends JFrame {

    private JTextField txtName, txtPhone, txtEmail, txtJobTitle, txtNationalId, txtSalary;
    private JTable table;
    private DefaultTableModel tableModel;
    private EmployeeDAO employeeDAO;

    public EmployeeManagementGUI() {
        employeeDAO = new EmployeeDAO();
        initComponents();
    }

    EmployeeManagementGUI(MainMenuFrame aThis) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void initComponents() {
        setTitle("Employee Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLayout(new BorderLayout(8, 8));
        setLocationRelativeTo(null); // Center window

        // Input Panel (top)
        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));

        inputPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        inputPanel.add(txtName);

        inputPanel.add(new JLabel("Phone:"));
        txtPhone = new JTextField();
        inputPanel.add(txtPhone);

        inputPanel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        inputPanel.add(txtEmail);

        inputPanel.add(new JLabel("Job Title:"));
        txtJobTitle = new JTextField();
        inputPanel.add(txtJobTitle);

        inputPanel.add(new JLabel("National ID:"));
        txtNationalId = new JTextField();
        inputPanel.add(txtNationalId);

        inputPanel.add(new JLabel("Salary:"));
        txtSalary = new JTextField();
        inputPanel.add(txtSalary);

        add(inputPanel, BorderLayout.NORTH);

        // Table (center)
        tableModel = new DefaultTableModel(
                new String[]{"ID", "Name", "Phone", "Email", "Job Title", "National ID", "Salary"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Buttons Panel (bottom)
        JPanel buttonPanel = new JPanel();
        JButton btnAdd = new JButton("Add Employee");
        JButton btnView = new JButton("View Employees");
        JButton btnUpdate = new JButton("Update Employee");
        JButton btnDelete = new JButton("Delete Employee");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnView);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        add(buttonPanel, BorderLayout.SOUTH);

        // Actions
        btnAdd.addActionListener(e -> addEmployee());
        btnView.addActionListener(e -> viewEmployees());
        btnUpdate.addActionListener(e -> updateEmployee());
        btnDelete.addActionListener(e -> deleteEmployee());
    }

    private void addEmployee() {
        try {
            String name = txtName.getText().trim();
            String phone = txtPhone.getText().trim();
            String email = txtEmail.getText().trim();
            String jobTitle = txtJobTitle.getText().trim();
            String nationalId = txtNationalId.getText().trim();
            String salarytxt = txtSalary.getText().trim();

            if (name.isEmpty() || phone.isEmpty() || email.isEmpty() ||
                    jobTitle.isEmpty() || nationalId.isEmpty()||salarytxt.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            double salary = Double.parseDouble(txtSalary.getText().trim());
            Employee emp = new Employee(name, phone, email, jobTitle, nationalId, salary);
            employeeDAO.addemployee(emp);

            JOptionPane.showMessageDialog(this, "Employee added successfully!");
            clearFields();
            viewEmployees();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Salary must be a valid number!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void viewEmployees() {
        List<Employee> employees = employeeDAO.getAllEmployees();
        tableModel.setRowCount(0);

        for (Employee emp : employees) {
            tableModel.addRow(new Object[]{
                    emp.getEmployeeId(),
                    emp.getName(),
                    emp.getPhone(),
                    emp.getemail(),
                    emp.getjobTitle(),
                    emp.getnationalId(),
                    emp.getSalary()
            });
        }
    }

    private void deleteEmployee() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an employee to delete.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int id = (int) tableModel.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete employee ID " + id + "?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            employeeDAO.deleteEmployee(id);
            JOptionPane.showMessageDialog(this, "Employee deleted successfully!");
            viewEmployees();
        }
    }

    private void updateEmployee() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an employee to update.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        try {
            int id = (int) tableModel.getValueAt(selectedRow, 0);

            String currentName = tableModel.getValueAt(selectedRow, 1).toString();
            String currentPhone = tableModel.getValueAt(selectedRow, 2).toString();
            String currentEmail = tableModel.getValueAt(selectedRow, 3).toString();
            String currentJobTitle = tableModel.getValueAt(selectedRow, 4).toString();
            String currentNationalId = tableModel.getValueAt(selectedRow, 5).toString();
            String currentSalary = tableModel.getValueAt(selectedRow, 6).toString();

            String name = JOptionPane.showInputDialog(this, "Enter new name:", currentName);
            if (name == null) return;
            String phone = JOptionPane.showInputDialog(this, "Enter new phone:", currentPhone);
            if (phone == null) return;
            String email = JOptionPane.showInputDialog(this, "Enter new email:", currentEmail);
            if (email == null) return;
            String jobTitle = JOptionPane.showInputDialog(this, "Enter new job title:", currentJobTitle);
            if (jobTitle == null) return;
            String nationalId = JOptionPane.showInputDialog(this, "Enter new national ID:", currentNationalId);
            if (nationalId == null) return;
            String salaryStr = JOptionPane.showInputDialog(this, "Enter new salary:", currentSalary);
            if (salaryStr == null) return;

            double salary = Double.parseDouble(salaryStr.trim());

            Employee emp = new Employee(name.trim(), phone.trim(), email.trim(), jobTitle.trim(), nationalId.trim(), salary);
            emp.setEmployeeId(id);

            employeeDAO.updateEmployee( id ,emp);
            JOptionPane.showMessageDialog(this, "Employee updated successfully!");
            viewEmployees();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Salary must be a number!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        txtName.setText("");
        txtPhone.setText("");
        txtEmail.setText("");
        txtJobTitle.setText("");
        txtNationalId.setText("");
        txtSalary.setText("");
    }


}
