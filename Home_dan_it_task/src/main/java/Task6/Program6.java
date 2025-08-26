package Task6;

import java.util.Random;

public class Program6 {
    public static void main(String[] args) {
        int[] numbers = new int[45];
        Random random = new Random();

        System.out.print("Array: ");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(101) - 50;
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

        int min = numbers[0];
        int max = numbers[0];

        for (int num : numbers) {
            if (num < min) {
                min = num;
            }
            if (num > max) {
                max = num;
            }
        }
System.out.println("Minimum element: " + min);
        System.out.println("Maximum element: " + max);
    }
}
