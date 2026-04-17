package models;
public class Complaint 
{
    private static int idCounter = 1;
    private int complaintId;
    private String studentEmail;
    private String description;
    private String status;

    public Complaint(String studentEmail, String description, String status) 
    {
        this.complaintId = idCounter++;
        this.studentEmail = studentEmail;
        this.description = description;
        this.status = status;
    }
    public int getComplaintId() 
    {
        return complaintId;
    }
    public String getStudentEmail() 
    {
        return studentEmail;
    }
    public String getDescription() 
    {
        return description;
    }
    public String getStatus() 
    {
        return status;
    }

    public String toString() 
    {
        return "ComplaintID: " + complaintId + " \nStudent: " + studentEmail + 
        " \nStatus: " + status + " \nDescription: " + description;
    }
}