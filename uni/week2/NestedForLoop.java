import java.util.Scanner;

public class NestedForLoop {
public static void main(String[] args) {

    Scanner input = new Scanner(System.in);
         System.out.print("Enter Number: "); 
        int size = input.nextInt(); 

        for (int row = 0; row < size; row++) {

            for (int star = 0; star < size - row; star++) {
                System.out.print("*");
            }

System.out.println();
        }

        input.close();
    }
}






