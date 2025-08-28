package Task1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Car implements Comparable<Car> {
    private String name;
    private int speed;

    public Car(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

    public int getSpeed() {
        return speed;
    }

    public int compareTo(Car other) {
        return Integer.compare(this.speed, other.speed);
    }

    public String toString() {
        return name + " (" + speed + " km/h)";
    }
}

public class Program1 {
    public static void main(String[] args) {
        Car car1 = new Car("BMW", 220);
        Car car2 = new Car("Audi", 200);
        Car car3 = new Car("Mercedes", 210);
        Car car4 = new Car("Toyota", 180);
        Car car5 = new Car("Honda", 190);

        List<Car> cars = new ArrayList<>();
        cars.add(car1);
        cars.add(car2);
        cars.add(car3);
        cars.add(car4);
        cars.add(car5);

        System.out.println("Car list before sorting:");
        for (Car car : cars) {
            System.out.println(car);
        }

        Collections.sort(cars);

        System.out.println("\nCar list after sorting by speed:");
        for (Car car : cars) {
            System.out.println(car);
        }
    }
}