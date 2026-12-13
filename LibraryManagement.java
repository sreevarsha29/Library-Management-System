
import java.util.*;

// Abstraction
abstract class Person {
    abstract void displayDetails();
}

// Book Class - Encapsulation
class Book {
    private int id;
    private String name;
    private boolean available;

    Book(int id, String name) {
        this.id = id;
        this.name = name;
        this.available = true;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean status) {
        available = status;
    }
}

// User Class
class User extends Person {
    String userName;

    User(String userName) {
        this.userName = userName;
    }

    @Override
    void displayDetails() {
        System.out.println("User Name: " + userName);
    }
}

// Inheritance
class Student extends User {
    Student(String name) {
        super(name);
    }
}

// Library Class
class Library {
    ArrayList<Book> books = new ArrayList<>();

    // Add Book
    void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    // Display Books
    void displayBooks() {
        System.out.println("\n--- Available Books ---");

        for (Book b : books) {
            System.out.println(
                b.getId() + " - " + b.getName() +
                " - " + (b.isAvailable() ? "Available" : "Borrowed")
            );
        }
    }

    // Borrow Book
    void borrowBook(int id) {
        for (Book b : books) {
            if (b.getId() == id && b.isAvailable()) {
                b.setAvailable(false);
                System.out.println("Book borrowed successfully!");
                return;
            }
        }

        System.out.println("Book not available!");
    }

    // Return Book
    void returnBook(int id) {
        for (Book b : books) {
            if (b.getId() == id && !b.isAvailable()) {
                b.setAvailable(true);
                System.out.println("Book returned successfully!");
                return;
            }
        }

        System.out.println("Invalid book ID!");
    }
}

// Main Class
public class LibraryManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        // Default Books
        library.books.add(new Book(1, "Java"));
        library.books.add(new Book(2, "Python"));
        library.books.add(new Book(3, "HTML"));

        int choice;

        do {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Display Books");
            System.out.println("2. Add Book");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    library.displayBooks();
                    break;

                case 2:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();

                    library.addBook(new Book(id, name));
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    library.borrowBook(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter Book ID: ");
                    library.returnBook(sc.nextInt());
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        
    }
}
