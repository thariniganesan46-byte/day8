class q8 {
    private double fare;
    static String theater = "PVR";

    Ticket(double fare) {
        this.fare = fare;
    }

    double getFare() {
        return fare;
    }

    double calculateFare() {
        return fare;
    }
}

class MovieTicket extends Ticket {

    MovieTicket(double fare) {
        super(fare);
    }

    @Override
    double calculateFare() {
        return getFare() + 50;
    }
}

public class Main {
    public static void main(String[] args) {
        Ticket t = new MovieTicket(200);
        System.out.println(t.calculateFare());
    }
}