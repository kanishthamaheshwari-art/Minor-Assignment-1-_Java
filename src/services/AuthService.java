package services;
import models.Admin;
import models.Professor;
import models.Student;
import java.util.HashMap;
import java.util.Map;

import db.ProfessorDB;
public class AuthService 
{
    private Map<String, Student> students;
    private Map<String, Professor> professors;
    private Admin admin;
    private CourseService courseService;
    private ComplaintService complaintService;
    private StudentRecordService studentRecordService;
    public AuthService() 
    {
        students = new HashMap<>();
        professors = new HashMap<>();
        admin = new Admin("System Admin", "admin@svnit.com", "svnit123");
        courseService = new CourseService();
        complaintService = new ComplaintService();
        studentRecordService = new StudentRecordService();
        seedData();
    }
    private void seedData() 
    {
        Student s1 = new Student("kanishtha", "kanishtha@gmail.com", "1234",1);
        Student s2 = new Student("riya", "riya@gmail.com", "riya@23",2);
        Student s3 = new Student("karan", "karan@gmail.com", "karan!56",3);
        students.put(s1.getEmail(), s1);
        students.put(s2.getEmail(), s2);
        students.put(s3.getEmail(), s3);
        Professor p1 = new Professor("praveen kumar", "praveen@uni.com", "1111");
        Professor p2 = new Professor("sandeep shah", "shah@uni.com", "2222");
        professors.put(p1.getEmail(), p1);
        professors.put(p2.getEmail(), p2);
        courseService.addCourse("FCP101", "FCP", 4, 1, "Mon 10-12");
        courseService.addCourse("MA102", "Discrete Maths", 4, 1, "Tue 11-1");
        courseService.addCourse("DS201", "Data Structures", 4, 2, "Wed 2-4");
        courseService.addCourse("OOP202", "OOP in Java", 4, 2, "Thu 10-12");
        courseService.addCourse("IVS301", "IVS", 4, 3, "Fri 1-3");
        courseService.getCourse("DS201").addPrerequisite("FCP101");
        courseService.getCourse("OOP202").addPrerequisite("FCP101");
        courseService.getCourse("IVS301").addPrerequisite("DS201");
        courseService.assignProfessorToCourse("FCP101", p1.getEmail());
        courseService.assignProfessorToCourse("DS201", p1.getEmail());
        courseService.assignProfessorToCourse("MA102", p2.getEmail());
        courseService.assignProfessorToCourse("OOP202", p2.getEmail());
        p1.assignCourse("FCP101");
        p1.assignCourse("DS201");
        p2.assignCourse("MA102");
        p2.assignCourse("OOP202");
    }
    public Student signupStudent(String name, String email, String password,int sem) 
    {
        if (students.containsKey(email)) 
        {
            return null;
        }
        Student s = new Student(name, email, password,sem);
        students.put(email, s);
        return s;
    }
    public Professor signupProfessor(String name, String email, String password) 
    {
        if (professors.containsKey(email)) 
        {
            return null;
        }
         if (ProfessorDB.emailExists(email)) 
        {
        return null;
        }

        Professor p = new Professor(name, email, password);
        professors.put(email, p);
          ProfessorDB.saveProfessor(p);
        return p;
    }
    public Student loginStudent(String email, String password) 
    {
        Student s = students.get(email);
        if (s != null && s.checkPassword(password)) 
        {
            return s;
        }
        return null;
    }
    public Professor loginProfessor(String email, String password) 
    {
        Professor p = professors.get(email);
        if (p != null && p.checkPassword(password))
        {
            return p;
        }
        p = ProfessorDB.loginProfessor(email, password);

    if (p != null) 
    {
        professors.put(email, p); // store in HashMap for future
        return p;
    }
        return null;
    }
    public Admin loginAdmin(String password) 
    {
        if (admin.checkPassword(password)) 
        {
            return admin;
        }
        return null;
    }
    public CourseService getCourseService() 
    {
        return courseService;
    }
    public ComplaintService getComplaintService() 
    {
        return complaintService;
    }
    public StudentRecordService getStudentRecordService() 
    {
        return studentRecordService;
    }
    public Map<String, Student> getStudents() 
    {
        return students;
    }
    public Map<String, Professor> getProfessors() 
    {
        return professors;
    }
}
