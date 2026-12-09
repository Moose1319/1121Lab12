import java.util.Random;
import java.util.Scanner;
/**
 * Class description.
 *
 * @author labmate1 <labmate1@mtu.edu>
 * @author labmate2 <labmate2@mtu.edu>
 * @date 11/11/2026
 */
public class RockPaperScissors {

    /**
     * Method description.
     *
     * @return returnvalue description.
     */
    public boolean rockPaperScissors() {
        String[] choices = {"rock", "paper", "scissors"};
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        while (true) {
            System.out.print("rock, paper, or scissors: ");
            String userChoice = scanner.next().toLowerCase();

            int computerIndex = random.nextInt(3);
            String computerChoice = choices[computerIndex];
            System.out.println("Computer chose: " + computerChoice);

            if (userChoice.equals(computerChoice)) {
                System.out.println("It's a tie! Play again.");
            } 
            else if ((userChoice.equals("rock") && computerChoice.equals("scissors")) ||
                       (userChoice.equals("paper") && computerChoice.equals("rock")) ||
                       (userChoice.equals("scissors") && computerChoice.equals("paper"))) {
                return true;
            } 
            else if (userChoice.equals("rock") || userChoice.equals("paper") || userChoice.equals("scissors")) {
                return false;
            } 
            else {
                System.out.println("Invalid input. Please enter rock, paper, or scissors.");
            }
        }
    }
    
    /**
     * Method description.
     *
     * @param args parameter description.
     */
    public static void main(String[] args) {
        RockPaperScissors runner = new RockPaperScissors();
        if (runner.rockPaperScissors()) {
            System.out.println("You win!");
        }
        else {
            System.out.println("You lost.");
        }
    }
}
