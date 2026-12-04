import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import model.Car;
import model.Saver;

// Automated unit tests for the Saver and Car classes (TC-039 to TC-043 in the test plan)
public class UnitTests {

    // TC-039: 2 years at £1,000 should give £1,040 after year 1 and £2,121.60 after year 2
    @Test
    public void yearlyBalancesAreCorrect() {
        Saver saver = new Saver(2, 1000, 0.04);
        double[] balances = saver.getYearlyBalances();

        assertEquals(2, balances.length);
        assertEquals(1040.00, balances[0], 0.001);
        assertEquals(2121.60, balances[1], 0.001);
    }

    // TC-040: 5 years at £2,000 means £10,000 paid in (no interest)
    @Test
    public void totalSavedIgnoresInterest() {
        Saver saver = new Saver(5, 2000, 0.04);

        assertEquals(10000.00, saver.getTotalSaved(), 0.001);
    }

    // TC-041: interest is the final balance minus what was paid in (2121.60 - 2000)
    @Test
    public void interestEarnedIsCorrect() {
        Saver saver = new Saver(2, 1000, 0.04);

        assertEquals(121.60, saver.getInterestEarned(), 0.001);
    }

    // TC-042: 0 years should give a balance of 0 instead of crashing
    @Test
    public void zeroYearsDoesNotCrash() {
        Saver saver = new Saver(0, 1000, 0.04);

        assertEquals(0.00, saver.calculateBalance(), 0.001);
    }

    // TC-043: a Car should give back the name and price it was created with
    @Test
    public void carStoresNameAndPrice() {
        Car car = new Car("Test car", 4000);

        assertEquals("Test car", car.getName());
        assertEquals(4000.00, car.getPrice(), 0.001);
    }
}