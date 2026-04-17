package models;
import java.util.ArrayList;
import java.util.List;
public class Course 
{
    private String courseCode;
    private String title;
    private int credits;
    private String timings;
    private String syllabus;
    private String professorEmail;
    private int semester;
    private int enrollmentLimit;
    private List<String> prerequisites;
    private List<String> enrolledStudents;
    public Course(String courseCode, String title, int credits, int semester, String timings) 
    {
        this.courseCode = courseCode;
        this.title = title;
        this.credits = credits;
        this.semester = semester;
        this.timings = timings;
        this.syllabus = "Not Updated";
        this.professorEmail = "Not Assigned";
        this.enrollmentLimit = 50;
        this.prerequisites = new ArrayList<>();
        this.enrolledStudents = new ArrayList<>();
    }
    public String getCourseCode() 
    {
        return courseCode;
    }
    public String getTitle() 
    {
        return title;
    }
    public int getCredits() 
    {
        return credits;
    }
    public String getTimings() 
    {
        return timings;
    }
    public String getProfessorEmail() 
    {
        return professorEmail;
    }
    public int getSemester() 
    {
        return semester;
    }
    public List<String> getPrerequisites() 
    {
        return prerequisites;
    }
    public void addPrerequisite(String code) 
    {
        prerequisites.add(code);
    }
    public void setProfessorEmail(String professorEmail) 
    {
        this.professorEmail = professorEmail;
    }
    public void setCredits(int credits) 
    {
        this.credits = credits;
    }
    public void setTimings(String timings) 
    {
        this.timings = timings;
    }
    public void setSyllabus(String syllabus) 
    {
        this.syllabus = syllabus;
    }
    public String getSyllabus() 
    {
        return syllabus;
    }
    public void setEnrollmentLimit(int enrollmentLimit) 
    {
        this.enrollmentLimit = enrollmentLimit;
    }
    public int getEnrollmentLimit() 
    {
        return enrollmentLimit;
    }
    public List<String> getEnrolledStudents() 
    {
        return enrolledStudents;
    }
    public boolean enrollStudent(String studentEmail) 
    {
        if (enrolledStudents.size() < enrollmentLimit && ! enrolledStudents.contains(studentEmail) ) 
        {
            enrolledStudents.add(studentEmail);
            return true;
        }
        return false;
    }
    public void dropStudent(String studentEmail) 
    {
        enrolledStudents.remove(studentEmail);
    }
    public String toString() 
    {
        return courseCode + " Title: " + title + "  Credits: " + credits +
                "  Semester: " + semester +
                "  Professor: " + professorEmail +
                "  Timing: " + timings +
                "  Prerequisites: " + prerequisites;
    }
}
