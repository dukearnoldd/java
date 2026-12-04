package model;

// Holds the savings details and does the interest calculation

public class Saver {

    private int years;
    private double savedPerYear;
    private double interestRate;

    // Constructor: runs when you write new Saver(...)
    public Saver(int years, double savedPerYear, double interestRate) {
        this.years = years;
        this.savedPerYear = savedPerYear;
        this.interestRate = interestRate;
    }

    // Returns the balance at the end of each year (index 0 = year 1)
    public double[] getYearlyBalances() {
        double[] balances = new double[years];
        double balance = 0;

        for (int i = 0; i < years; i++) {
            balance = (balance + savedPerYear) * (1 + interestRate);
            balances[i] = balance;
        }
        return balances;
    }

        // Final balance after all the years
    public double calculateBalance() {
        // With 0 years there is no money saved, and balances[years - 1]
        // would try to read balances[-1] and crash, so return 0 instead
        if (years == 0) {
            return 0;
        }

        double[] balances = getYearlyBalances();
        return balances[years - 1];
    }

    // Total money paid in (no interest)
    public double getTotalSaved() {
        return years * savedPerYear;
    }

    // Interest earned = final balance minus what was paid in
    public double getInterestEarned() {
        return calculateBalance() - getTotalSaved();
    }
}