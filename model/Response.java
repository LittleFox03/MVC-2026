package model;

public class Response {
    private String complaintId;
    private String date;
    private String message;

    public Response(String complaintId, String date, String message) {
        this.complaintId = complaintId;
        this.date = date;
        this.message = message;
    }

    // Getters
    public String getComplaintId() { return complaintId; }
    public String getDate() { return date; }
    public String getMessage() { return message; }

    // Helper Method
    public String toCSV() {
        return String.join(",", complaintId, date, message);
    }
}
