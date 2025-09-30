package bank;

public class SavingsAccount extends Account {
    private final double minimumBalance;

    public SavingsAccount(String accountNumber, String holderName, double openingBalance, double minimumBalance) {
        super(accountNumber, holderName, openingBalance);
        this.minimumBalance = minimumBalance;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        if (balance - amount < minimumBalance) {
            throw new IllegalArgumentException("Withdrawal would breach minimum balance of " + minimumBalance);
        }
        balance -= amount;
        record(new Transaction(Transaction.Type.WITHDRAW, amount, balance, null));
    }
}
