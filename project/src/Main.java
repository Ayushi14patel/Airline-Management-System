import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("+-----------------------------------------------------+");
        System.out.println("|      Welcome to the Airline Management System       |");
        while (true) {
            System.out.println("+----------------------------------------------------+");
            System.out.println("| Option |             Action                        |");
            System.out.println("+----------------------------------------------------+");
            System.out.println("|   1    |           Admin Login                     |");
            System.out.println("|   2    |           Create Account (User)           |");
            System.out.println("|   3    |           User Login                      |");
            System.out.println("|   4    |           Exit                            |");
            System.out.println("+----------------------------------------------------+");
            
            int choice = scanner.nextInt();
            User user = new User();
            switch (choice) {
                case 1:
                    Admin admin = new Admin();
                    admin.login();
                    break;
                case 2:
                   
                 user.createAccount(); // Call the createAccount method
                 break;

                case 3:
                    
                    user.login();
                    break;
                case 4:
                    System.out.println("Exiting the system.");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}

