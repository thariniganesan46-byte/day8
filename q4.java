class q4 {
    private double balance;
    static String bank = "SBI";

    Account(double balance) {
        this.balance = balance;
    }

    double getBalance() {
        return balance;
    }

    double interest() {
        return balance * 0.02;
    }
}

class SavingsAccount extends Account {

    SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    double interest() {
        return getBalance() * 0.05;
    }
}

public class Main {
    public static void main(String[] args) {
        Account a = new SavingsAccount(10000);
        System.out.println(a.interest());
    }
}