import java.util.Scanner; 

public class Story{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter a first name for the main male character:"); 
        String maleFirstName = scanner.nextLine(); 
        
        System.out.println("Please enter a first name for the main female character:"); 
        String femaleFirstName = scanner.nextLine(); 

        System.out.println("Please enter a second name for the main male character:"); 
        String maleSecondName = scanner.nextLine(); 

        System.out.println("Please enter a second name for the female character:"); 
        String femaleSecondName = scanner.nextLine(); 

        System.out.println("Please enter a city name where the story takes place:");
        String cityName = scanner.nextLine();

        System.out.println("Please enter the name of a season"); 
        String seasonName = scanner.nextLine(); 
        
        System.out.println("Please enter a murder weapon:"); 
        String murderWeapon = scanner.nextLine(); 

        System.out.println("Please enter another murder weapon:"); 
        String murderWeaponTwo = scanner.nextLine(); 

    

        System.out.println( );
    }

}