import java.util.Scanner;

public class ManualTester {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== Manual Testing Scenarios ===");
        System.out.println("Choose a test scenario:");
        System.out.println("1. Perfect registration and login");
        System.out.println("2. Username errors (too long, no underscore)");
        System.out.println("3. Password errors (various combinations)");
        System.out.println("4. Cell number errors");
        System.out.println("5. Multiple errors at once");
        System.out.print("Enter choice (1-5): ");
        
        int choice = input.nextInt();
        input.nextLine(); // Consume newline
        
        switch (choice) {
            case 1:
                testPerfectScenario();
                break;
            case 2:
                testUsernameErrors();
                break;
            case 3:
                testPasswordErrors();
                break;
            case 4:
                testCellNumberErrors();
                break;
            case 5:
                testMultipleErrors();
                break;
            default:
                System.out.println("Invalid choice");
        }
        
        input.close();
    }
    
    private static void testPerfectScenario() {
        System.out.println("\n=== Perfect Scenario ===");
        Login user = new Login("Hitekani", "Lambane", "Hi_te", "Lamban@2", "+27834680846");
        System.out.println("Registration: " + user.registerUser());
        System.out.println("Login: " + user.returnLoginStatus("Hi_te", "Lamban@2"));
    }
    
    private static void testUsernameErrors() {
        System.out.println("\n=== Username Errors ===");
        
        // Too long
        Login user1 = new Login("Hitekani", "Lambane", "Hi_te", "Lamban@23", "+27834680846");
        System.out.println("Too long: " + user1.registerUser());
        
        // No underscore
        Login user2 = new Login("Hitekani", "Lambane", "hite3", "Lamban@2", "+27834680846");
        System.out.println("No underscore: " + user2.registerUser());
    }
    
    private static void testPasswordErrors() {
        System.out.println("\n=== Password Errors ===");
        
        // Too short
        Login user1 = new Login("Hitekani", "Lambane", "hi_te", "LAmb@2", "+27834680846");
        System.out.println("Too short: " + user1.registerUser());
        
        // No uppercase
        Login user2 = new Login("Hitekani", "Lambane", "hit_e", "lamban@2", "+27834680846");
        System.out.println("No uppercase: " + user2.registerUser());
        
        // No number
        Login user3 = new Login("Hitekani", "Lambane", "hi_te", "Lambane!", "+27834680846");
        System.out.println("No number: " + user3.registerUser());
        
        // No special char
        Login user4 = new Login("Hitekani", "Lambane", "hi_te", "Lambane200", "+27834680846");
        System.out.println("No special char: " + user4.registerUser());
    }
    
    private static void testCellNumberErrors() {
        System.out.println("\n=== Cell Number Errors ===");
        
        // Wrong prefix
        Login user1 = new Login("Hitekani", "Lambane", "hi_te", "Lamban@2", "+239457869");
        System.out.println("Wrong prefix: " + user1.registerUser());
        
        // Wrong length
        Login user2 = new Login("Hitekani", "Lambane", "hi_te", "Lamban@2", "+27846890856");
        System.out.println("Wrong length: " + user2.registerUser());
        
        // Non-digits
        Login user3 = new Login("Hitekani", "Lambane", "hi_te", "Lamban@2", "+27723456789");
        System.out.println("Non-digits: " + user3.registerUser());
    }
    
    private static void testMultipleErrors() {
        System.out.println("\n=== Multiple Errors ===");
        Login user = new Login("Hitekani", "Lambane", "hi_te", "Lamban@2", "+27834680846");
        System.out.println("Multiple errors: " + user.registerUser());
    }
}