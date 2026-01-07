import javax.swing.*;
import java.awt.*;

 class SubmitComplaintGUI extends JFrame {
    public SubmitComplaintGUI(ComplaintManager manager) {
        setTitle("Submit Complaint");
        setSize(400, 400);
        setLayout(new GridLayout(6, 2));

        JLabel sidLabel = new JLabel("Student ID:");
        JTextField sidField = new JTextField();

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();

        JLabel catLabel = new JLabel("Category:");
        String[] categories = {"Hostel", "Academics", "Transport", "Other"};
        JComboBox<String> catBox = new JComboBox<>(categories);

        JLabel descLabel = new JLabel("Description:");
        JTextArea descArea = new JTextArea();

        JButton submitBtn = new JButton("Submit");

        submitBtn.addActionListener(e -> {
            String sid = sidField.getText();
            String name = nameField.getText();
            String cat = (String) catBox.getSelectedItem();
            String desc = descArea.getText();
            Student s = new Student(sid, name);
            manager.submitComplaint(s, cat, desc);
            JOptionPane.showMessageDialog(this, "Complaint Submitted");
        });

        add(sidLabel); add(sidField);
        add(nameLabel); add(nameField);
        add(catLabel); add(catBox);
        add(descLabel); add(descArea);
        add(new JLabel());
        add(submitBtn);

        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
}