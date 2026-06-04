class q10 {
    private String name;
    static String platform = "Udemy";

    Course(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    void info() {
        System.out.println(name);
    }
}

class OnlineCourse extends Course {

    OnlineCourse(String name) {
        super(name);
    }

    @Override
    void info() {
        System.out.println("Online Course: " + getName());
    }
}

public class Main {
    public static void main(String[] args) {
        Course c = new OnlineCourse("Java Programming");
        c.info();
    }
}