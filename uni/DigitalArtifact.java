
// User welcome
// Asks user how long they want to save for a car 
// Ask user how much they want to save yearly 
// Calculates total funds user can have to purchase a car
// added a switch function to select cars
// added user input validation (years 1-60, savings £5-£10,000, menu choice 1-4)

import java.util.Scanner;

public class DigitalArtifact {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // 1. Welcome message
        System.out.println("Welcome user!");
        System.out.println();

        // 2. Ask how many years they want to save for (must be 1-60)
        int years = 0;
        boolean validYears = false;

        while (!validYears) {
            System.out.print("How many years do you want to save for a car? (1-60) ");

            if (input.hasNextInt()) {
                years = input.nextInt();

                if (years >= 1 && years <= 60) {
                    validYears = true;
                } else {
                    System.out.println("Invalid input. Years must be between 1 and 60.");
                }
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                input.next(); // discard the bad input
            }
        }

        // 3. Ask how much they want to save each year (must be £5-£10,000)
        double savedPerYear = 0;
        boolean validSavings = false;

        while (!validSavings) {
            System.out.print("How much money do you want to save each year? (£5-£10,000) £");

            if (input.hasNextDouble()) {
                savedPerYear = input.nextDouble();

                if (savedPerYear >= 5 && savedPerYear <= 10000) {
                    validSavings = true;
                } else {
                    System.out.println("Invalid input. Yearly savings must be between £5 and £10,000.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                input.next(); // discard the bad input
            }
        }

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

        // 7 & 8. Ask for a choice (1-4) and repeat until it is valid
        String carType = "";
        boolean validChoice = false;

        while (!validChoice) {
            System.out.print("Enter your choice (1-4): ");

            if (input.hasNextInt()) {
                int choice = input.nextInt();

                switch (choice) {
                    case 1:
                        carType = "Family car";
                        validChoice = true;
                        break;
                    case 2:
                        carType = "SUV";
                        validChoice = true;
                        break;
                    case 3:
                        carType = "Sports car";
                        validChoice = true;
                        break;
                    case 4:
                        carType = "Everyday car";
                        validChoice = true;
                        break;
                    default:
                        // Validation
                        System.out.println("Invalid choice. Please enter a number from 1 to 4.");
                }
            } else {
                System.out.println("Invalid choice. Please enter a number from 1 to 4.");
                input.next(); // discard the bad input
            }
        }

        // 9. Show the chosen car type
        System.out.println();
        System.out.println("You have chosen: " + carType);

        input.close();
    }
}