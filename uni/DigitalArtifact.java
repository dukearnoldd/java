
// User welcome
// Asks user how long they want to save for a car 
// Ask user how much they want to save yearly 
// Calculates total funds user can have to purchase a car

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

        
        input.close();
    }
}