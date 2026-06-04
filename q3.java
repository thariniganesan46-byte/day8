class q3 {
    private String brand;
    static String showroom = "XYZ Motors";

    Vehicle(String brand) {
        this.brand = brand;
    }

    String getBrand() {
        return brand;
    }

    void display() {
        System.out.println(brand);
    }
}

class Car extends Vehicle {

    Car(String brand) {
        super(brand);
    }

    @Override
    void display() {
        System.out.println("Car: " + getBrand());
    }
}

public class Main {
    public static void main(String[] args) {
        Vehicle v = new Car("Toyota");
        v.display();
    }
}