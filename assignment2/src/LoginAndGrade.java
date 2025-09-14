import java.util.Scanner;
public class LoginAndGrade {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String Email = "mohamed@intrast.com";
        String password = "mohamed123";
        boolean loggedIn = false;
// --- Login Process ---
        for (int i=0; i < 3; i++) {
            System.out.print("Enter your email: ");
            String userEmail = input.nextLine();
            System.out.print("Enter your password: ");
            String userPassword = input.nextLine();

            if (userEmail.equals(Email) && userPassword.equals(password)) {
                loggedIn = true;
                break;
            } else {
                System.out.println("Invalid email or password. Please try again.");
            }
        }
        if (!loggedIn) {
            System.out.println("You have exceeded the maximum number of login attempts.");
            return;
        }
        System.out.println("Login successful!");

        final String code;
        System.out.print("Enter the constant code : ");
        code = input.nextLine();

        System.out.print("Enter your full name: ");
        String fullName = input.nextLine();

        System.out.print("Enter your age: ");
        int age = input.nextInt();

        int grade;
        do {
            System.out.print("Enter your grade (0-100): ");
            grade = input.nextInt();
            if (grade < 0 || grade > 100) {
                System.out.println("Invalid grade. Please enter a grade between 0 and 100.");
            }
        } while (grade < 0 || grade > 100);
// --- Determine letter grade ---
    char letterGrade;

    if (grade >= 90) {
        letterGrade = 'A';
    } else if (grade >= 80) {
        letterGrade = 'B';
    } else if (grade >= 70) {
        letterGrade = 'C';
    } else if (grade >= 60) {
        letterGrade = 'D';
    } else {
        letterGrade = 'F';
    }

    // --- Display results ---
        System.out.println("\n--- Student Info ---");
        System.out.println("Code: " + code);
        System.out.println("Full Name: " + fullName);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
        System.out.println("Letter Grade: " + letterGrade);

        input.close();
}
}