package Task1;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Person {
    private String name;
    private String surname;
    private int age;

    public Person(String name, String surname, int age) {
        this.name = name;
        this.surname = surname;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public int getAge() {
        return age;
    }

    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", age=" + age +
                '}';
    }
}

public class Program1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, Person> people = new HashMap<>();

        while (true) {
            System.out.println("Enter command (addPerson / getPerson / exit):");
            String command = scanner.nextLine();

            if (command.equalsIgnoreCase("exit")) {
                System.out.println("Exiting program...");
                break;
            } else if (command.equalsIgnoreCase("addPerson")) {
                System.out.println("Enter surname:");
                String surname = scanner.nextLine().toUpperCase();

                System.out.println("Enter name:");
                String name = scanner.nextLine();

                int age;
                while (true) {
                    System.out.println("Enter age:");
                    String ageInput = scanner.nextLine();
                    try {
                        age = Integer.parseInt(ageInput);
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid age. Please enter a number.");
                    }
                }

                if (people.containsKey(surname)) {
                    System.out.println("Person with this surname already exists. Replace? (yes/no)");
                    String answer = scanner.nextLine();
                    if (answer.equalsIgnoreCase("yes")) {
                        people.put(surname, new Person(name, surname, age));
                        System.out.println("Person replaced.");
                    } else {
                        System.out.println("Person not updated.");
                    }
                } else {
                    people.put(surname, new Person(name, surname, age));
                    System.out.println("Person added.");
                }

            } else if (command.equalsIgnoreCase("getPerson")) {
                if (people.isEmpty()) {
                    System.out.println("The list is empty.");
                    continue;
                }
                System.out.println("Enter surname to search:");
                String surnameSearch = scanner.nextLine().toUpperCase();
                if (people.containsKey(surnameSearch)) {
                    System.out.println("Found: " + people.get(surnameSearch));
                } else {
                    System.out.println("Person not found. Available surnames: " + people.keySet());
                }

            } else {
                System.out.println("Unknown command. Try again.");
            }
        }

        scanner.close();
    }
}