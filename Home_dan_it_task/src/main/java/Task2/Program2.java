package task2;

class Vehicle {
    private static Vehicle instance;
    private String name;
    private int speed;
    private double price;

    private Vehicle(String name, int speed, double price) {
        this.name = name;
        this.speed = speed;
        this.price = price;
    }

    public static Vehicle getInstance(String name, int speed, double price) {
        if (instance == null) {
            instance = new Vehicle(name, speed, price);
        }
        return instance;
    }

    public String toString() {
        return name + " | Speed: " + speed + " km/h | Price: $" + price + " | Hash: " + this.hashCode();
    }
}

public class Program2 {
    public static void main(String[] args) {
        Vehicle vehicle1 = Vehicle.getInstance("BMW", 220, 50000);
        Vehicle vehicle2 = Vehicle.getInstance("Audi", 200, 45000);
        Vehicle vehicle3 = Vehicle.getInstance("Mercedes", 210, 60000);

        System.out.println(vehicle1);
        System.out.println(vehicle2);
        System.out.println(vehicle3);
    }
}