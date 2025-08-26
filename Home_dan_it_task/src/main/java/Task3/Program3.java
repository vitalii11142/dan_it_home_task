package Task3;

import java.util.Scanner;

public class Program3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the maximum warehouse capacity (kg): ");
        int maxCapacity = scanner.nextInt();
        int remainingCapacity = maxCapacity;

        while (remainingCapacity > 0) {
            System.out.print("Enter the weight of metal to deposit (kg): ");
            int weight = scanner.nextInt();

            if (weight < 5) {
                System.out.println("Cannot accept less than 5 kg.");
                continue;
            }

            if (weight > remainingCapacity) {
                System.out.println("Cannot accept this much metal. Remaining capacity: " + remainingCapacity + " kg.");
                continue;
            }

            remainingCapacity -= weight;
            System.out.println("Metal accepted. Remaining capacity: " + remainingCapacity + " kg.");
        }

        System.out.println("Warehouse is full. Cannot accept more metal.");
    }
}