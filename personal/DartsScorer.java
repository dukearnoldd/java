import java.util.Scanner;

public class DartsScorer
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        final int STARTING_SCORE = 501;

        printHeader();

        // get player names
        System.out.print("Enter name for Player 1: ");
        String p1 = scanner.nextLine();
        System.out.print("Enter name for Player 2: ");
        String p2 = scanner.nextLine();

        String[] names = { p1, p2 };
        int[] scores = { STARTING_SCORE, STARTING_SCORE };

        System.out.println("\n" + names[0] + " and " + names[1] + " are both starting on " + STARTING_SCORE + ".");
        System.out.println("Enter your turn score as the total of your 3 darts (0-180).\n");

        int currentPlayer = 0;
        boolean gameOver = false;

        while (!gameOver)
        {
            printScoreboard(names, scores);

            System.out.println("\n>>> " + names[currentPlayer] + "'s turn (score needed: " + scores[currentPlayer] + ")");
            int turnScore = getTurnScore(scanner);

            int remaining = scores[currentPlayer] - turnScore;

            // bust: below zero, or leaves exactly 1 (can never finish on 1)
            if (remaining < 0 || remaining == 1)
            {
                System.out.println("*** BUST! *** " + names[currentPlayer] + " stays on " + scores[currentPlayer]);
            }
            else
            {
                scores[currentPlayer] = remaining;
                System.out.println(names[currentPlayer] + " scores " + turnScore + ". Now on " + remaining + ".");

                if (remaining == 0)
                {
                    printScoreboard(names, scores);
                    System.out.println("\n*****************************************");
                    System.out.println("  " + names[currentPlayer] + " wins the game! GAME SHOT!");
                    System.out.println("*****************************************");
                    gameOver = true;
                }
            }

            if (!gameOver)
            {
                currentPlayer = 1 - currentPlayer;
            }
        }

        scanner.close();
    }

    // prints a title banner for the game
    public static void printHeader()
    {
        System.out.println("=========================================");
        System.out.println("           501 DARTS SCORER");
        System.out.println("=========================================");
    }

    // prints both players' current scores in a simple table
    public static void printScoreboard(String[] names, int[] scores)
    {
        System.out.println("-----------------------------------------");
        System.out.printf("%-20s %10s%n", names[0], scores[0]);
        System.out.printf("%-20s %10s%n", names[1], scores[1]);
        System.out.println("-----------------------------------------");
    }

    // asks for a turn's total score (sum of 3 darts) and validates it
    public static int getTurnScore(Scanner scanner)
    {
        int score = -1;
        boolean validInput = false;

        while (!validInput)
        {
            System.out.print("Enter total score for this turn (0-180): ");
            String input = scanner.nextLine();

            try
            {
                score = Integer.parseInt(input);

                if (score >= 0 && score <= 180)
                {
                    validInput = true;
                }
                else
                {
                    System.out.println("Invalid score. A turn must be between 0 and 180.");
                }
            }
            catch (NumberFormatException e)
            {
                System.out.println("That's not a valid number. Please try again.");
            }
        }

        return score;
    }
}