import java.util.*;
import java.math.*;

class TransactionSystem {
    private Map<String, Double> balances;

    public TransactionSystem(List<List<String>> transactions, List<List<String>> accounts) {
        balances = new HashMap<>();
        for (List<String> account : accounts) {
            String name = account.get(0);
            double balance = Double.parseDouble(account.get(1));
            balances.put(name, balance);
        }

        // Process each transaction
        for (List<String> txn : transactions) {
            String from = txn.get(0);
            String to = txn.get(1);
            String percentStr = txn.get(2);

            double percentage = Double.parseDouble(percentStr.replace("%", "")) / 100;
            double transferAmount = balances.get(from) * percentage;

            balances.put(from, balances.get(from) - transferAmount);
            balances.put(to, balances.get(to) + transferAmount);
        }
    }

    public List<Double> getBalances() {
        List<String> sortedKeys = new ArrayList<>(balances.keySet());
        Collections.sort(sortedKeys);

        List<Double> res = new ArrayList<>();
        for (String key : sortedKeys) {
            res.add(balances.get(key));
        }
        return res;
    }
}
