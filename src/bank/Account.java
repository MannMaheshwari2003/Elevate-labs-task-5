package bank;

import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    private final String accountNumber;
    private final String holderName;
    protected double balance;
    private final List<Transaction> history = new ArrayList<>();

    protected Account(String accountNumber, String holderName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = openingBalance;
        record(new Transaction(Transaction.Type.DEPOSIT, openingBalance, balance, "Opening Balance"));
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }
    public List<Transaction> getHistory() { return history; }

    protected void record(Transaction tx) { history.add(tx); }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        balance += amount;
        record(new Transaction(Transaction.Type.DEPOSIT, amount, balance, null));
    }

    public abstract void withdraw(double amount);

    public void transferTo(Account target, double amount) {
        if (target == null) throw new IllegalArgumentException("Target cannot be null");
        if (this == target) throw new IllegalArgumentException("Cannot transfer to same account");
        this.withdraw(amount);
        target.balance += amount;
        target.record(new Transaction(Transaction.Type.TRANSFER_IN, amount, target.balance,
                "From " + this.accountNumber));
        this.record(new Transaction(Transaction.Type.TRANSFER_OUT, amount, this.balance,
                "To " + target.accountNumber));
    }

    public void printStatement() {
        System.out.println("\n=== Statement: " + holderName + " (" + accountNumber + ") ===");
        for (Transaction t : history) {
            System.out.println(t);
        }
        System.out.printf("Current Balance: %.2f\n", balance);
    }
}
