
import java.util.Random;
import java.util.Scanner;

public class GodzillaVsKingKong {

    

    private static final int STARTING_BALANCE = 100;

    private static int balance = STARTING_BALANCE;
    private static int wins = 0;
    private static int losses = 0;
    private static int streak = 0;
    private static int bestStreak = 0;

    private static final Scanner scanner = new Scanner(System.in);
    private static final Random random = new Random();


    

    public static void main(String[] args) {

        displayIntroduction();

        boolean playing = true;

        while (playing && balance > 0) {

            displayStatistics();

            // MONSTER SELECTION
            int choice = selectMonster();

            // QUIT GAME
            if (choice == 3) {
                playing = false;
                break;
            }

            // INVALID SELECTION
            if (choice == -1) {
                System.out.println("\nInvalid selection! Try again.");
                continue;
            }

            // BETTING SYSTEM
            int bet = placeBet();

            // INVALID BET
            if (bet == -1) {
                System.out.println("\nInvalid bet! Returning to selection.");
                continue;
            }

            // DEDUCT BET ONLY AFTER VALIDATION
            balance -= bet;

            // BATTLE ANIMATION
            displayBattle();

            // GENERATE WINNER
            String winner = generateWinner();

            System.out.println("\nThe winner is...");
            pause(1000);

            System.out.println("\n>>> " + winner + " <<<");

            // DETERMINE WIN OR LOSS
            determineResult(choice, bet, winner);

            // DISPLAY RESULTS
            displayRoundResults();

            // CHECK BALANCE
            if (balance <= 0) {
                System.out.println("\nYou have run out of coins!");
                break;
            }

            // PLAY AGAIN
            playing = playAgain();
        }

        displayFinalResults();

        scanner.close();
    }


    

    private static void displayIntroduction() {

        System.out.println("==========================================");
        System.out.println("         GODZILLA VS KING KONG");
        System.out.println("==========================================");
        System.out.println("          THE ULTIMATE BATTLE");
        System.out.println("==========================================");

        System.out.println("\nWelcome to the Monster Battle Game!");
        System.out.println("Predict which monster will win.");
        System.out.println("Each monster has a 50% chance of winning.");

        System.out.println("\nStarting Balance: " + balance + " coins");
    }


    

    private static void displayStatistics() {

        System.out.println("\n========== PLAYER STATISTICS ==========");

        System.out.println("Balance: " + balance + " coins");
        System.out.println("Wins: " + wins);
        System.out.println("Losses: " + losses);
        System.out.println("Current Streak: " + streak);
        System.out.println("Best Streak: " + bestStreak);

        int totalGames = wins + losses;

        if (totalGames > 0) {

            double winRate = (double) wins / totalGames * 100;

            System.out.printf("Win Rate: %.2f%%%n", winRate);

        } else {

            System.out.println("Win Rate: 0.00%");
        }

        System.out.println("=======================================");
    }


    

    private static int selectMonster() {

        System.out.println("\n========== MONSTER SELECTION ==========");
        System.out.println("[1] GODZILLA");
        System.out.println("[2] KING KONG");
        System.out.println("[3] QUIT");

        System.out.print("\nChoose your monster: ");

        // CHECK IF INPUT IS A NUMBER
        if (!scanner.hasNextInt()) {

            scanner.next();

            System.out.println("Invalid input! Please enter a number.");

            return -1;
        }

        int choice = scanner.nextInt();

        if (choice == 1) {

            System.out.println("\nYou selected GODZILLA!");
            return 1;

        } else if (choice == 2) {

            System.out.println("\nYou selected KING KONG!");
            return 2;

        } else if (choice == 3) {

            System.out.println("\nLeaving the game...");
            return 3;

        } else {

            System.out.println("\nInvalid character selection!");
            return -1;
        }
    }


    

    private static int placeBet() {

        System.out.println("\n========== BETTING SYSTEM ==========");
        System.out.println("Available Balance: " + balance + " coins");

        System.out.print("Enter your bet: ");

        // CHECK IF INPUT IS A NUMBER
        if (!scanner.hasNextInt()) {

            scanner.next();

            System.out.println("Invalid bet! Please enter a number.");

            return -1;
        }

        int bet = scanner.nextInt();

        // MINIMUM BET VALIDATION
        if (bet <= 0) {

            System.out.println("Bet must be greater than zero!");

            return -1;
        }

        // BALANCE VALIDATION
        if (bet > balance) {

            System.out.println("Insufficient balance!");

            return -1;
        }

        System.out.println("Bet accepted: " + bet + " coins");

        return bet;
    }


    

    private static void displayBattle() {

        System.out.println("\n==========================================");
        System.out.println("             BATTLE START!");
        System.out.println("==========================================");

        System.out.println("\nGODZILLA IS APPROACHING...");
        pause(1000);

        System.out.println("KING KONG ENTERS THE BATTLEFIELD...");
        pause(1000);

        System.out.println("THE MONSTERS ARE FIGHTING!");
        pause(1000);

        System.out.println("DETERMINING THE WINNER...");
        pause(1000);
    }


    

    private static String generateWinner() {

        int result = random.nextInt(2);

        if (result == 0) {

            return "GODZILLA";

        } else {

            return "KING KONG";
        }
    }


    

    private static void determineResult(
            int choice, int bet, String winner) {

        boolean playerWon =
                (choice == 1 && winner.equals("GODZILLA")) ||
                (choice == 2 && winner.equals("KING KONG"));

        if (playerWon) {

            System.out.println("\n*** VICTORY! YOU WON! ***");

            // DOUBLE PAYOUT
            balance += bet * 2;

            wins++;
            streak++;

            if (streak > bestStreak) {

                bestStreak = streak;
            }

            System.out.println("You earned " + (bet * 2) + " coins!");

        } else {

            System.out.println("\n*** DEFEAT! YOU LOST! ***");

            losses++;

            streak = 0;

            System.out.println("You lost " + bet + " coins.");
        }
    }


    

    private static void displayRoundResults() {

        System.out.println("\n========== ROUND RESULTS ==========");

        System.out.println("Current Balance: " + balance + " coins");
        System.out.println("Total Wins: " + wins);
        System.out.println("Total Losses: " + losses);
        System.out.println("Current Streak: " + streak);
        System.out.println("Best Streak: " + bestStreak);

        int totalGames = wins + losses;

        if (totalGames > 0) {

            double winRate = (double) wins / totalGames * 100;

            System.out.printf("Win Rate: %.2f%%%n", winRate);
        }

        System.out.println("===================================");
    }


    

    private static boolean playAgain() {

        System.out.println("\n========== PLAY AGAIN ==========");
        System.out.println("[1] PLAY ANOTHER ROUND");
        System.out.println("[2] QUIT GAME");

        System.out.print("\nYour choice: ");

        if (!scanner.hasNextInt()) {

            scanner.next();

            System.out.println("Invalid input! Please try again.");

            return true;
        }

        int choice = scanner.nextInt();

        if (choice == 1) {

            return true;

        } else if (choice == 2) {

            System.out.println("\nThanks for playing!");

            return false;

        } else {

            System.out.println("Invalid choice! Returning to game.");

            return true;
        }
    }


    

    private static void displayFinalResults() {

        System.out.println("\n==========================================");
        System.out.println("                 GAME OVER");
        System.out.println("==========================================");

        System.out.println("Final Balance: " + balance + " coins");
        System.out.println("Total Wins: " + wins);
        System.out.println("Total Losses: " + losses);
        System.out.println("Best Winning Streak: " + bestStreak);

        int totalGames = wins + losses;

        if (totalGames > 0) {

            double winRate = (double) wins / totalGames * 100;

            System.out.printf("Final Win Rate: %.2f%%%n", winRate);

        } else {

            System.out.println("No battles played.");
        }

        System.out.println("------------------------------------------");

        if (balance > STARTING_BALANCE) {

            System.out.println("Congratulations! You made a profit!");

        } else if (balance == STARTING_BALANCE) {

            System.out.println("You finished with your original balance!");

        } else {

            System.out.println("Better luck next time!");
        }

        System.out.println("\nThank you for playing!");
        System.out.println("==========================================");
    }




    private static void pause(int milliseconds) {

        try {

            Thread.sleep(milliseconds);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }
    }

}
