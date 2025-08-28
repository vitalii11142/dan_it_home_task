package Task4;

class Car {
    private String model;
    private double price;
    private int maxSpeed;
    private int countOfWheels;

    private Car(Builder builder) {
        this.model = builder.model;
        this.price = builder.price;
        this.maxSpeed = builder.maxSpeed;
        this.countOfWheels = builder.countOfWheels;
    }

    public String toString() {
        return "Car{model='" + model + "', price=" + price +
                ", maxSpeed=" + maxSpeed + ", countOfWheels=" + countOfWheels + "}";
    }

    public static class Builder {
        private String model;
        private double price;
        private int maxSpeed;
        private int countOfWheels;

        public Builder setModel(String model) {
            this.model = model;
            return this;
        }

        public Builder setPrice(double price) {
            this.price = price;
            return this;
        }

        public Builder setMaxSpeed(int maxSpeed) {
            this.maxSpeed = maxSpeed;
            return this;
        }

        public Builder setCountOfWheels(int countOfWheels) {
            this.countOfWheels = countOfWheels;
            return this;
        }

        public Car build() {
            return new Car(this);
        }
    }
}

public class Program4 {
    public static void main(String[] args) {
        Car car = new Car.Builder()
                .setModel("BMW")
                .setPrice(50000)
                .setMaxSpeed(220)
                .setCountOfWheels(4)
                .build();

        System.out.println(car);
    }
}