package Task2;

public class Program1 {

    static class Vehicle {
        String name;
        int speed;

        public Vehicle(String name, int speed) {
            this.name = name;
            this.speed = speed;
        }

        public void move() {
            System.out.println("Vehicle is moving at " + speed + " km/h");
        }

        public void stop() {
            System.out.println("Vehicle " + name + " has stopped");
        }
    }

    static class Car extends Vehicle {
        int passengerCapacity;

        public Car(String name, int speed, int passengerCapacity) {
            super(name, speed);
            this.passengerCapacity = passengerCapacity;
        }

        public void move() {
            System.out.println("Vehicle " + name + " is moving at " + speed +
                    " km/h with " + passengerCapacity + " passengers");
        }
    }

    static class Truck extends Vehicle {
        double loadCapacity;

        public Truck(String name, int speed, double loadCapacity) {
            super(name, speed);
            this.loadCapacity = loadCapacity;
        }

        public void move() {
            System.out.println("Vehicle " + name + " with load capacity " + loadCapacity +
                    " tons is moving at " + speed + " km/h");
        }
    }

    public static void main(String[] args) {
        Car car = new Car("Toyota", 120, 5);
        Truck truck = new Truck("Volvo", 80, 12.5);

        car.move();
        car.stop();

        System.out.println();

        truck.move();
        truck.stop();
    }
}