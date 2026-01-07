import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

class ViewStudentComplaintsGUI extends JFrame {
    public ViewStudentComplaintsGUI(ComplaintManager manager) {
        setTitle("View My Complaints");
        setSize(600, 400);

        JPanel top = new JPanel(new BorderLayout());
        JTextField sidField = new JTextField();
        JButton loadBtn = new JButton("Load");
        top.add(new JLabel("Student ID:"), BorderLayout.WEST);
        top.add(sidField, BorderLayout.CENTER);
        top.add(loadBtn, BorderLayout.EAST);

        String[] cols = {"ID", "Name", "Category", "Description", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        loadBtn.addActionListener(e -> {
            model.setRowCount(0);
            List<Complaint> list = manager.getComplaintsByStudent(sidField.getText());
            for (Complaint c : list) {
                model.addRow(new Object[]{
                    c.getId(), c.getStudentName(), c.getCategory(), c.getDescription(), c.getStatus()
                });
            }
        });

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
}