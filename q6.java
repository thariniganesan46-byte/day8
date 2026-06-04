class q6 {
    private String title;
    static String library = "Central Library";

    Book(String title) {
        this.title = title;
    }

    String getTitle() {
        return title;
    }

    void display() {
        System.out.println(title);
    }
}

class EBook extends Book {

    EBook(String title) {
        super(title);
    }

    @Override
    void display() {
        System.out.println("EBook: " + getTitle());
    }
}

public class Main {
    public static void main(String[] args) {
        Book b = new EBook("Java");
        b.display();
    }
}