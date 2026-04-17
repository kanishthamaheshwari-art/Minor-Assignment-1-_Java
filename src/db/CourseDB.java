package db;

import models.Course;
import java.io.*;
import java.util.*;

public class CourseDB {

    private static final String FILE_NAME = "courses.txt";

    // Save new course
    public static void addCourse(Course c) {
        try {
            FileWriter fw = new FileWriter(FILE_NAME, true);

            fw.write(c.getCourseCode() + "," +
                     c.getTitle() + "," +
                     c.getCredits() + "," +
                     c.getSemester() + "," +
                     c.getTimings() + "," + c.getProfessorEmail() + "\n");

            fw.close();
            System.out.println("Course Added Successfully!");
        }
        catch(Exception e) {
            System.out.println("Error saving course: " + e.getMessage());
        }
    }

    // Check if course already exists
    public static boolean courseExists(String code) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            while((line = br.readLine()) != null) {
                String parts[] = line.split(",");

                if(parts[0].equalsIgnoreCase(code)) {
                    br.close();
                    return true;
                }
            }
            br.close();
        }
        catch(Exception e) {
            System.out.println("Error checking course: " + e.getMessage());
        }

        return false;
    }

    // Get all courses
    public static ArrayList<Course> getAllCourses() {

    ArrayList<Course> list = new ArrayList<>();

    try {
        BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
        String line;

        while((line = br.readLine()) != null) {

            String parts[] = line.split(",");

            if(parts.length < 5) continue;

            String code = parts[0];
            String title = parts[1];
            int credits = Integer.parseInt(parts[2]);
            int semester = Integer.parseInt(parts[3]);
            String timings = parts[4];

            Course c = new Course(code, title, credits, semester, timings);

            // professor email (if exists)
            if(parts.length >= 6) {
                c.setProfessorEmail(parts[5]);
            }

            list.add(c);
        }

        br.close();
    }
    catch(Exception e) {
        System.out.println("Error reading courses: " + e.getMessage());
    }

    return list;
}
    public static boolean deleteCourse(String courseCode) {

    ArrayList<String> updatedLines = new ArrayList<>();
    boolean found = false;

    try {
        BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
        String line;

        while ((line = br.readLine()) != null) {

            String parts[] = line.split(",");

            if (parts.length < 1) continue;

            String code = parts[0];

            if (code.equalsIgnoreCase(courseCode)) {
                found = true; // course found, do not add it
                continue;
            }

            updatedLines.add(line);
        }
        br.close();

        // rewrite file without deleted course
        FileWriter fw = new FileWriter(FILE_NAME, false);

        for (String l : updatedLines) {
            fw.write(l + "\n");
        }

        fw.close();
    }
    catch (Exception e) {
        System.out.println("Error deleting course: " + e.getMessage());
    }

    return found;
}
public static Course getCourse(String courseCode) {

    try {
        BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
        String line;

        while((line = br.readLine()) != null) {

            String parts[] = line.split(",");

            if(parts.length < 5) continue;

            String code = parts[0];

            if(code.equalsIgnoreCase(courseCode)) {

                String title = parts[1];
                int credits = Integer.parseInt(parts[2]);
                int semester = Integer.parseInt(parts[3]);
                String timings = parts[4];

                br.close();
                return new Course(code, title, credits, semester, timings);
            }
        }

        br.close();
    }
    catch(Exception e) {
        System.out.println("Error reading course: " + e.getMessage());
    }

    return null;
}
public static boolean assignProfessor(String courseCode, String professorEmail) {

    ArrayList<String> updatedLines = new ArrayList<>();
    boolean found = false;

    try {
        BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
        String line;

        while ((line = br.readLine()) != null) {

            String parts[] = line.split(",");

            if (parts.length < 5) continue;

            String code = parts[0];

            if (code.equalsIgnoreCase(courseCode)) {
                found = true;

                // if old file has only 5 values
                String title = parts[1];
                String credits = parts[2];
                String semester = parts[3];
                String timings = parts[4];

                String newLine = code + "," + title + "," + credits + "," +
                                 semester + "," + timings + "," + professorEmail;

                updatedLines.add(newLine);
            }
            else {
                // if old line has only 5 fields, keep it but add Not Assigned
                if (parts.length == 5) {
                    updatedLines.add(line + ",Not Assigned");
                } else {
                    updatedLines.add(line);
                }
            }
        }

        br.close();

        FileWriter fw = new FileWriter(FILE_NAME, false);

        for (String l : updatedLines) {
            fw.write(l + "\n");
        }

        fw.close();

    } catch (Exception e) {
        System.out.println("Error assigning professor: " + e.getMessage());
    }

    return found;
}
}