package AL_jazeerahcomGUI;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private JTextField txtUser;
    private JPasswordField txtPass;

    public LoginFrame() {
        setTitle("AljazeeraCom System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 260);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8,8));

        JLabel title = new JLabel("AljazeeraCom System", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 18f));
        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(2,2,6,6));
        form.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        form.add(new JLabel("Username:"));
        txtUser = new JTextField();
        form.add(txtUser);
        form.add(new JLabel("Password:"));
        txtPass = new JPasswordField();
        form.add(txtPass);
        add(form, BorderLayout.CENTER);

        JPanel actions = new JPanel();
        JButton btnLogin = new JButton("Login");
        JButton btnExit = new JButton("Exit");
        actions.add(btnLogin);
        actions.add(btnExit);
        add(actions, BorderLayout.SOUTH);

        btnLogin.addActionListener(e -> doLogin());
        btnExit.addActionListener(e -> {
            int r = JOptionPane.showConfirmDialog(this, "Are you sure you want to exit?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (r == JOptionPane.YES_OPTION) System.exit(0);
        });
    }

    private void doLogin() {
        String u = txtUser.getText().trim();
        String p = new String(txtPass.getPassword()).trim();

        if (u.isEmpty() || p.isEmpty()) {
            JOptionPane.showMessageDialog(this, "You should fill all", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (u.equals("admin") && p.equals("123")) {
            new MainMenuFrame().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Wrong login", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
