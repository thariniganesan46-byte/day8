class q5 {
    double area() {
        return 0;
    }
}

class Circle extends Shape {
    private double radius;
    static final double PI = 3.14;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return PI * radius * radius;
    }
}

public class Main {
    public static void main(String[] args) {
        Shape s = new Circle(5);
        System.out.println(s.area());
    }
}