public class StandardAccount implements IAccount{

    //state
    private final int accountNumber;
    private final double creditLimit;
    protected double balance;

    public StandardAccount(int accountNumber, double creditLimit) {
        this.accountNumber = accountNumber;
        this.creditLimit = (creditLimit > 0) ? 0 : creditLimit;
        this.balance = 0;
    }

    @Override
    public void Deposit(double amount) {
        if (amount <= 0) return;
        balance += amount;
    }

    @Override
    public double Withdraw(double amount) {
        if (amount <= 0) return 0;

        double maxAllowed = balance - creditLimit;
        if (maxAllowed < 0) maxAllowed = 0;

        double withdrawn = Math.min(amount, maxAllowed);
        balance -= withdrawn;
        return withdrawn;
    }

    @Override
    public double GetCurrentBalance() { return balance; }

    @Override
    public int GetAccountNumber() { return accountNumber; }
}

