package Task1;

import java.util.Random;
import java.util.Scanner;

public class Program1 {
    private String name;
    private int gameNumber;

    // Constructor
    public Program1(String name) {
        this.name = name;
        Random random = new Random();
        this.gameNumber = random.nextInt(101); // число от 0 до 100
    }

    // Method to start the game
    public void startGame(Scanner scanner) {
        System.out.println("Let the game begin!");

        while (true) {
            System.out.print("Enter your guess: ");
            int guess = scanner.nextInt();

            if (guess < gameNumber) {
                System.out.println("Your number is too small. Please, try again.");
            } else if (guess > gameNumber) {
                System.out.println("Your number is too big. Please, try again.");
            } else {
                System.out.println("Congratulations, " + name + "!");
                break;
            }
        }
    }

    // Main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask for player's name
        System.out.print("Enter your name: ");
        String playerName = scanner.nextLine();

        // Create game object
        Program1 game = new Program1(playerName);

        // Start the game
        game.startGame(scanner);
    }
}