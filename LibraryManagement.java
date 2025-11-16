package Lab3;  // <-- Only include if your package is named Lab3

import java.util.Scanner;

class Book {
    int id;
    String title;
    String author;
    double price;

    Book(int id, String title, String author, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void display() {
        System.out.println("ID: " + id + ", Title: " + title +
                           ", Author: " + author + ", Price: " + price);
    }
}

public class LibraryManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of books: ");
        int n = sc.nextInt();
        sc.nextLine();

        Book[] books = new Book[n];
        double sum = 0;

        for (int i = 0; i < n; i++) {
            System.out.println("Enter details for book " + (i + 1));

            System.out.print("Book ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Title: ");
            String title = sc.nextLine();

            System.out.print("Author: ");
            String author = sc.nextLine();

            System.out.print("Price: ");
            double price = sc.nextDouble();

            books[i] = new Book(id, title, author, price);
            sum += price;
        }

        System.out.println("\n--- Book Details ---");
        for (Book b : books) {
            b.display();
        }

        System.out.println("Average Price = " + (sum / n));
    }
}
