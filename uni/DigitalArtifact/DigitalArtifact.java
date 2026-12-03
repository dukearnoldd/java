// User welcome
// Asks user how long they want to save for a car
// Ask user how much they want to save yearly
// Calculates total funds user can have to purchase a car (with compound interest)
// added a switch function to select cars
// added user input validation (years 1-10, savings £5-£10,000, menu choice 1-4)
// added 4% yearly interest on savings with a year-by-year breakdown
// added a note telling the user the interest rate is approximate
// added a finance bracket based on the user's estimated total budget
// added arrays of cars (3 per type) and show the ones within budget
// added a run again loop (y/n)

import java.util.Scanner;

public class DigitalArtifact {

    public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

     // Assumed yearly savings interest rate (4%)
     final double INTEREST_RATE = 0.04;

     // Car names and approximate prices, one pair of arrays per car type
    // (the name at position 0 matches the price at position 0, and so on)
    String[] familyNames = {"Used Ford Focus", "Skoda Octavia", "Volvo V90"};
    double[] familyPrices = {4000, 22000, 50000};

    String[] suvNames = {"Used Nissan Qashqai", "Kia Sportage", "Range Rover Sport"};
    double[] suvPrices = {5000, 30000, 85000};

    String[] sportsNames = {"Used Mazda MX-5", "Toyota GR Yaris", "Porsche 911"};
    double[] sportsPrices = {7000, 36000, 110000};

    String[] everydayNames = {"Used Vauxhall Corsa", "Toyota Yaris", "Tesla Model 3"};
    double[] everydayPrices = {3000, 20000, 40000};

    // Controls the run again loop
    boolean runAgain = true;

    while (runAgain) {

    // 1. Welcome message
    System.out.println("Welcome user!");
    System.out.println();

    // 2. Ask how many years they want to save for (must be 1-10)
     int years = 0;
    boolean validYears = false;

    while (!validYears) {
    System.out.print("How many years do you want to save for a car? (1-10) ");

    if (input.hasNextInt()) {
     years = input.nextInt();

    if (years >= 1 && years <= 10) {
    validYears = true;
    } else {
    System.out.println("Invalid input. Years must be between 1 and 10.");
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

    // 4. Calculate the total budget with interest, year by year
    // Deposit is added at the start of each year, then interest is applied
    double balance = 0;

    System.out.println();
    System.out.printf("Note: this calculation uses an approximate savings interest rate of %.0f%% per year.%n", INTEREST_RATE * 100);
    System.out.println("Real rates vary between accounts and can change over time, so treat these figures as an estimate.");
    System.out.println();
    System.out.println("Year-by-year balance:");

    for (int year = 1; year <= years; year++) {
    balance = (balance + savedPerYear) * (1 + INTEREST_RATE);
    System.out.printf("Year %d: £%.2f%n", year, balance);
    }

    double totalSaved = years * savedPerYear;
    double interestEarned = balance - totalSaved;

    // 5. Show the result
    System.out.println();
    System.out.printf("If you save £%.2f a year for %d years,%n", savedPerYear, years);
    System.out.printf("you will have paid in £%.2f and earned an estimated £%.2f in interest.%n", totalSaved, interestEarned);
    System.out.printf("Your estimated total budget for a car is £%.2f%n", balance);

    // 6. Work out and show the finance bracket
    // Brackets: 0-5k, 5-10k, then steps of 10k (10-20k, 20-30k ... up to 150k)
    System.out.println();

    if (balance < 5000) {
    System.out.println("Your finance bracket is: £0 - £5,000");
    } else if (balance < 10000) {
    System.out.println("Your finance bracket is: £5,000 - £10,000");
    } else {
    int lowerBound = (int) (balance / 10000) * 10000;
    int upperBound = lowerBound + 10000;
    System.out.printf("Your finance bracket is: £%,d - £%,d%n", lowerBound, upperBound);
    }

    // 7. Show the car type menu
    System.out.println();
    System.out.println("What type of car would you like?");
    System.out.println("1. Family car");
    System.out.println("2. SUV");
    System.out.println("3. Sports car");
    System.out.println("4. Everyday car");

    // 8 & 9. Ask for a choice (1-4) and repeat until it is valid
    // carNames and carPrices will point at the arrays for the chosen type
    String carType = "";
    String[] carNames = new String[0];
    double[] carPrices = new double[0];
    boolean validChoice = false;

    while (!validChoice) {
    System.out.print("Enter your choice (1-4): ");

    if (input.hasNextInt()) {
    int choice = input.nextInt();

    switch (choice) {
     case 1:
    carType = "Family car";
    carNames = familyNames;
    carPrices = familyPrices;
    validChoice = true;
    break;
    case 2:
    carType = "SUV";
    carNames = suvNames;
    carPrices = suvPrices;
    validChoice = true;
    break;
    case 3:
    carType = "Sports car";
    carNames = sportsNames;
    carPrices = sportsPrices;
    validChoice = true;
    break;
    case 4:
    carType = "Everyday car";
    carNames = everydayNames;
    carPrices = everydayPrices;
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

    // 10. Show the chosen car type
    System.out.println();
    System.out.println("You have chosen: " + carType);

    // 11. Show the cars of this type that are within budget
    System.out.println();
    System.out.println("Cars you could afford (approximate prices):");

    int carsFound = 0;

    for (int i = 0; i < carNames.length; i++) {
    if (carPrices[i] <= balance) {
    System.out.printf("- %s: £%,.0f%n", carNames[i], carPrices[i]);
    carsFound++;
    }
    }

    if (carsFound == 0) {
    System.out.println("No " + carType + " options are within your budget yet.");
    System.out.println("Try saving for longer or saving more each year.");
     }

    // 12. Ask if the user wants to run the program again (y/n)
    boolean validAnswer = false;

    while (!validAnswer) {
    System.out.println();
    System.out.print("Would you like to run again? (y/n) ");
    String answer = input.next().toLowerCase();

    if (answer.equals("y")) {
    validAnswer = true;
    System.out.println();
    } else if (answer.equals("n")) {
    validAnswer = true;
    runAgain = false;
    } else {
    System.out.println("Invalid input. Please enter y or n.");
    }
    }
    }

    System.out.println();
    System.out.println("Thanks for using the car savings planner. Goodbye!");

    input.close();
    }
}