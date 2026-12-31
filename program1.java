
class Book {
    String title;
    String author;
    double price;

    // Default constructor
    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    // Parameterized constructor
    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    // Overloaded constructor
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
        System.out.println("-------------------");
    }
}

// Driver class
class Main {
    public static void main(String[] args) {

        // Object using default constructor
        Book b1 = new Book();

        // Object using parameterized constructor
        Book b2 = new Book("Java Programming", "James Gosling", 650.0);

        // Object using overloaded constructor
        Book b3 = new Book("Python Basics", "Guido van Rossum");

        // Display details
        b1.display();
        b2.display();
        b3.display();
    }
}

