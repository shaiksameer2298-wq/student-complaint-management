import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

class AdminDashboardGUI extends JFrame {
    public AdminDashboardGUI(ComplaintManager manager) {
        setTitle("Admin Dashboard");
        setSize(800, 400);

        String[] cols = {"ID", "Student", "Category", "Description", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        for (Complaint c : manager.getAllComplaints()) {
            model.addRow(new Object[]{
                c.getId(), c.getStudentName(), c.getCategory(), c.getDescription(), c.getStatus()
            });
        }

        JButton refreshBtn = new JButton("Refresh");
        JButton updateBtn = new JButton("Update Status");

        refreshBtn.addActionListener(e -> {
            model.setRowCount(0);
            for (Complaint c : manager.getAllComplaints()) {
                model.addRow(new Object[]{
                    c.getId(), c.getStudentName(), c.getCategory(), c.getDescription(), c.getStatus()
                });
            }
        });

        updateBtn.addActionListener(e -> new UpdateStatusGUI(manager));

        JPanel south = new JPanel();
        south.add(refreshBtn);
        south.add(updateBtn);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(south, BorderLayout.SOUTH);

        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
}