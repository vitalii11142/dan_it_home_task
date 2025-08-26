package Task4;

import java.util.Scanner;

public class Program4 {
    public static void main(String[] args) {
        String[] names = {"Petya", "Masha", "Olena", "Fedya", "Sasha", "Anton", "Hlib"};
        int[] times = {10, 12, 14, 16, 18, 20};
        String[] places = {"school", "shop", "church", "gym", "cinema", "clinic"};

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter index for a name (0-6): ");
        int nameIndex = scanner.nextInt();

        System.out.println("Enter index for a time (0-5): ");
        int timeIndex = scanner.nextInt();

        System.out.println("Enter index for a place (0-5): ");
        int placeIndex = scanner.nextInt();

        System.out.println((names[nameIndex] + "will go to the " + places[placeIndex] + "at" + times[timeIndex] + ":00"));
    }
}
