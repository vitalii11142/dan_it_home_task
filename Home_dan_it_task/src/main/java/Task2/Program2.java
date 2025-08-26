package Task2;

import java.util.Scanner;

public class Program2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String input = scanner.nextLine();

        String reversed = new StringBuilder(input).reverse().toString();

        if (input.equals(reversed)) {
            System.out.println("The number " + input + "is a palindrome.");
        } else {
            System.out.println("The number " + input + " is NOT a palindrome.");
        }
    }
}
