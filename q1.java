class q1{
    private String name;
    static String college = "ABC College";

    Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    void display() {
        System.out.println("Person: " + name);
    }
}

class Student extends Person {

    Student(String name) {
        super(name);
    }

    @Override
    void display() {
        System.out.println("Student: " + getName());
    }
}

public class Main {
    public static void main(String[] args) {

        Person p = new Student("Tharini"); // Polymorphism

        p.display();

        System.out.println(Person.college);
    }
}