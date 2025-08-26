package Task5;

import java.util.Random;
import java.util.Scanner;

public class Program5 {
    public static void main(String[] args) {
        int[] numbers = new int[10];
        Random random = new Random();

        System.out.print("Array: ");
        for (int i = 0; i < numbers.length; i ++) {
            numbers[i] = random.nextInt(100) + 1;
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number to search: ");
        int userNumber = scanner.nextInt();

        boolean found = false;
        for (int num : numbers) {
            if (num == userNumber) {
                found =  true;
                break;
            }
        }
        if (found) {
            System.out.println("Yes, the number " + userNumber + "exists in the array.");
        } else {
            System.out.println("No, the number " + userNumber + "is not in the array.");
        }
    }
}
