package Task3;

interface Animal {
    void speak();
}

class Dog implements Animal {
    public void speak() {
        System.out.println("Woof!");
    }
}

class Cat implements Animal {
    public void speak() {
        System.out.println("Meow!");
    }
}

class Bird implements Animal {
    public void speak() {
        System.out.println("Chirp!");
    }
}

class AnimalFactory {
    public Animal createAnimal(String type) {
        if (type.equalsIgnoreCase("dog")) {
            return new Dog();
        } else if (type.equalsIgnoreCase("cat")) {
            return new Cat();
        } else if (type.equalsIgnoreCase("bird")) {
            return new Bird();
        } else {
            return null;
        }
    }
}

public class Program3 {
    public static void main(String[] args) {
        AnimalFactory factory = new AnimalFactory();

        Animal animal1 = factory.createAnimal("dog");
        Animal animal2 = factory.createAnimal("cat");
        Animal animal3 = factory.createAnimal("bird");

        if (animal1 != null) animal1.speak();
        if (animal2 != null) animal2.speak();
        if (animal3 != null) animal3.speak();
    }
}