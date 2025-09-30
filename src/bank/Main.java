package bank;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Bank Account Simulation\n");

        SavingsAccount savings = new SavingsAccount("S-1001", "Alice", 1000, 100);
        CheckingAccount checking = new CheckingAccount("C-2001", "Bob", 500, 300);

        while (true) {
            printMenu();
            int choice = readInt("Choose: ");
            try {
                switch (choice) {
                    case 1 -> depositMenu(savings, checking);
                    case 2 -> withdrawMenu(savings, checking);
                    case 3 -> transferMenu(savings, checking);
                    case 4 -> { savings.printStatement(); checking.printStatement(); }
                    case 0 -> { System.out.println("Goodbye!"); return; }
                    default -> System.out.println("Invalid choice");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n1) Deposit  2) Withdraw  3) Transfer  4) Statements  0) Exit");
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (true) {
            try {
                int v = Integer.parseInt(scanner.nextLine().trim());
                return v;
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    private static double readAmount() {
        System.out.print("Amount: ");
        while (true) {
            try {
                double v = Double.parseDouble(scanner.nextLine().trim());
                if (v <= 0) throw new NumberFormatException();
                return v;
            } catch (NumberFormatException e) {
                System.out.print("Enter a positive amount: ");
            }
        }
    }

    private static Account pickAccount(SavingsAccount s, CheckingAccount c) {
        System.out.print("Pick account (1=Saving, 2=Checking): ");
        while (true) {
            String in = scanner.nextLine().trim();
            if ("1".equals(in)) return s;
            if ("2".equals(in)) return c;
            System.out.print("Enter 1 or 2: ");
        }
    }

    private static void depositMenu(SavingsAccount s, CheckingAccount c) {
        Account acc = pickAccount(s, c);
        double amt = readAmount();
        acc.deposit(amt);
        System.out.printf("Deposited %.2f. New balance: %.2f\n", amt, acc.getBalance());
    }

    private static void withdrawMenu(SavingsAccount s, CheckingAccount c) {
        Account acc = pickAccount(s, c);
        double amt = readAmount();
        acc.withdraw(amt);
        System.out.printf("Withdrew %.2f. New balance: %.2f\n", amt, acc.getBalance());
    }

    private static void transferMenu(SavingsAccount s, CheckingAccount c) {
        System.out.println("From account:");
        Account from = pickAccount(s, c);
        System.out.println("To account:");
        Account to = pickAccount(s, c);
        double amt = readAmount();
        from.transferTo(to, amt);
        System.out.println("Transfer complete.");
    }
}
