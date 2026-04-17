package professor;
import java.util.ArrayList;

import db.ProfessorDB;
import db.StudentDB;
import models.Course;
import models.Professor;
import models.Student;
import services.AuthService;
import services.CourseService;
import utils.InputHelper;
public class ProfessorMenu 
{
    private AuthService authService;
    public ProfessorMenu(AuthService authService) 
    {
        this.authService = authService;
    }
    public void start() 
    {
        System.out.println("\nPROFESSOR LOGIN/SIGNUP");
        System.out.println("1. Login");
        System.out.println("2. Signup");
        int choice = InputHelper.getInt("Enter choice: ");
        Professor professor = null;
        if (choice == 1) 
        {
            String email = InputHelper.getString("Email: ");
            String pass = InputHelper.getString("Password: ");
            professor = authService.loginProfessor(email, pass);
            if (professor == null) 
            {
                System.out.println("Invalid login!");
                return;
            }
        }
        else if(choice ==2) 
        {
            String name = InputHelper.getString("Name: ");
            String email = InputHelper.getString("Email: ");
            String pass = InputHelper.getString("Password: ");
            professor = authService.signupProfessor(name, email, pass);

            if (professor == null) 
            {
                System.out.println("Professor already exists!");
                return;
            }
        }
        else 
        {
            System.out.println("Invalid option!");
            return;
        }
        while (true) 
        {
            System.out.println("\nPROFESSOR MODE");
            System.out.println("Welcome " + professor.getName());
            System.out.println("1. View My Courses");
            System.out.println("2. Update Course Details");
            System.out.println("3. View Enrolled Students");
            System.out.println("4. Logout");
            int ch = InputHelper.getInt("Enter choice: ");
            switch (ch) 
            {
                case 1 -> viewMyCourses(professor);
                case 2 -> updateCourse(professor);
                case 3 -> viewEnrolledStudents(professor);
                case 4 -> 
                {
                    System.out.println("Logging out...");
                    return;
                }
                default -> System.out.println("Invalid option!");
            }
        }
    }
    private void viewMyCourses(Professor professor) 
    {
        CourseService cs = authService.getCourseService();
        System.out.println("\nMy Courses");
        for (String code : professor.getAssignedCourses()) 
        {
            Course c = cs.getCourse(code);
            if (c != null) 
            {
                System.out.println(c);
            }
        }
    }
    private void updateCourse(Professor professor) 
    {
        CourseService cs = authService.getCourseService();
        String code = InputHelper.getString("Enter course code to update: ");
        if (!professor.getAssignedCourses().contains(code)) 
        {
            System.out.println("You are not assigned to this course!");
            return;
        }
        Course c = cs.getCourse(code);
        if (c == null) 
        {
            System.out.println("Course not found!");
            return;
        }
        System.out.println("\n1. Update Credits");
        System.out.println("2. Update Timings");
        System.out.println("3. Update Syllabus");
        System.out.println("4. Update Enrollment Limit");
        int ch = InputHelper.getInt("Enter choice: ");
        switch (ch) 
        {
            case 1 -> 
            {
                int credits = InputHelper.getInt("Enter credits (2 or 4): ");
                c.setCredits(credits);
                System.out.println("Credits updated!");
            }
            case 2 -> 
            {
                String timing = InputHelper.getString("Enter new timing: ");
                c.setTimings(timing);
                System.out.println("Timing updated!");
            }
            case 3 -> 
            {
                String syllabus = InputHelper.getString("Enter syllabus: ");
                c.setSyllabus(syllabus);
                System.out.println("Syllabus updated!");
            }
            case 4 -> 
            {
                int limit = InputHelper.getInt("Enter new limit: ");
                c.setEnrollmentLimit(limit);
                System.out.println("Enrollment limit updated!");
            }
            default -> System.out.println("Invalid option!");
        }
    }
    private void viewEnrolledStudents(Professor professor) 
    {
        String courseCode = InputHelper.getString("Enter course code: ");

    ArrayList<String> names = StudentDB.getEnrolledStudentNames(courseCode);

    System.out.println("Enrolled Students in " + courseCode + ":");

    for(String name : names) 
    {
        Student s = StudentDB.getStudentByName(name);

        if(s != null) 
        {
            // now using name (not needed, but as per your requirement)
            Student studentByName = StudentDB.getStudentByName(s.getName());

            if(studentByName != null) 
            {
                System.out.println("Name: " + studentByName.getName() +
                                   " Email: " + studentByName.getEmail());
            }
    }
}
    }
    public AuthService getAuthService() {
        return authService;
    }
        public void setAuthService(AuthService authService) {
            this.authService = authService;
        }
    }