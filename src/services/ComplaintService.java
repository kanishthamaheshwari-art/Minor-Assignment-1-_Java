package services;
import models.Complaint;
import java.util.ArrayList;
import java.util.List;
public class ComplaintService 
{
    private List<Complaint> complaints;
    public ComplaintService() 
    {
        complaints = new ArrayList<>();
    }
    public void addComplaint(Complaint complaint) 
    {
        complaints.add(complaint);
    }
    public List<Complaint> getAllComplaints() 
    {
        return complaints;
    }
    public List<Complaint> getComplaintsByStudent(String email) 
    {
        List<Complaint> result = new ArrayList<>();
        for (Complaint c : complaints) 
        {
            if (c.getStudentEmail().equals(email)) 
            {
                result.add(c);
            }
        }
        return result;
    }
    public Complaint getComplaintById(int id) 
    {
        for (Complaint c : complaints) 
        {
            if (c.getComplaintId() == id) 
            {
                return c;
            }
        }
        return null;
    }
}