package EXPERIMENT1;

public class Book {
    String title;
    String author;
    double price;

    // Default Constructor
    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    // Parameterized Constructor
    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    // Overloaded Constructor
    Book(String t, String a) {
        title = t;
        author = a;
        price = 500.0;
    }

    // Method to display book details
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println();
    }
}

// Driver Class
class Main {
    public static void main(String[] args) {

        // Object using Default Constructor
        Book b1 = new Book();

        // Object using Parameterized Constructor
        Book b2 = new Book("Java Programming", "James", 750.0);

        // Object using Overloaded Constructor
        Book b3 = new Book("Python Programming", "Guido");

        System.out.println("Book 1 - Default Constructor");
        b1.display();

        System.out.println("Book 2 - Parameterized Constructor");
        b2.display();

        System.out.println("Book 3 - Overloaded Constructor");
        b3.display();
    }
}
