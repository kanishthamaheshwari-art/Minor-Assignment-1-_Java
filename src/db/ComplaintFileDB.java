package db;
import models.Complaint;
import java.io.*;
import java.util.*;
public class ComplaintFileDB 
{
    private static final String FILE_NAME = "complaints.txt";
    private static String generateComplaintId() 
    {
        return "CMP" + System.currentTimeMillis();
    }
    public static void addComplaint(String studentEmail,String description) 
    {
        String complaintId = generateComplaintId();
        String status = "PENDING";
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) 
        {
            bw.write(complaintId + "|" + studentEmail + "|"   + description + "|" + status);
            bw.newLine();
        }
        catch (IOException e) 
        {
            System.out.println("Error saving complaint: " + e.getMessage());
        }
    }
    public static List<Complaint> getComplaintsByStudent(String studentEmail) 
    {
        List<Complaint> list = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists())   
        {
            return list;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) 
        {
            String line;
            while ((line = br.readLine()) != null) 
            {
                String[] parts = line.split("\\|");
                if (parts.length == 4) 
                {
                    String storedEmail = parts[1].trim().toLowerCase();
                    String description = parts[2].trim();
                    String status = parts[3].trim();
                    if (storedEmail.equals(studentEmail.trim().toLowerCase())) 
                    {
                        list.add(new Complaint(storedEmail, description, status));
                    }
                }
            }
        }
        catch (IOException e) 
        {
            System.out.println("Error reading complaints: " + e.getMessage());
        }
        return list;
    }
    public static List<Complaint> getAllComplaints() 
    {
        List<Complaint> list = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) 
        {
            return list;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) 
        {
            String line;
            while ((line = br.readLine()) != null) 
            {
                String[] parts = line.split("\\|");
                if (parts.length == 4)
                {
                    list.add(new Complaint(parts[1].trim(), parts[2].trim(), parts[3].trim()));
                }
            }
        }
        catch (IOException e) 
        {
            System.out.println("Error reading complaints: " + e.getMessage());
        }
        return list;
    }
    public static boolean updateComplaintStatus(String complaintId, String newStatus) 
    {
        List<String> lines = new ArrayList<>();
        boolean updated = false;
        File file = new File(FILE_NAME);
        if (!file.exists()) 
        {
            return false;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) 
        {
            String line;
            while ((line = br.readLine()) != null) 
            {
                String[] parts = line.split("\\|");
                if (parts.length == 4 && parts[0].equalsIgnoreCase(complaintId)) 
                {
                    parts[3] = newStatus;
                    line = String.join("|", parts);
                    updated = true;
                }
                lines.add(line);
            }
        } 
        catch (IOException e) 
        {
            System.out.println("Error updating complaint: " + e.getMessage());
            return false;
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) 
        {
            for (String l : lines) 
            {
                bw.write(l);
                bw.newLine();
            }
        }
        catch (IOException e) 
        {
            System.out.println("Error saving updated complaint file: " + e.getMessage());
            return false;
        }
        return updated;
    }
}