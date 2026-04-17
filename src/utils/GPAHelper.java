package utils;
import java.util.Map;
public class GPAHelper 
{
    public static double gradeToPoint(String grade) 
    {
        return switch (grade.toUpperCase()) 
        {
            case "A" -> 10;
            case "B" -> 8;
            case "C" -> 6;
            case "D" -> 4;
            case "F" -> 0;
            default -> 0;
        };
    }
    public static double calculateCGPA(Map<String, String> grades) 
    {
        if (grades.size() == 0) 
        {
            return 0;
        }
        double total = 0;
        for (int i=0 ; i<grades.size() ; i++) 
        {
            total += gradeToPoint(grades.values().toArray()[i].toString());
        }
        return total / grades.size();
    }
}
