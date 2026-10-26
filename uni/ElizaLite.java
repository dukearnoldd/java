
import java.util.*;
public class ElizaLite
{
    public static void main(String[] args)
    {
        System.out.println("Hello, how can I help you today?");

        // set up a scanner to take input from keyboard
        Scanner scanner = new Scanner(System.in);

        Random rand = new Random();
        boolean finish = false;
        while (finish == false)
        {
            String response = scanner.nextLine();

            
            

            if (response.contains("I am"))
            {
                response = response.replace("my", "your");

                // calculate the character index to start the response string
                int index = response.indexOf("I am");
                String context = response.substring(index + 4);

                // respond using the replacement string
                System.out.println("How long have you been" + context);

                // generate a random number between 1 and 10 for the follow-up
                int followUp = rand.nextInt(10) + 1;

                if (followUp >= 1 && followUp <= 4)
                {
                    System.out.println("That sounds like it's been difficult for you.");
                }
                else // followUp is 5-10
                {
                    System.out.println("What do you think caused that?");
                }
            }
            else if (response.contains("Goodbye"))
            {
                System.out.println("Goodbye Duke");
                finish = true;
            }
            else
            {
                // generate a random number between 1 and 10
                int num = rand.nextInt(10) + 1;

                if (num > 5)
                {
                    System.out.println("Tell me more about that");
                }
                else
                {
                    System.out.println("How does that make you feel?");
                }
            } // else
            
        } // while

        scanner.close();
    }// main
}