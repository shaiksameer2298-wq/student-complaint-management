import javax.swing.*;
class AdminLoginGUI extends JFrame {
    public AdminLoginGUI(ComplaintManager manager) {
        setTitle("Admin Login");
        setSize(300, 200);

        JTextField user = new JTextField();
        JPasswordField pass = new JPasswordField();
        JButton login = new JButton("Login");

        setLayout(new java.awt.GridLayout(3, 2));
        add(new JLabel("Username:")); add(user);
        add(new JLabel("Password:")); add(pass);
        add(new JLabel()); add(login);

        login.addActionListener(e -> {
            if (user.getText().equals("admin") && new String(pass.getPassword()).equals("1234")) {
                new AdminDashboardGUI(manager);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Login");
            }
        });

        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
}