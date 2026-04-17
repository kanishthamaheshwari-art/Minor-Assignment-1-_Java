package admin;
import models.Complaint;
import models.Course;
import models.Professor;
import models.Student;
import services.AuthService;
import services.CourseService;
import utils.InputHelper;
import db.ComplaintFileDB;
import db.CourseDB;
import db.ProfessorDB;

import java.util.ArrayList;
import java.util.List;
public class AdminMenu 
{
    private AuthService authService;
    public AdminMenu(AuthService authService) 
    {
        this.authService = authService;
    }
    public void start() 
    {
        System.out.println("\nADMIN LOGIN");
        String pass = InputHelper.getString("Enter admin password: ");
        if (authService.loginAdmin(pass) == null) 
        {
            System.out.println("Wrong admin password!");
            return;
        }
        while (true) 
        {
            System.out.println("\nADMIN MODE");
            System.out.println("1. View Course Catalog");
            System.out.println("2. Add Course");
            System.out.println("3. Delete Course");
            System.out.println("4. Assign Professor to Course");
            System.out.println("5. View Students");
            System.out.println("6. Assign Grade to Student");
            System.out.println("7. View Complaints");
            System.out.println("8. Resolve Complaint");
            System.out.println("9. Logout");
            int ch = InputHelper.getInt("Enter choice: ");
            switch (ch) 
            {
                case 1 -> viewCourses();
                case 2 -> addCourse();
                case 3 -> deleteCourse();
                case 4 -> assignProfessor();
                case 5 -> viewStudents();
                case 6 -> assignGrade();
                case 7 -> viewComplaints();
                case 8 -> resolveComplaint();
                case 9 -> 
                {
                    System.out.println("Logging out...");
                    return;
                }
                default -> System.out.println("Invalid option!");
            }
        }
    }
   private void viewCourses() 
{
    ArrayList<Course> courses = CourseDB.getAllCourses();

    if(courses.isEmpty()) {
        System.out.println("No courses available!");
        return;
    }

    System.out.println("Available Courses:");
    for(Course c : courses) {
        System.out.println(c);
    }
}
   private void addCourse() {

    String code = InputHelper.getString("Enter Course Code: ");
    String title = InputHelper.getString("Enter Course Title: ");
    int credits = InputHelper.getInt("Enter Credits: ");
    int semester = InputHelper.getInt("Enter Semester: ");
    String timings = InputHelper.getString("Enter Timings: ");

    if(CourseDB.courseExists(code)) {
        System.out.println("Course already exists!");
        return;
    }

    Course c = new Course(code, title, credits, semester, timings);

    CourseDB.addCourse(c);
}
    private void deleteCourse() {

    String code = InputHelper.getString("Enter Course Code to delete: ");

    boolean deleted = CourseDB.deleteCourse(code);

    if(deleted) {
        System.out.println("Course deleted successfully!");
    } else {
        System.out.println("Course not found!");
    }
}
    private void assignProfessor() 
    {
        
    String courseCode = InputHelper.getString("Enter course code: ");
    String profEmail = InputHelper.getString("Enter professor email: ");

    Professor p = ProfessorDB.getProfessorByEmail(profEmail);

    if(p == null) {
        System.out.println("Professor not found!");
        return;
    }

    Course course = CourseDB.getCourse(courseCode);

    if(course == null) {
        System.out.println("Course not found!");
        return;
    }

    // assign professor email in course
    CourseDB.assignProfessor(courseCode, profEmail);

    System.out.println("Professor assigned successfully!");
    }
    private void viewStudents() 
    {
        System.out.println("\nStudents List");
        for (Student s : authService.getStudents().values()) 
        {
            System.out.println(s.getName() + " | " + s.getEmail() + " | Semester: " + s.getCurrentSemester());
        }
    }
    private void assignGrade() 
    {
        String studentEmail = InputHelper.getString("Student Email: ");
        Student s = authService.getStudents().get(studentEmail);
        if (s == null) 
        {
            System.out.println("Student not found!");
            return;
        }
        String courseCode = InputHelper.getString("Course Code: ");
        String grade = InputHelper.getString("Grade (A/B/C/D/F): ");
        authService.getStudentRecordService().assignGrade(s, courseCode, grade);
        System.out.println("Grade assigned!");
        if (s.getCurrentSemesterCourses().size() == s.getCompletedGrades().size()) 
        {
            s.promoteSemester();
            System.out.println("Semester completed! Student promoted to semester " + s.getCurrentSemester());
        }
    }
    private void viewComplaints() 
    {
        List<Complaint> complaints = ComplaintFileDB.getAllComplaints();
        if (complaints.isEmpty()) 
        {
            System.out.println("No complaints found.");
            return;
        }
        System.out.println("\nAll Complaints");
        for (Complaint c : complaints) 
        {
            System.out.println(c);
        }
    }
    private void resolveComplaint() 
    {
        String id = InputHelper.getString("Enter complaint ID: ").trim();
        String status = InputHelper.getString("Enter new status (PENDING/RESOLVED/REJECTED): ").trim().toUpperCase();
        boolean updated = ComplaintFileDB.updateComplaintStatus(id, status);
        if (updated) 
        {
            System.out.println("Complaint status updated successfully!");
        } 
        else 
        {
            System.out.println("Complaint ID not found!");
        }
    }
}