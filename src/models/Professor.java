package models;
import java.util.ArrayList;
import java.util.List;
public class Professor extends User 
{
    private List<String> assignedCourses;
    public Professor(String name, String email, String password) 
    {
        super(name, email, password);
        this.assignedCourses = new ArrayList<>();
    }
    public String getRole() 
    {
        return "Professor";
    }
    public List<String> getAssignedCourses() 
    {
        return assignedCourses;
    }
    public void assignCourse(String courseCode) 
    {
        if (!assignedCourses.contains(courseCode)) 
        {
            assignedCourses.add(courseCode);
        }
    }
}