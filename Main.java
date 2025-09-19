import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Welcome to the Registration System ===");

        // Collect user details
        System.out.print("Enter First Name: ");
        String firstName = input.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = input.nextLine();

        System.out.print("Create a Username (must contain '_' and be max 5 characters): ");
        String username = input.nextLine();

        System.out.print("Create a Password (at least 8 characters, with uppercase, number, and special char): ");
        String password = input.nextLine();

        System.out.print("Enter Cell Number (must start with +27 and have 9 more digits): ");
        String cellNumber = input.nextLine();

        // Create Login object
        Login user = new Login(firstName, lastName, username, password, cellNumber);

        // Try register
        String registerMessage = user.registerUser();
        System.out.println(registerMessage);

        // If registration successful, allow login
        if (registerMessage.equals("User registered successfully.")) {
            System.out.println("\n=== Login Now ===");

            System.out.print("Enter Username: ");
            String enteredUsername = input.nextLine();

            System.out.print("Enter Password: ");
            String enteredPassword = input.nextLine();

            String loginStatus = user.returnLoginStatus(enteredUsername, enteredPassword);
            System.out.println(loginStatus);
        }

        System.out.println("\n=== Program Ended ===");
        input.close();
    }
}
