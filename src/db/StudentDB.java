package db;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

import models.Student;

public class StudentDB {
     private static final String FILE_NAME = "data.txt";
       public static ArrayList<String> getEnrolledStudentNames(String courseCode) {

        ArrayList<String> names = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            while ((line = br.readLine()) != null) {
                String parts[] = line.split(",");

                String name = parts[0];
                String code = parts[1];

                if (code.equalsIgnoreCase(courseCode)) {
                    names.add(name);
                }
            }

            br.close();
        } catch (Exception e) {
            System.out.println("Error reading registrations: " + e.getMessage());
        }

        return names;
    }
    public static Student getStudentByName(String name) {

        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            while ((line = br.readLine()) != null) {

                String parts[] = line.split(",");

                // format assumed: id,name,email,password,semester
                int id = Integer.parseInt(parts[0]);
                String studentName = parts[1];
                String email = parts[2];
                String password = parts[3];
                int semester = Integer.parseInt(parts[4]);

                if (studentName.equalsIgnoreCase(name)) {
                    br.close();
                    return new Student( studentName, email, password, semester);
                }
            }

            br.close();
        } catch (Exception e) {
            System.out.println("Error reading students file: " + e.getMessage());
        }

        return null;
    }
}
