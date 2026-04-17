package services;
import models.Student;
public class StudentRecordService 
{
    public void assignGrade(Student student, String courseCode, String grade) 
    {
        student.addCompletedGrade(courseCode, grade);
    }
}
