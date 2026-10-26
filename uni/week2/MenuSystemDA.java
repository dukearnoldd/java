import java.util.Scanner;
public class MenuSystemDA {
    

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.println("Hello and welcome to the programme.");
        System.out.println("Before we start, lets collect some data about you.");

        System.out.println("What is your first name?");
        String firstName = scanner.nextLine();

        System.out.println("What is your surname?");
        String surname = scanner.nextLine();

        System.out.println("Where do you work?");
        String companyName = scanner.nextLine();

        System.out.println("How many years have you worked for " + companyName + "?");
        int yearsAtCompany = scanner.nextInt();

        System.out.println("Ok, all information has been gathered.");
        System.out.println("Welcome to the programme " + firstName + " " + surname + ".");
        System.out.println("Congratulations on working for " + companyName + " for " + yearsAtCompany + " years.");
        System.out.println("Now, let's begin...");

        
        System.out.println("In this programme you have 4 choices:");
        System.out.println("Option 1: See your full name");
        System.out.println("Option 2: Remember where you work");
        System.out.println("Option 3: See how many years you have left until retirement");
        System.out.println("Option 4: Hear some personalised words of encouragement");
        System.out.println("Please select (1-4)");
        int choice = scanner.nextInt();

        
        switch (choice) {
            case 1:
                option1(firstName, surname);
                break;
            case 2:
                option2(firstName, companyName);
                break;
            case 3:
                option3(firstName, yearsAtCompany);
                break;
            case 4:
                option4(firstName, companyName, yearsAtCompany);
                break;
            default:
                System.out.println("Sorry " + firstName + ", that is not one of the options.");
        }

        System.out.println("The programme will exit now. Goodbye!");

        scanner.close();
    }

    
    private static void option1(String firstName, String surname) {
        System.out.println("Great job " + firstName + ", you have selected the first option.");
        System.out.println("Your full name is " + firstName + " " + surname + ".");
    }

    
    private static void option2(String firstName, String companyName) {
        System.out.println("Great job " + firstName + ", you have selected the second option.");
        System.out.println("You work at " + companyName + ".");
    }

    
    private static void option3(String firstName, int yearsAtCompany) {
        int yearsToGo = 35 - yearsAtCompany;
        System.out.println("Great job " + firstName + ", you have selected the third option.");
        System.out.println("Most people work for 35 years, so you have " + yearsToGo + " to go.");
    }

    
    private static void option4(String firstName, String companyName, int yearsAtCompany) {
        System.out.println("Great job " + firstName + ", you have selected the fourth option.");
        System.out.println("After " + yearsAtCompany + " years at " + companyName
                + ", you should be proud of everything you have achieved. Keep going!");
    }
}
    

