class Complaint {
    private int id;
    private String studentId;
    private String studentName;
    private String category;
    private String description;
    private String status;

    public Complaint(int id, String studentId, String studentName, String category, String description) {
        this.id = id;
        this.studentId = studentId;
        this.studentName = studentName;
        this.category = category;
        this.description = description;
        this.status = "Pending";
    }

    public int getId() { return id; }
    public String getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}