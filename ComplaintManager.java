import java.util.*;
class ComplaintManager {
    private List<Complaint> complaints = new ArrayList<>();

    public void submitComplaint(Student s, String category, String description) {
        int id = IdGenerator.generateId();
        complaints.add(new Complaint(id, s.getId(), s.getName(), category, description));
    }

    public List<Complaint> getComplaintsByStudent(String sid) {
        List<Complaint> list = new ArrayList<>();
        for (Complaint c : complaints) {
            if (c.getStudentId().equals(sid)) list.add(c);
        }
        return list;
    }

    public List<Complaint> getAllComplaints() {
        return complaints;
    }

    public void updateStatus(int id, String status) {
        for (Complaint c : complaints) {
            if (c.getId() == id) c.setStatus(status);
        }
    }
}