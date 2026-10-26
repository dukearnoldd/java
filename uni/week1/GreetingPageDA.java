import java.util.Scanner;

public class GreetingPageDA {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Hello and welcome to the programme.");
        System.out.println("Before we start, lets collect some data about you.");

        // Names and company are text, so they are stored as Strings.
        // nextLine() is used so that multi-word answers (e.g. a company name with spaces) are read in full.
        System.out.println("What is your first name?");
        String firstName = scanner.nextLine();

        System.out.println("What is your surname?");
        String surname = scanner.nextLine();

        System.out.println("Where do you work?");
        String companyName = scanner.nextLine();

        // Years at the company is a whole number, so it is stored as an int.
        System.out.println("How many years have you worked for " + companyName + "?");
        int yearsAtCompany = scanner.nextInt();

        System.out.println("Ok, all information has been gathered.");
        System.out.println("Welcome to the programme " + firstName + " " + surname + ".");
        System.out.println("Congratulations on working for " + companyName + " for " + yearsAtCompany + " years.");
        System.out.println("Now, let's begin...");

        scanner.close();
    }
}