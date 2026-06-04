class q7 {
    private double price;
    static double GST = 18;

    Product(double price) {
        this.price = price;
    }

    double getPrice() {
        return price;
    }

    double finalPrice() {
        return price;
    }
}

class DiscountedProduct extends Product {

    DiscountedProduct(double price) {
        super(price);
    }

    @Override
    double finalPrice() {
        return getPrice() * 0.9;
    }
}

public class Main {
    public static void main(String[] args) {
        Product p = new DiscountedProduct(1000);
        System.out.println(p.finalPrice());
    }
}