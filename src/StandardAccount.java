public class StandardAccount implements IAccount {

    //state  // Attributes using Encapsulation principle
    private final int accountNumber;
    private final double creditLimit;
    protected double balance;

    public StandardAccount(int accountNumber, double creditLimit) {
        this.accountNumber = accountNumber;
        // If a positive creditLimit is provided, it is treated as 0
        this.creditLimit = (creditLimit > 0) ? 0 : creditLimit;
        this.balance = 0;
    }

    @Override
    public void Deposit(double amount) {
        // Adds the amount to the balance if it's positive
        if (amount <= 0) return;
        balance += amount;
    }

    @Override
    public double Withdraw(double amount) {
        if (amount <= 0) return 0;

        // Calculate maximum allowed withdrawal based on current balance and credit limit
        double maxAllowed = balance - creditLimit;

        // Ensure we don't withdraw more than allowed
        double withdrawn = Math.min(amount, maxAllowed);
        balance -= withdrawn;

        return withdrawn;
    }

    @Override
    public double GetCurrentBalance() {
        return balance;
    }

    @Override
    public int GetAccountNumber() {
        return accountNumber;
    }
}