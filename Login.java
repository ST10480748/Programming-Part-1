import java.util.regex.Pattern;

public class Login {
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String cellNumber;
    private boolean isRegistered;

    public Login(String firstName, String lastName, String username, String password, String cellNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellNumber = cellNumber;
        this.isRegistered = false;
    }

    public String registerUser() {
        StringBuilder errorMessage = new StringBuilder();
        
        // Check username requirements
        if (username.length() > 5) {
            errorMessage.append("Username must be maximum 5 characters. ");
        }
        if (!username.contains("_")) {
            errorMessage.append("Username must contain '_'. ");
        }
        
        // Check password requirements
        if (password.length() < 8) {
            errorMessage.append("Password must be at least 8 characters. ");
        }
        if (!Pattern.compile("[A-Z]").matcher(password).find()) {
            errorMessage.append("Password must contain at least one uppercase letter. ");
        }
        if (!Pattern.compile("[0-9]").matcher(password).find()) {
            errorMessage.append("Password must contain at least one number. ");
        }
        if (!Pattern.compile("[^a-zA-Z0-9]").matcher(password).find()) {
            errorMessage.append("Password must contain at least one special character. ");
        }
        
        // Check cell number requirements
        if (!cellNumber.startsWith("+27")) {
            errorMessage.append("Cell number must start with '+27'. ");
        }
        if (cellNumber.length() != 12) { // +27 plus 9 digits = 12 characters
            errorMessage.append("Cell number must have exactly 9 digits after '+27'. ");
        }
        
        // Check if cell number contains only digits after +27
        String digitsPart = cellNumber.substring(3);
        if (!digitsPart.matches("\\d{9}")) {
            errorMessage.append("Cell number must contain only digits after '+27'. ");
        }
        
        if (errorMessage.length() > 0) {
            return errorMessage.toString();
        } else {
            this.isRegistered = true;
            return "User registered successfully.";
        }
    }

    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        if (!isRegistered) {
            return "User is not registered. Please register first.";
        }
        
        if (enteredUsername.equals(username) && enteredPassword.equals(password)) {
            return "Welcome " + firstName + " " + lastName + ", it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    // Getter methods for testing purposes (optional)
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getUsername() {
        return username;
    }

    public String getCellNumber() {
        return cellNumber;
    }

    public boolean isRegistered() {
        return isRegistered;
    }
}