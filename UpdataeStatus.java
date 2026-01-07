import javax.swing.*;

class UpdateStatusGUI extends JFrame {
    public UpdateStatusGUI(ComplaintManager manager) {
        setTitle("Update Status");
        setSize(300, 200);

        JTextField idField = new JTextField();
        String[] st = {"Pending", "In Progress", "Resolved"};
        JComboBox<String> statusBox = new JComboBox<>(st);
        JButton updateBtn = new JButton("Update");

        setLayout(new java.awt.GridLayout(3, 2));
        add(new JLabel("Complaint ID:")); add(idField);
        add(new JLabel("New Status:")); add(statusBox);
        add(new JLabel()); add(updateBtn);

        updateBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                manager.updateStatus(id, (String) statusBox.getSelectedItem());
                JOptionPane.showMessageDialog(this, "Updated");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID");
            }
        });

        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
}