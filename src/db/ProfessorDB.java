package db;

import models.Professor;
import java.io.*;

public class ProfessorDB {

    private static final String FILE_NAME = "professors.txt";

    // Save professor signup
    public static void saveProfessor(Professor professor) {
        try {
            FileWriter fw = new FileWriter(FILE_NAME, true);

            fw.write(professor.getName() + "," +
                     professor.getEmail() + "," +
                     professor.getPassword() + "\n");

            fw.close();
            System.out.println("Professor Registered Successfully!");
        }
        catch (Exception e) {
            System.out.println("Error saving professor: " + e.getMessage());
        }
    }

    // Check if professor email already exists
    public static boolean emailExists(String email) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            while((line = br.readLine()) != null) {
                String parts[] = line.split(",");

                if(parts[1].equalsIgnoreCase(email)) {
                    br.close();
                    return true;
                }
            }

            br.close();
        }
        catch(Exception e) {
            System.out.println("Error checking professor email: " + e.getMessage());
        }

        return false;
    }

    // Login professor
    public static Professor loginProfessor(String email, String password) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            while((line = br.readLine()) != null) {
                String parts[] = line.split(",");

                String name = parts[0];
                String profEmail = parts[1];
                String profPass = parts[2];

                if(profEmail.equalsIgnoreCase(email) && profPass.equals(password)) {
                    br.close();
                    return new Professor(name, profEmail, profPass);
                }
            }

            br.close();
        }
        catch(Exception e) {
            System.out.println("Error logging in professor: " + e.getMessage());
        }

        return null;
    }
    public static Professor getProfessorByEmail(String email) {

    try {
        BufferedReader br = new BufferedReader(new FileReader("professors.txt"));
        String line;

        while((line = br.readLine()) != null) {
            String parts[] = line.split(",");

            String name = parts[0];
            String profEmail = parts[1];
            String password = parts[2];

            if(profEmail.equalsIgnoreCase(email)) {
                br.close();
                return new Professor(name, profEmail, password);
            }
        }

        br.close();
    }
    catch(Exception e) {
        System.out.println("Error reading professors: " + e.getMessage());
    }

    return null;
}
}
