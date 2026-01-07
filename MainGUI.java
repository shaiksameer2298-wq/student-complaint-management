import javax.swing.*;

class MainGUI extends JFrame {
    public MainGUI() {
        ComplaintManager manager = new ComplaintManager();

        setTitle("Complaint Management System");
        setSize(350, 300);
        setLayout(new java.awt.GridLayout(4, 1, 10, 10));

        JButton b1 = new JButton("Submit Complaint");
        JButton b2 = new JButton("View My Complaints");
        JButton b3 = new JButton("Admin Login");
        JButton b4 = new JButton("Exit");

        b1.addActionListener(e -> new SubmitComplaintGUI(manager));
        b2.addActionListener(e -> new ViewStudentComplaintsGUI(manager));
        b3.addActionListener(e -> new AdminLoginGUI(manager));
        b4.addActionListener(e -> System.exit(0));

        add(b1); add(b2); add(b3); add(b4);

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        new MainGUI();
    }
}