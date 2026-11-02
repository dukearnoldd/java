package week5;

public class HelloPlanets {
    
    public static void main(String[] args) {
        String[] planets = {
            "Mercury", "Venus", "Earth", "Mars",
            "Jupiter", "Saturn", "Uranus", "Neptune"
        };

        for (String planet : planets) {
            System.out.println("Hello " + planet);
        }
    }
}
