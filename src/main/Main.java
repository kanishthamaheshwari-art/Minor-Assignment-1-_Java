package main;
import admin.AdminMenu;
import professor.ProfessorMenu;
import services.AuthService;
import student.StudentMenu;
import utils.InputHelper;
public class Main 
{
    public static void main(String[] args) 
    {
        AuthService authService = new AuthService();
        while (true) 
        {
            System.out.println("\nUNIVERSITY COURSE REGISTRATION SYSTEM");
            System.out.println("1. Enter Application");
            System.out.println("2. Exit");
            int choice = InputHelper.getInt("Enter choice: ");
            if (choice == 2) 
            {
                System.out.println("Exiting safely... Goodbye!");
                break;
            }
            System.out.println("\nLogin as:");
            System.out.println("1. Student");
            System.out.println("2. Professor");
            System.out.println("3. Administrator");
            int role = InputHelper.getInt("Enter role choice: ");
            switch (role) 
            {
                case 1 -> 
                {
                    StudentMenu studentMenu = new StudentMenu(authService);
                    studentMenu.start();
                }
                case 2 -> 
                {
                    ProfessorMenu professorMenu = new ProfessorMenu(authService);
                    professorMenu.start();
                }
                case 3 -> 
                {
                    AdminMenu adminMenu = new AdminMenu(authService);
                    adminMenu.start();
                }
                default -> System.out.println("Invalid role choice!");
            }
        }
    }
}