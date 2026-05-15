import java.util.ArrayList;
import java.util.Scanner;

class Book {
    int id;
    String name;
    String author;
    boolean issued;

    Book(int id, String name, String author) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.issued = false;
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {

        ArrayList<Book> books = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    books.add(new Book(id, name, author));
                    System.out.println("Book Added Successfully!");
                    break;

                case 2:
                    if (books.isEmpty()) {
                        System.out.println("No books available.");
                    } else {
                        System.out.println("\nBook List:");
                        for (Book b : books) {
                            System.out.println("ID: " + b.id +
                                    ", Name: " + b.name +
                                    ", Author: " + b.author +
                                    ", Status: " + (b.issued ? "Issued" : "Available"));
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Book ID to Search: ");
                    int searchId = sc.nextInt();

                    boolean found = false;
                    for (Book b : books) {
                        if (b.id == searchId) {
                            System.out.println("Book Found:");
                            System.out.println("Name: " + b.name);
                            System.out.println("Author: " + b.author);
                            System.out.println("Status: " + (b.issued ? "Issued" : "Available"));
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Book Not Found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Book ID to Issue: ");
                    int issueId = sc.nextInt();

                    for (Book b : books) {
                        if (b.id == issueId) {
                            if (!b.issued) {
                                b.issued = true;
                                System.out.println("Book Issued Successfully!");
                            } else {
                                System.out.println("Book Already Issued!");
                            }
                            break;
                        }
                    }
                    break;

                case 5:
                    System.out.print("Enter Book ID to Return: ");
                    int returnId = sc.nextInt();

                    for (Book b : books) {
                        if (b.id == returnId) {
                            if (b.issued) {
                                b.issued = false;
                                System.out.println("Book Returned Successfully!");
                            } else {
                                System.out.println("Book was not issued.");
                            }
                            break;
                        }
                    }
                    break;

                case 6:
                    System.out.print("Enter Book ID to Delete: ");
                    int deleteId = sc.nextInt();

                    boolean removed = books.removeIf(b -> b.id == deleteId);

                    if (removed) {
                        System.out.println("Book Deleted Successfully!");
                    } else {
                        System.out.println("Book Not Found!");
                    }
                    break;

                case 7:
                    System.out.println("Exiting Program...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}