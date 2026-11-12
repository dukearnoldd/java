
// Enter yearly salary: the user enters their annual take-home pay (before tax). Input is validated to be a positive number.

// 2. Enter expenditures: the user adds any number of expenses, each with a name (e.g. rent, phone bill), a cost, and a frequency (weekly, monthly, or yearly). All expenses are converted to a yearly total.

// 3. Enter saving period: the user enters how many years they want to save for. Input is validated to be a whole number within a sensible range.

// 4. Calculate savings and price range: the system works out yearly savings (salary minus total expenses), multiplies by the saving period, and places the result in a price band: under £5k, £5k-£10k, £10k-£20k, £20k-£30k, or £30k+.

// 5. Select car type: the user chooses a type from a menu (e.g. sports, SUV, two-seater, everyday).

// 6.Display matching cars: the system shows cars from a pre-defined list that match both the user’s price band and chosen type. If there are no matches, a message is shown.

import java.util.Scanner;

public class DigitalArtifact {

    public static void main(String[] args) {

        
        Scanner input = new Scanner(System.in);

        // 1. Welcome message
        System.out.println("Welcome user!");
        System.out.println();

        // 2. Ask how many years they want to save for
        System.out.print("How many years do you want to save for? ");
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