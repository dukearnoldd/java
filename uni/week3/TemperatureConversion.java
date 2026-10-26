public class TemperatureConversion {
 
    /**
     * Converts a temperature from Fahrenheit to Centigrade.
     *
     * @param fahrenheit temperature in degrees Fahrenheit
     * @return temperature in degrees Centigrade
     */
    public static double fahrenheitToCentigrade(double fahrenheit) {
        
        return (fahrenheit - 32) * 5.0 / 9.0;
    }
 
    /**
     * Converts a temperature from Centigrade to Fahrenheit.
     *
     * @param centigrade 
     * @return 
     */
    public static double centigradeToFahrenheit(double centigrade) {
        return (centigrade * 9.0 / 5.0) + 32;
    }
 
    public static void main(String[] args) {
        // Test fahrenheitToCentigrade
            double fahrenheit1 = 32.0;
            double fahrenheit2 = 98.6;
            double fahrenheit3 = 212.0;
            System.out.println(fahrenheit1 + " F = " + fahrenheitToCentigrade(fahrenheit1) + " Centigrade");
            System.out.println(fahrenheit2 + " F = " + fahrenheitToCentigrade(fahrenheit2) + " Centigrade");
            System.out.println(fahrenheit3 + " F = " + fahrenheitToCentigrade(fahrenheit3) + " Centigrade");
 
        
            double centigrade1 = 0.0;
            double centigrade2 = 37.0;
            double centigrade3 = 100.0;
            System.out.println(centigrade1 + " Centigrade = " + centigradeToFahrenheit(centigrade1) + " Fahrenheit");
            System.out.println(centigrade2 + " Centigrade = " + centigradeToFahrenheit(centigrade2) + " Fahrenheit");
            System.out.println(centigrade3 + " Centigrade = " + centigradeToFahrenheit(centigrade3) + " Fahrenheit");
    }
}
    
//test commit 
