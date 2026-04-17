package utils;
import java.util.Scanner;
public class InputHelper 
{
    private static final Scanner sc = new Scanner(System.in);
    public static int getInt(String msg) 
    {
        System.out.print(msg);
        while (!sc.hasNextInt()) 
        {
            System.out.println("Invalid input! Enter number.");
            sc.next();
        }
        int val = sc.nextInt();
        sc.nextLine();
        return val;
    }
    public static String getString(String msg) 
    {
        System.out.print(msg);
        return sc.nextLine();
    }
}