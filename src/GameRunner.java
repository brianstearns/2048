import java.util.Scanner;

import util.Color;

public class GameRunner {
    public static void main(String[] args) {
        for (Color color : Color.values()) {
            System.out.println(color.getCode() + "hi" + Color.RESET.getCode());
        }
        Board board = new Board(4);

        Scanner scanner = new Scanner(System.in);

        boolean playing = true;

        while (playing) {
            board.randomTwo();
            // clearConsole();
            System.out.println(board);

            boolean validMove = false;
            do {
                System.out.print("Enter your move: ");

                String move = scanner.nextLine().trim().toLowerCase();
                if (move.equals("up") || move.equals("u") 
                        || move.equals("down") || move.equals("d")
                        || move.equals("left") || move.equals("l")
                        || move.equals("right") || move.equals("r")) {
                    validMove = true;
                    board.move(move);
                } else {
                    System.out.println(
                            "Invalid input. Please enter either up, down, left, or right.\nU, D, L, R, are also acceptable.");
                    System.out.print("Enter your move: ");
                }
            } while (!validMove);

            if (board.hasLost()) {
                System.out.println("Sorry you lost!");
                System.out.println("Final score: " + board.calculateFinalScore());
                System.out.print("Play Again?: ");
                String userInput = scanner.nextLine().trim().toLowerCase();
                if (!userInput.equals("yes") && !userInput.equals("y")) {
                    System.out.println("Goodbye!");
                    playing = false;
                } else {
                    board = new Board(4);
                }
            }
        }
        scanner.close();
    }

    /**
     * Command to clear console based on OS.
     * If the os is windows, use a series of commands to clear.
     * If the os is linux, use the base clear command.
     */
    @SuppressWarnings("deprecation")
    public static void clearConsole() {
        try {
            final String os = System.getProperty("os.name");

            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                Runtime.getRuntime().exec("clear");
            }
        } catch (final Exception e) {
            System.out.println(e);
        }

    }

}