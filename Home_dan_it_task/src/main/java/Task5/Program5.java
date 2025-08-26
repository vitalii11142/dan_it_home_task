package Task5;

import java.util.Scanner;

public class Program5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        System.out.print("Enter operation (+, -, *, /, %,): ");
        char op = scanner.next().charAt(0);

        int result = (op == '+') ? (num1 + num2) :
                (op == '-') ? (num1 - num2) :
                        (op == '*') ? (num1 * num2) :
                                (op == '/') ? (num2 !=0 ? num1 / num2 : 0) :
                                        (op == '%') ? (num2 !=0 ? num1 % num2 : 0) : 0;

        System.out.println("Result: " + result);
    }

}
