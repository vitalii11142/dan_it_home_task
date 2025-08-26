package Task1;

import java.util.Scanner;

public class Program1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringBuilder sentence = new StringBuilder();
        String word;

        System.out.println("Enter words (type 'STOP' to finish):");

        while (true) {
            word = scanner.nextLine();

            if (word.equalsIgnoreCase("STOP")) {
                break;
            }
            if (sentence.length() > 0) {
                sentence.append(" ");
            }
            System.out.println("Your sentence: " + sentence.toString());
        }
    }
}
