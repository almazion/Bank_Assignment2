public class PremiumAccount extends StandardAccount {

    public PremiumAccount(int accountNumber) {
        super(accountNumber, 0); // credit limit irrelevant for premium
    }

    @Override
    public double Withdraw(double amount) {
        if (amount <= 0) return 0;

        balance -= amount; // no limit at all
        return amount;
    }
}
