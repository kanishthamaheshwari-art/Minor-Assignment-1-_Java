package db;
import models.Student;
import java.io.*;
public class StudentFileDB 
{
    private static final String FILE_NAME = "students.txt";
    public static void addStudent(Student student) 
    {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) 
        {
            bw.write(student.getName() + "|" + student.getEmail().trim().toLowerCase() + "|" + student.getPassword() + "|" + student.getCurrentSemester());
            bw.newLine();
        }
        catch (IOException e) 
        {
            System.out.println("Error saving student: " + e.getMessage());
        }
    }
    public static boolean studentExists(String email) 
    {
        email = email.trim().toLowerCase();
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
                if (parts.length == 4) 
                {
                    String storedEmail = parts[1].trim().toLowerCase();
                    if (storedEmail.equals(email)) 
                    {
                        return true;
                    }
                }
            }
        }
        catch (IOException e) 
        {
            System.out.println("Error reading students file: " + e.getMessage());
        }
        return false;
    }
    public static Student loginStudent(String email, String password) 
    {
        email = email.trim().toLowerCase();
        File file = new File(FILE_NAME);
        if (!file.exists()) 
        {
            return null;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) 
        {
            String line;
            while ((line = br.readLine()) != null) 
            {
                String[] parts = line.split("\\|");
                if (parts.length == 4) 
                {
                    String name = parts[0];
                    String storedEmail = parts[1].trim().toLowerCase();
                    String storedPassword = parts[2];
                    int sem = Integer.parseInt(parts[3]);
                    if (storedEmail.equals(email) && storedPassword.equals(password)) 
                    {
                        return new Student(name, storedEmail, storedPassword,sem);
                    }
                }
            }
        }
        catch (Exception e) 
        {
            System.out.println("Error during login: " + e.getMessage());
        }
        return null;
    }
}