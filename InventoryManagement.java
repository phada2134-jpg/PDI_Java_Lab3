package Lab3;

import java.util.Scanner;

public class InventoryManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();
        sc.nextLine(); // clear buffer

        // Loop for N items
        for (int i = 1; i <= n; i++) {

            System.out.println("\n--- Item " + i + " ---");

            System.out.print("Enter Item ID: ");
            String id = sc.nextLine();

            System.out.print("Enter Item Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Quantity: ");
            int qty = sc.nextInt();

            System.out.print("Enter Price per item: ");
            double price = sc.nextDouble();
            sc.nextLine(); // clear buffer

            // Calculate total cost
            double totalCost = qty * price;

            // Display output
            System.out.println("\n--- Item Details ---");
            System.out.println("Item ID: " + id);
            System.out.println("Item Name: " + name);
            System.out.println("Quantity: " + qty);
            System.out.println("Price per item: " + price);
            System.out.println("Total Cost: " + totalCost);
        }

        sc.close();
    }
}

