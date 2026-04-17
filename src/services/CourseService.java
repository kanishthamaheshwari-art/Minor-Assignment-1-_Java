package services;
import models.Course;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public class CourseService 
{
    private Map<String, Course> courseCatalog;
    public CourseService() 
    {
        courseCatalog = new HashMap<>();
    }
    public void addCourse(String code, String title, int credits, int semester, String timings) 
    {
        courseCatalog.put(code, new Course(code, title, credits, semester, timings));
    }
    public void deleteCourse(String code) 
    {
        courseCatalog.remove(code);
    }
    public Course getCourse(String code) 
    {
        return courseCatalog.get(code);
    }
    public Collection<Course> getAllCourses() 
    {
        return courseCatalog.values();
    }
    public void assignProfessorToCourse(String courseCode, String professorEmail) 
    {
        Course c = courseCatalog.get(courseCode);
        if (c != null) 
        {
            c.setProfessorEmail(professorEmail);
        }
    }
}
