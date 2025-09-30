package bank;

public class CheckingAccount extends Account {
    private final double overdraftLimit;

    public CheckingAccount(String accountNumber, String holderName, double openingBalance, double overdraftLimit) {
        super(accountNumber, holderName, openingBalance);
        this.overdraftLimit = overdraftLimit; // allowed negative up to -limit
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        if (balance - amount < -overdraftLimit) {
            throw new IllegalArgumentException("Exceeds overdraft limit of " + overdraftLimit);
        }
        balance -= amount;
        record(new Transaction(Transaction.Type.WITHDRAW, amount, balance, null));
    }
}
