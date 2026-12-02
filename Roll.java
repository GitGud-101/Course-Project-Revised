import java.util.Random;
import java.util.Scanner;
import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Paths;


public class Roll {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        int playerPoints = 0;
        int computerPoints = 0;
        StringBuilder gameResults = new StringBuilder();

        while (true) {
            System.out.print("Type Roll to play, or Quit to leave: ");
            // Roll continues the game, quit leaves it.

            if (!input.hasNextLine()) {
                break;
            }

            String command = input.nextLine().trim();
            if (command.equalsIgnoreCase("Quit")) {
                break;
            }
            if (!command.equalsIgnoreCase("Roll")) {
                System.out.println("Invalid command. Please type Roll or Quit.");
                continue;
            }

            int playerRoll = random.nextInt(6) + 1;
            int computerRoll = Computer.roll();
            playerPoints += playerRoll;
            computerPoints += computerRoll;

            System.out.println("Player 1 got a " + playerRoll);
            gameResults.append("Player 1 got a ").append(playerRoll)
                    .append(System.lineSeparator());

            System.out.println("Computer got a " + computerRoll);
            gameResults.append("Computer got a ").append(computerRoll)
                    .append(System.lineSeparator());

            String score = "Total points - Player 1: " + playerPoints
                    + ", Computer: " + computerPoints;
            System.out.println(score);
            gameResults.append(score).append(System.lineSeparator());

            if (playerPoints > computerPoints) {
                System.out.println("Player 1 is ahead.");
                gameResults.append("Player 1 is ahead.").append(System.lineSeparator());
            } else if (computerPoints > playerPoints) {
                System.out.println("Computer is ahead.");
                gameResults.append("Computer is ahead.").append(System.lineSeparator());
            } else {
                System.out.println("The total points are tied.");
                gameResults.append("The total points are tied.")
                        .append(System.lineSeparator());
            }
        }

        String finalResult;
        if (playerPoints > computerPoints) {
            finalResult = "Final result: Player 1 wins with " + playerPoints
                    + " points to the Computer's " + computerPoints + ".";
        } else if (computerPoints > playerPoints) {
            finalResult = "Final result: Computer wins with " + computerPoints
                    + " points to Player 1's " + playerPoints + ".";
        } else {
            finalResult = "Final result: It's a tie at " + playerPoints + " points.";
        }
        System.out.println(finalResult);
        gameResults.append(finalResult).append(System.lineSeparator());

        try (BufferedWriter write = Files.newBufferedWriter(Paths.get("game_results.txt"))) {
            write.write(gameResults.toString());
        }
        input.close();
    }
}
