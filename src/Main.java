import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        boolean isRunning = true;
        int choice;
        int playAgain;
        int playerScore = 0;
        int compScore = 0;

        System.out.println("Rock Paper Scissors Program");

        while(isRunning){
            System.out.println("***************");
            System.out.println("Options:");
            System.out.println("1. Rock");
            System.out.println("2. Paper");
            System.out.println("3. Scissors");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();

            int challenge = random.nextInt(1, 4);
            System.out.println("***************");

            switch(choice){
                case 1 -> {
                    switch(challenge){
                        case 1 -> {
                            System.out.println("Computer chose Rock");
                            System.out.println("Its a tie!");
                        }
                        case 2 -> {
                            System.out.println("Computer chose Paper");
                            System.out.println("You lost!");
                            compScore += 1;
                        }
                        case 3 -> {
                            System.out.println("Computer chose Scissors");
                            System.out.println("You win!");
                            playerScore += 1;
                        }
                    }
                }
                case 2 -> {
                    switch(challenge){
                        case 1 -> {
                            System.out.println("Computer chose Rock");
                            System.out.println("You win!");
                            playerScore += 1;
                        }
                        case 2 -> {
                            System.out.println("Computer chose Paper");
                            System.out.println("Its a tie!");
                        }
                        case 3 -> {
                            System.out.println("Computer chose Scissors");
                            System.out.println("You lost!");
                            compScore += 1;
                        }
                    }
                }
                case 3 -> {
                    switch(challenge){
                        case 1 -> {
                            System.out.println("Computer chose Rock");
                            System.out.println("You lost!");
                            compScore += 1;
                        }
                        case 2 -> {
                            System.out.println("Computer chose Paper");
                            System.out.println("You win!");
                            playerScore += 1;
                        }
                        case 3 -> {
                            System.out.println("Computer chose Scissors");
                            System.out.println("Its a tie!");
                        }
                    }
                }
            }

            System.out.println("The score is " + playerScore + "-" + compScore);

            System.out.println("***************");
            System.out.println("Play again?");
            System.out.println("1. Yes");
            System.out.println("2. No");
            System.out.print("Enter choice: ");
            playAgain = scanner.nextInt();

            if(playAgain == 2){
                System.out.println("***************");
                System.out.println("Thanks for playing!");
                isRunning = false;
            }
        }

        scanner.close();
    }
}
