package Lab3;

import java.util.Scanner;

class Customer {
    String accNumber;
    String name;
    double balance;

    // Constructor
    Customer(String accNumber, String name, double balance) {
        this.accNumber = accNumber;
        this.name = name;
        this.balance = balance;
    }

    // Deposit
    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposit successful!");
    }

    // Withdraw
    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("❌ Not enough balance!");
        } else {
            balance -= amount;
            System.out.println("Withdraw successful!");
        }
    }

    // Display customer details
    void display() {
        System.out.println("Account Number: " + accNumber);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }
}

public class SimpleBankingSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of customers: ");
        int n = sc.nextInt();
        sc.nextLine(); // clear buffer

        // Create array to store customers
        Customer[] customers = new Customer[n];

        // Input customer data
        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Customer " + (i + 1) + " ---");

            System.out.print("Enter Account Number: ");
            String acc = sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Balance: ");
            double bal = sc.nextDouble();
            sc.nextLine();

            customers[i] = new Customer(acc, name, bal);
        }

        // Menu
        while (true) {
            System.out.println("\n===== Banking Menu =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display All Accounts");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            int option = sc.nextInt();
            sc.nextLine();

            if (option == 4) {
                System.out.println("Thank you. Goodbye!");
                break;
            }

            switch (option) {
                case 1: // Deposit
                    System.out.print("Enter Account Number: ");
                    String a1 = sc.nextLine();
                    Customer c1 = findCustomer(customers, a1);

                    if (c1 == null) {
                        System.out.println("❌ Account not found!");
                    } else {
                        System.out.print("Enter amount to deposit: ");
                        double amt = sc.nextDouble();
                        sc.nextLine();
                        c1.deposit(amt);
                    }
                    break;

                case 2: // Withdraw
                    System.out.print("Enter Account Number: ");
                    String a2 = sc.nextLine();
                    Customer c2 = findCustomer(customers, a2);

                    if (c2 == null) {
                        System.out.println("❌ Account not found!");
                    } else {
                        System.out.print("Enter amount to withdraw: ");
                        double amt = sc.nextDouble();
                        sc.nextLine();
                        c2.withdraw(amt);
                    }
                    break;

                case 3: // Display all
                    System.out.println("\n--- All Accounts ---");
                    for (Customer c : customers) {
                        c.display();
                        System.out.println("----------------");
                    }
                    break;

                default:
                    System.out.println("Invalid option!");
            }
        }

        sc.close();
    }

    // Helper method: find customer by account number
    public static Customer findCustomer(Customer[] customers, String accNumber) {
        for (Customer c : customers) {
            if (c.accNumber.equals(accNumber)) {
                return c;
            }
        }
        return null;
    }
}

