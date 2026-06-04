class q2{
    private double salary;
    static String company = "TCS";

    Employee(double salary) {
        this.salary = salary;
    }

    double getSalary() {
        return salary;
    }

    void showSalary() {
        System.out.println("Salary = " + salary);
    }
}

class Manager extends Employee {

    Manager(double salary) {
        super(salary);
    }

    @Override
    void showSalary() {
        System.out.println("Manager Salary = " + (getSalary() + 10000));
    }
}

public class Main {
    public static void main(String[] args) {
        Employee e = new Manager(50000);
        e.showSalary();
    }
}