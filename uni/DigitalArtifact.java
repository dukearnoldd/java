
// User welcome
// Asks user how long they want to save for a car 
// Ask user how much they want to save yearly 
// Calculates total funds user can have to purchase a car
// added a switch function to select cars

import java.util.Scanner;

public class DigitalArtifact {

    public static void main(String[] args) {

        
        Scanner input = new Scanner(System.in);

        // 1. Welcome message
        System.out.println("Welcome user!");
        System.out.println();

            // 2. Ask how many years they want to save for
            System.out.print("How many years do you want to save for a car? ");
            int years = input.nextInt();

        // 3. Ask how much they want to save each year
        System.out.print("How much money do you want to save each year? (£) ");
        double savedPerYear = input.nextDouble();

            // 4. Calculate the total budget
            double totalBudget = years * savedPerYear;

        // 5. Show the result
        System.out.println();
        System.out.println("If you save £" + savedPerYear + " a year for " + years + " years,");
        System.out.println("your total budget for a car is £" + totalBudget);

        // 6. Show the car type menu
        System.out.println();
        System.out.println("What type of car would you like?");
        System.out.println("1. Family car");
        System.out.println("2. SUV");
        System.out.println("3. Sports car");
        System.out.println("4. Everyday car");

        // 7. Ask the user to choose an option (1-4)
        System.out.print("Enter your choice (1-4): ");
        int choice = input.nextInt();

        // 8. Switch menu choice
        String carType;

        switch (choice) {
            case 1: carType = "Family car";
                break;
            case 2: carType = "SUV";
                break;
            case 3: carType = "Sports car";
                break;
            case 4: carType = "Everyday car";
                break;
            default:
                // Validation
                carType = "Unknown";
                System.out.println("Invalid choice. Please enter a number from 1 to 4.");
        }

        // 9. Show the chosen car type
        System.out.println();
        System.out.println("You have chosen: " + carType);

        
        input.close();
    }
}
