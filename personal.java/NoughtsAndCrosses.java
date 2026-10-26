import java.util.Scanner;


public class NoughtsAndCrosses {

    static String[] board = new String[9];

    public static void main(String[] args) {
        for (int i = 0; i < 9; i++) {
            board[i] = String.valueOf(i + 1);
        }

        Scanner scanner = new Scanner(System.in);
        String[] players = {"X", "O"};
        int turn = 0;

        System.out.println("Welcome to Noughts and Crosses!");
        System.out.println("Enter the number shown on the grid to place your mark.");
        printBoard();

        while (true) {
            String currentPlayer = players[turn % 2];
            int index = getMove(scanner, currentPlayer);
            board[index] = currentPlayer;
            printBoard();

            String winner = checkWinner();
            if (winner != null) {
                System.out.println("Player " + winner + " wins! 🎉");
                break;
            }

            if (isFull()) {
                System.out.println("It's a draw!");
                break;
            }

            turn++;
        }

        scanner.close();
    }

    static void printBoard() {
        System.out.println();
        System.out.println(" " + board[0] + " | " + board[1] + " | " + board[2] + " ");
        System.out.println("---+---+---");
        System.out.println(" " + board[3] + " | " + board[4] + " | " + board[5] + " ");
        System.out.println("---+---+---");
        System.out.println(" " + board[6] + " | " + board[7] + " | " + board[8] + " ");
        System.out.println();
    }

    static int getMove(Scanner scanner, String player) {
        while (true) {
            System.out.print("Player " + player + ", choose a square (1-9): ");
            String choice = scanner.nextLine().trim();

            if (!choice.matches("\\d+")) {
                System.out.println("Please enter a number between 1 and 9.");
                continue;
            }

            int index = Integer.parseInt(choice) - 1;
            if (index < 0 || index > 8) {
                System.out.println("Please enter a number between 1 and 9.");
                continue;
            }

            if (board[index].equals("X") || board[index].equals("O")) {
                System.out.println("That square is already taken. Choose another.");
                continue;
            }

            return index;
        }
    }

    static String checkWinner() {
        int[][] winLines = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // rows
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // columns
            {0, 4, 8}, {2, 4, 6}             // diagonals
        };

        for (int[] line : winLines) {
            String a = board[line[0]];
            String b = board[line[1]];
            String c = board[line[2]];
            if (a.equals(b) && b.equals(c) && (a.equals("X") || a.equals("O"))) {
                return a;
            }
        }
        return null;
    }

    static boolean isFull() {
        for (String cell : board) {
            if (!cell.equals("X") && !cell.equals("O")) {
                return false;
            }
        }
        return true;
    }
}