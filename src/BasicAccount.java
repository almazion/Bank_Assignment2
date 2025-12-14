public class BasicAccount extends StandardAccount {

    // state
    private final double withdrawLimit;

    public BasicAccount(int accountNumber, double withdrawLimit) {
        super(accountNumber, 0); // Basic accounts always have credit limit 0
        this.withdrawLimit = Math.max(0, withdrawLimit);
    }

    @Override
    public double Withdraw(double amount) {
        if (amount <= 0) return 0;

        double capped = Math.min(amount, withdrawLimit);
        return super.Withdraw(capped); // StandardAccount will also ensure we don't go below 0
    }
}

