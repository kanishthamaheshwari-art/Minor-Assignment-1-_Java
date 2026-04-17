package db;
import java.io.*;
import java.util.*;

import models.Student;
public class RegistrationFileDB {
    private static final String FILE_NAME = "registrations.txt";
    public static void registerCourse(String email, String courseCode) 
    {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) 
        {
            fw.write(email + "," + courseCode + "\n");
        }
         catch (IOException e) 
        {
            System.out.println("Error saving registration: " + e.getMessage());
        }
    }
    public static void dropCourse(String email, String courseCode) 
    {
        try 
        {
            File file = new File(FILE_NAME);
            List<String> lines = new ArrayList<>();
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) 
            {
                if (!line.equals(email + "," + courseCode)) 
                {
                    lines.add(line);
                }
            }
            br.close();
            FileWriter fw = new FileWriter(file, false);
            for (String l : lines) 
            {
                fw.write(l + "\n");
            }
            fw.close();
        }
        catch (IOException e) 
        {
            System.out.println("Error dropping course: " + e.getMessage());
        }
    }
    public static List<String> getRegisteredCourses(String email) 
    {
        List<String> courses = new ArrayList<>();
        try 
        {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;
            while ((line = br.readLine()) != null) 
            {
                String[] parts = line.split(",");
                String course = parts[1];
                if (parts[0].equals(email)) 
                {
                    courses.add(course);
                }
            }
            br.close();
        } 
        catch (IOException e) 
        {
            System.out.println("Error reading registrations: " + e.getMessage());
        }
        return courses;
    }
}
