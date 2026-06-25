abstract class Vehicle {

    private String brand;

    public Vehicle(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public abstract void move();
}

class Car extends Vehicle {

    public Car(String brand) {
        super(brand);
    }

    @Override
    public void move() {
        System.out.println(getBrand() + " Car is moving on four wheels.");
    }
}

class Motorcycle extends Vehicle {

    public Motorcycle(String brand) {
        super(brand);
    }

    @Override
    public void move() {
        System.out.println(getBrand() + " Motorcycle is moving on two wheels.");
    }
}

public class Main {

    public static void main(String[] args) {

        Vehicle car = new Car("Toyota");
        Vehicle motorcycle = new Motorcycle("Honda");

        car.move();
        motorcycle.move();

        car.setBrand("Nissan");

        System.out.println("Updated Car Brand: " + car.getBrand());

        car.move();
    }
}