import java.util.ArrayList;
import java.util.List;

public class Bank implements IBank {

    // state
    private final List<IAccount> accounts;

    // constructor
    public Bank() {
        this.accounts = new ArrayList<>();
    }

    @Override
    public void OpenAccount(IAccount account) {
        accounts.add(account);
    }

    @Override
    public void CloseAccount(int accountNumber) {
        IAccount found = null;

        for (IAccount account : accounts) {
            if (account.GetAccountNumber() == accountNumber) {
                found = account;
                break;
            }
        }

        if (found == null) {
            return; // not found -> ignore
        }

        if (found.GetCurrentBalance() < 0) {
            System.out.println("Account is not closed due to debt");
            return;
        }

        accounts.remove(found);
    }

    @Override
    public List<IAccount> GetAllAccounts() {
        return accounts;
    }

    @Override
    public List<IAccount> GetAllAccountsInDebt() {
        List<IAccount> result = new ArrayList<>();
        for (IAccount account : accounts) {
            if (account.GetCurrentBalance() < 0) {
                result.add(account);
            }
        }
        return result;
    }

    @Override
    public List<IAccount> GetAllAccountsWithBalance(double balanceAbove) {
        List<IAccount> result = new ArrayList<>();
        for (IAccount account : accounts) {
            if (account.GetCurrentBalance() > balanceAbove) {
                result.add(account);
            }
        }
        return result;
    }
}
