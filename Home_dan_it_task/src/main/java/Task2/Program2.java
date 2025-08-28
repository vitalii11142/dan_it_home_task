package Task2;

import java.util.HashSet;
import java.util.Set;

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

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String toString() {
        return name + " " + surname + " (" + age + ")";
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Person)) return false;
        Person other = (Person) obj;
        return name.equals(other.name) && surname.equals(other.surname) && age == other.age;
    }

    public int hashCode() {
        return name.hashCode() + surname.hashCode() + age;
    }
}

public class Program2 {
    public static void main(String[] args) {
        Set<Person> people = new HashSet<>();

        Person p1 = new Person("Alice", "Smith", 20);
        Person p2 = new Person("Bob", "Brown", 21);
        Person p3 = new Person("Alice", "Smith", 20); // дубликат
        Person p4 = new Person("Diana", "White", 22);
        Person p5 = new Person("Ethan", "Black", 23);

        people.add(p1);
        people.add(p2);
        people.add(p3);
        people.add(p4);
        people.add(p5);

        System.out.println("Set of people:");
        for (Person p : people) {
            System.out.println(p);
        }

        System.out.println("\nSize of set: " + people.size());
        System.out.println("Contains Alice Smith 20? " + people.contains(new Person("Alice", "Smith", 20)));

        System.out.println("\nRemove Diana White 22");
        people.remove(new Person("Diana", "White", 22));
        System.out.println("Set after removal:");
        for (Person p : people) {
            System.out.println(p);
        }

        System.out.println("\nIterating using forEach:");
        people.forEach(System.out::println);

        System.out.println("\nCheck if set is empty: " + people.isEmpty());
        people.clear();
        System.out.println("Set cleared. Is empty now? " + people.isEmpty());
    }
}