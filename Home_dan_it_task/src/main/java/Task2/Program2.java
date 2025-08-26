package Task2;

import java.util.Scanner;

public class Program2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter side a: ");
        int a = scanner.nextInt();

        System.out.print("Enter side b: ");
            int b = scanner.nextInt();

            System.out.print("Enter side c: ");
            int c = scanner.nextInt();

            boolean canFormTriangle = (a + b > c ) && (a + c > b) && (b + c > a);

            if (canFormTriangle) {
                System.out.println("You can form a triangle with these sides. ");
            } else {
                System.out.println("You cannot form a triangle with these sides. ");
            }
    }
}
