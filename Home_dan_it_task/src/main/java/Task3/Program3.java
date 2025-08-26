package Task3;

import java.util.Scanner;

public class Program3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        int difference = (num1 > num2) ? (num1 - num2) : (num2 - num1);

        System.out.println("The difference is: " + difference);
    }
}
