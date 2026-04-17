package models;
import java.util.*;
public class Student extends User 
{
    private int currentSemester;
    private Map<Integer, List<String>> semesterCourses; 
    private Map<String, String> completedGrades;        
    public Student(String name, String email, String password,int sem) 
    {
        super(name, email, password);
        this.currentSemester = sem;
        this.semesterCourses = new HashMap<>();
        this.completedGrades = new HashMap<>();
        semesterCourses.put(sem, new ArrayList<>());
    }
    public String getRole() 
    {
        return "Student";
    }
    public int getCurrentSemester() 
    {
        return currentSemester;
    }
    public void promoteSemester() 
    {
        currentSemester++;
        semesterCourses.put(currentSemester, new ArrayList<>());
    }
    public List<String> getCurrentSemesterCourses() 
    {
        return semesterCourses.getOrDefault(currentSemester, new ArrayList<>());
    }
    public void addCourse(String courseCode) 
    {
        semesterCourses.get(currentSemester).add(courseCode);
    }
    public void dropCourse(String courseCode) 
    {
        semesterCourses.get(currentSemester).remove(courseCode);
    }
    public Map<String, String> getCompletedGrades() 
    {
        return completedGrades;
    }
    public void addCompletedGrade(String courseCode, String grade) 
    {
        completedGrades.put(courseCode, grade);
    }
    public boolean hasCompletedCourse(String courseCode) 
    {
        return completedGrades.containsKey(courseCode);
    }
    public Map<Integer, List<String>> getSemesterCourses() 
    {
        return semesterCourses;
    }
    public String getPassword() 
    {
        return super.getPassword();
    }
}