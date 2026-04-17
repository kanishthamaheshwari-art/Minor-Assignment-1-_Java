package student;
import models.Complaint;
import models.Course;
import models.Student;
import services.AuthService;
import services.CourseService;
import utils.GPAHelper;
import utils.InputHelper;
import java.util.List;

import db.ComplaintFileDB;
import db.RegistrationFileDB;
import db.StudentFileDB;
public class StudentMenu 
{
    private AuthService authService;
    public StudentMenu(AuthService authService) 
    {
        this.authService = authService;
    }
    public void start() 
    {
        System.out.println("\n STUDENT LOGIN/SIGNUP");
        System.out.println("1. Login");
        System.out.println("2. Signup");
        int choice = InputHelper.getInt("Enter choice: ");
        Student student = null;
        if (choice == 1) 
        {
            String email = InputHelper.getString("Email: ").trim().toLowerCase();
            String pass = InputHelper.getString("Password: ").trim();
            student = StudentFileDB.loginStudent(email, pass);
            if (student == null) 
            {
                System.out.println("Invalid login!");
                return;
            }
        } 
        else if (choice == 2)
        {
            String name = InputHelper.getString("Name: ").trim();
            String email = InputHelper.getString("Email: ").trim().toLowerCase();
            String pass = InputHelper.getString("Password: ").trim();
            int sem= InputHelper.getInt("Current Semester: ");
            if (StudentFileDB.studentExists(email)) 
            {
                System.out.println("Student already exists with this email!");
                return;
            }
            student = new Student(name, email, pass, sem);
            StudentFileDB.addStudent(student);
            System.out.println("Signup successful!");
        }
        else
        {
            System.out.println("Invalid option!");
            return;
        }
        while (true) 
        {
            System.out.println("\nSTUDENT MODE");
            System.out.println("Welcome " + student.getName());
            System.out.println("Current Semester: " + student.getCurrentSemester());
            System.out.println("1. View Available Courses");
            System.out.println("2. Register for Course");
            System.out.println("3. View Schedule");
            System.out.println("4. Track Academic Progress (CGPA)");
            System.out.println("5. Drop Course");
            System.out.println("6. Submit Complaint");
            System.out.println("7. View Complaint Status");
            System.out.println("8. Logout");
            int ch = InputHelper.getInt("Enter choice: ");
            switch (ch) 
            {
                case 1 -> viewCourses(student);
                case 2 -> registerCourse(student);
                case 3 -> viewSchedule(student);
                case 4 -> trackProgress(student);
                case 5 -> dropCourse(student);
                case 6 -> submitComplaint(student);
                case 7 -> viewComplaints(student);
                case 8 -> 
                {
                    System.out.println("Logging out...");
                    return;
                }
                default -> System.out.println("Invalid option!");
            }
        }
    }
    private void viewCourses(Student student) 
    {
        System.out.println("Your Registered Courses:");
        for (String course : RegistrationFileDB.getRegisteredCourses(student.getEmail())) 
        {
            System.out.println(course);
        }
        CourseService cs = authService.getCourseService();
        System.out.println("\nAvailable Courses");
        for (Course c : cs.getAllCourses()) 
        {
            if (c.getSemester() == student.getCurrentSemester()) 
            {
                System.out.println(c);
            }
        }
    }
    private void registerCourse(Student student) 
    {
        CourseService cs = authService.getCourseService();
        String coursecode = InputHelper.getString("Enter course code to register: ").trim().toUpperCase();
        Course c = cs.getCourse(coursecode);
        if (c == null) 
        {
            System.out.println("Course not found!");
            return;
        }
        if (c.getSemester() != student.getCurrentSemester()) 
        {
            System.out.println("You can only register courses for your current semester!");
            return;
        }
        for (String prereq : c.getPrerequisites()) 
        {
            if (!student.hasCompletedCourse(prereq)) 
            {
                System.out.println("Prerequisite not completed: " + prereq);
                return;
            }
        }
        int totalCredits = 0;
        for (String courseCode : student.getCurrentSemesterCourses()) 
        {
            totalCredits += cs.getCourse(courseCode).getCredits();
        }
        if (totalCredits + c.getCredits() > 20) 
        {
            System.out.println("Credit limit exceeded! Max is 20.");
            return;
        }
        boolean enrolled = c.enrollStudent(student.getEmail());
        if (!enrolled) 
        {
            System.out.println("Course full or already enrolled!");
            return;
        }
        student.addCourse(coursecode);
         RegistrationFileDB.registerCourse(student.getEmail(), coursecode);
        System.out.println("Course registered successfully!");
    }
    private void viewSchedule(Student student) 
    {
        CourseService cs = authService.getCourseService();
        System.out.println("\nWeekly Schedule");
        for (String code : student.getCurrentSemesterCourses()) 
        {
            Course c = cs.getCourse(code);
            System.out.println(c.getCourseCode() + " | " + c.getTitle() + " | " + c.getTimings() + " | Prof: " + c.getProfessorEmail());
        }
    }
    private void trackProgress(Student student) 
    {
        System.out.println("\nCompleted Grades");
        if (student.getCompletedGrades().isEmpty()) 
        {
            System.out.println("No grades assigned yet.");
            return;
        }
        for (var entry : student.getCompletedGrades().entrySet()) 
        {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        double cgpa = GPAHelper.calculateCGPA(student.getCompletedGrades());
        System.out.println("CGPA: " + cgpa);
    }
    private void dropCourse(Student student) 
    {
        CourseService cs = authService.getCourseService();
        String courseCode = InputHelper.getString("Enter course code to drop: ").trim().toUpperCase();
        List<String> registered = RegistrationFileDB.getRegisteredCourses(student.getEmail());
        if (!registered.contains(courseCode)) 
        {
            System.out.println("You are not enrolled in this course.");
            System.out.println("registered courses : " + registered);
            return;
        }
        Course c = cs.getCourse(courseCode);
        if (c == null)
        {
            System.out.println("Course not found!");
            RegistrationFileDB.dropCourse(student.getEmail(), courseCode);
            student.dropCourse(courseCode);
            System.out.println("Course dropped successfully!");
            return;
        }
        c.dropStudent(student.getEmail());
        RegistrationFileDB.dropCourse(student.getEmail(), courseCode);
        student.dropCourse(courseCode);
        System.out.println("Course dropped successfully!");
    }
    private void submitComplaint(Student student) 
    {
        String description = InputHelper.getString("Enter complaint description: ").trim();
        ComplaintFileDB.addComplaint(student.getEmail(), description);
        /*Complaint complaint = new Complaint(student.getEmail(), description);
        authService.getComplaintService().addComplaint(complaint);*/
        System.out.println("Complaint submitted successfully!");
    }
    private void viewComplaints(Student student) 
    {
        List<Complaint> complaints = ComplaintFileDB.getComplaintsByStudent(student.getEmail());
        if (complaints.isEmpty()) 
        {
            System.out.println("No complaints found.");
            return;
        }
        System.out.println("\nYour Complaints");
        for (Complaint c : complaints) 
        {
            System.out.println(c);
        }
    }
}