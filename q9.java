class q9{
    private double bill;
    static String hospital = "Apollo";

    Patient(double bill) {
        this.bill = bill;
    }

    double getBill() {
        return bill;
    }

    double calculateBill() {
        return bill;
    }
}

class InPatient extends Patient {

    InPatient(double bill) {
        super(bill);
    }

    @Override
    double calculateBill() {
        return getBill() + 5000;
    }
}

public class Main {
    public static void main(String[] args) {
        Patient p = new InPatient(10000);
        System.out.println(p.calculateBill());
    }
}