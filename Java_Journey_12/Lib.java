class Book {
    String ISBN;
    String title;
    String author;

    static int bookCount = 0;

    static {
        System.out.println("Library Management System is Ready");
    }

    Book(String ISBN, String title, String author) {
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;
        bookCount++;
    }

    void display() {
        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println();
    }

    static void displayCount() {
        System.out.println("Total Number of Books: " + bookCount);
    }
}

public class Lib {
    public static void main(String[] args) {

        Book b1 = new Book("101", "Java Programming", "James");
        Book b2 = new Book("102", "Python Basics", "Guido");
        Book b3 = new Book("103", "C Programming", "Dennis");

        System.out.println("\nBook Details:");

        b1.display();
        b2.display();
        b3.display();

        Book.displayCount();
    }
}