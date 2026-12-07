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
// moved the repeated input checks into reusable methods (readInt, readDouble)
// replaced the name and price arrays with arrays of Car objects
// moved Saver and Car into a model package
// moved the finance bracket and affordable cars list into their own methods

import java.util.Scanner;
import model.Car;
import model.Saver;

public class DigitalArtifact {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Assumed yearly savings interest rate (4%)
        final double INTEREST_RATE = 0.04;

        // One array of Car objects per car type
        // (each Car keeps its own name and price together)
        Car[] familyCars = {
                new Car("Used Ford Focus", 4000),
                new Car("Skoda Octavia", 22000),
                new Car("Volvo V90", 50000)
        };

        Car[] suvCars = {
                new Car("Used Nissan Qashqai", 5000),
                new Car("Kia Sportage", 30000),
                new Car("Range Rover Sport", 85000)
        };

        Car[] sportsCars = {
                new Car("Used Mazda MX-5", 7000),
                new Car("Toyota GR Yaris", 36000),
                new Car("Porsche 911", 110000)
        };

        Car[] everydayCars = {
                new Car("Used Vauxhall Corsa", 3000),
                new Car("Toyota Yaris", 20000),
                new Car("Tesla Model 3", 40000)
        };

        // Controls the run again loop
        boolean runAgain = true;

        while (runAgain) {

            // 1. Welcome message
            System.out.println("Welcome user!");
            System.out.println();

            // 2. Ask how many years they want to save for (must be 1-10)
            int years = readInt(input, "How many years do you want to save for a car? (1-10) ", 1, 10);

            // 3. Ask how much they want to save each year (must be £5-£10,000)
            double savedPerYear = readDouble(input, "How much money do you want to save each year? (£5-£10,000) £", 5, 10000);

            // 4. Create a Saver object and ask it to do the interest calculation
            // Deposit is added at the start of each year, then interest is applied
            Saver saver = new Saver(years, savedPerYear, INTEREST_RATE);
            double[] yearlyBalances = saver.getYearlyBalances();

            System.out.println();
            System.out.printf("Note: this calculation uses an approximate savings interest rate of %.0f%% per year.%n", INTEREST_RATE * 100);
            System.out.println("Real rates vary between accounts and can change over time, so treat these figures as an estimate.");
            System.out.println();
            System.out.println("Year-by-year balance:");

            for (int i = 0; i < yearlyBalances.length; i++) {
                System.out.printf("Year %d: £%.2f%n", i + 1, yearlyBalances[i]);
            }

            double balance = saver.calculateBalance();
            double totalSaved = saver.getTotalSaved();
            double interestEarned = saver.getInterestEarned();

            // 5. Show the result
            System.out.println();
            System.out.printf("If you save £%.2f a year for %d years,%n", savedPerYear, years);
            System.out.printf("you will have paid in £%.2f and earned an estimated £%.2f in interest.%n", totalSaved, interestEarned);
            System.out.printf("Your estimated total budget for a car is £%.2f%n", balance);

            // 6. Show the finance bracket
            printFinanceBracket(balance);

            // 7. Show the car type menu
            System.out.println();
            System.out.println("What type of car would you like?");
            System.out.println("1. Family car");
            System.out.println("2. SUV");
            System.out.println("3. Sports car");
            System.out.println("4. Everyday car");

            // 8 & 9. Ask for a choice (readInt keeps asking until it is 1-4)
            int choice = readInt(input, "Enter your choice (1-4): ", 1, 4);

            // cars will point at the array for the chosen type
            String carType = "";
            Car[] cars = new Car[0];

            switch (choice) {
                case 1:
                    carType = "Family car";
                    cars = familyCars;
                    break;
                case 2:
                    carType = "SUV";
                    cars = suvCars;
                    break;
                case 3:
                    carType = "Sports car";
                    cars = sportsCars;
                    break;
                case 4:
                    carType = "Everyday car";
                    cars = everydayCars;
                    break;
            }

            // 10 & 11. Show the chosen car type and the cars within budget
            printAffordableCars(carType, cars, balance);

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

    // Asks a question and keeps asking until the user types a whole number between min and max.
    // Used for the years question and the car menu, so the checking code is only written once.
       public static int readInt(Scanner input, String question, int min, int max) {
        while (true) {
            System.out.print(question);

            if (input.hasNextInt()) {
                int number = input.nextInt();

                if (number >= min && number <= max) {
                    input.nextLine(); // clear anything else typed on the same line
                    return number;
                } else {
                    System.out.println("Invalid input. Please enter a number from " + min + " to " + max + ".");
                }
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                input.next(); // discard the bad input
            }
        }
    }

    // Same as readInt, but allows decimal numbers (used for money)
    public static double readDouble(Scanner input, String question, double min, double max) {
        while (true) {
            System.out.print(question);

            if (input.hasNextDouble()) {
                double number = input.nextDouble();

                if (number >= min && number <= max) {
                    input.nextLine(); 
                    return number;
                } else {
                    System.out.printf("Invalid input. Please enter a number from %.0f to %.0f.%n", min, max);
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                input.next(); // discard the bad input
            }
        }
    }

    // Works out which finance bracket the budget falls into and prints it.
    // Brackets: 0-5k, 5-10k, then steps of 10k (10-20k, 20-30k ... up to about 125k)
    public static void printFinanceBracket(double balance) {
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
    }

    // Prints the chosen car type, then every car in the array that costs no more than the budget.
    // If none are affordable, it tells the user how they could get there.
    public static void printAffordableCars(String carType, Car[] cars, double balance) {
        System.out.println();
        System.out.println("You have chosen: " + carType);

        System.out.println();
        System.out.println("Cars you could afford (approximate prices):");

        int carsFound = 0;

        for (int i = 0; i < cars.length; i++) {
            if (cars[i].getPrice() <= balance) {
                System.out.printf("- %s: £%,.0f%n", cars[i].getName(), cars[i].getPrice());
                carsFound++;
            }
        }

        if (carsFound == 0) {
            System.out.println("No " + carType + " options are within your budget yet.");
            System.out.println("Try saving for longer or saving more each year.");
        }
    }
}