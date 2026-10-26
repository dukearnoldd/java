
    import java.util.Scanner;

public class PasswordChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        String password = "meme67";

        System.out.print("Enter your password: ");
        String attempt = input.nextLine();

        
        while (!attempt.equals(password)) {
            System.out.println("Incorrect password. Try again.");
            System.out.print("Enter your password: ");
            attempt = input.nextLine();
        }

        System.out.println("Password correct. Access granted!");
        input.close();
    }
}
    

