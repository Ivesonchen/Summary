import java.util.*;
import java.math.*;

class BankingSystem {
    private Map<String, Integer> accounts; // Map to store account balances

    public BankingSystem() {
        this.accounts = new HashMap<>();
    }

    public boolean createAccount(int timestamp, String accountId) {
        if (accounts.containsKey(accountId)) {
            return false;
        }

        accounts.put(accountId, 0);
        return true;
    }

    public int deposit(int timestamp, String accountId, int amount) {
        if (!accounts.containsKey(accountId)) {
            return -1;
        }

        int newBalance = accounts.get(accountId) + amount;
        accounts.put(accountId, newBalance);
        return newBalance;
    }

    public int transfer(int timestamp, String sourceAccountId, String targetAccountId, int amount) {
        // Check if both accounts exist and are not the same
        if (!accounts.containsKey(sourceAccountId) || !accounts.containsKey(targetAccountId)
                || sourceAccountId.equals(targetAccountId)) {
            return -1;
        }

        // Check if the source account has enough balance
        int sourceBalance = accounts.get(sourceAccountId);
        if (sourceBalance < amount) {
            return -1;
        }

        accounts.put(sourceAccountId, sourceBalance - amount);
        accounts.put(targetAccountId, accounts.get(targetAccountId) + amount);
        return accounts.get(sourceAccountId);
    }
}
