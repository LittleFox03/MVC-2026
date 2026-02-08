package model;

public class Complaint {
    private String id;
    private String stallId;
    private String date;
    private String type;
    private String detail;
    private String status;

    public Complaint(String id, String stallId, String date, String type, String detail, String status) {
        this.id = id;
        this.stallId = stallId;
        this.date = date;
        this.type = type;
        this.detail = detail;
        this.status = status;
    }

    // Setter
    public void setStatus(String status) {
        this.status = status;
    }

    // Getters
    public String getId() { return id; }
    public String getStallId() { return stallId; }
    public String getDate() { return date; }
    public String getType() { return type; }
    public String getDetail() { return detail; }
    public String getStatus() { return status; }

    // Helper Method
    public String toCSV() {
        return String.join(",", id, stallId, date, type, detail, status);
    }
}