
class LibraryItem {
    int id, year;
    String title;

    static int count = 0;

    // Full constructor
    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }

    // Quick placeholder constructor
    LibraryItem(int id) {
        this(id, "Unknown", 0);
    }

    // Copy constructor
    LibraryItem(LibraryItem item) {
        this(item.id, item.title, item.year);
    }

    double lateFee(int days) {
        return 0;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }
}

class Book extends LibraryItem {
    String author;
    int pages;

    // Full constructor
    Book(int id, String title, int year,
         String author, int pages) {

        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    // Placeholder constructor
    Book(int id) {
        super(id);
        author = "Unknown";
        pages = 0;
    }

    // Copy constructor
    Book(Book b) {
        super(b);
        author = b.author;
        pages = b.pages;
    }

    double lateFee(int days) {
        return days * 2;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    // Full constructor
    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean isRestricted) {

        super(id, title, year, author, pages);
        this.edition = edition;
        this.isRestricted = isRestricted;
    }

    // Placeholder constructor
    ReferenceBook(int id) {
        super(id);
        edition = 0;
        isRestricted = true;
    }

    // Copy constructor
    ReferenceBook(ReferenceBook r) {
        super(r);
        edition = r.edition;
        isRestricted = r.isRestricted;
    }

    // Reference books cannot be borrowed
    double lateFee(int days) {
        return 0;
    }

    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
        System.out.println("Borrowing: Not Allowed");
    }
}

class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    // Full constructor
    Magazine(int id, String title, int year,
             int issueNumber, String publisher) {

        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    // Placeholder constructor
    Magazine(int id) {
        super(id);
        issueNumber = 0;
        publisher = "Unknown";
    }

    // Copy constructor
    Magazine(Magazine m) {
        super(m);
        issueNumber = m.issueNumber;
        publisher = m.publisher;
    }

    double lateFee(int days) {
        return days * 1;
    }

    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }
}

class Library {
    public static void main(String args[]) {

        // Creating full-detail objects
        Book b1 = new Book(
            101, "Java Programming", 2024,
            "James", 500
        );

        ReferenceBook r1 = new ReferenceBook(
            102, "Data Structures", 2023,
            "Mark", 600, 2, true
        );

        Magazine m1 = new Magazine(
            103, "Technology Today", 2025,
            10, "Tech Publications"
        );

        // Creating placeholder object
        Book b2 = new Book(104);

        // Creating duplicate objects
        Book b3 = new Book(b1);
        Magazine m2 = new Magazine(m1);

        // Mixed list of library items
        LibraryItem items[] = {b1, r1, m1, b2, b3, m2};

        System.out.println("LIBRARY MANAGEMENT REPORT");

        for (LibraryItem item : items) {

            item.display();

            System.out.println("Late Fee for 5 days: Rs."
                               + item.lateFee(5));

            System.out.println("--------------------");
        }

        System.out.println("Total Items Created: "
                           + LibraryItem.count);
    }
}
