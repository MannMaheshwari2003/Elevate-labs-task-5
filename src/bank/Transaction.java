package bank;

import java.time.LocalDateTime;

public class Transaction {
    public enum Type { DEPOSIT, WITHDRAW, TRANSFER_IN, TRANSFER_OUT }

    private final LocalDateTime timestamp;
    private final Type type;
    private final double amount;
    private final double balanceAfter;
    private final String description;

    public Transaction(Type type, double amount, double balanceAfter, String description) {
        this.timestamp = LocalDateTime.now();
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.description = description;
    }

    @Override
    public String toString() {
        return String.format("%s | %-12s | %8.2f | bal: %8.2f | %s",
                timestamp, type, amount, balanceAfter, description == null ? "" : description);
    }
}
