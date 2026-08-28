import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> getEndOfDayBalance(List<List<String>> transactions, List<List<String>> initialBalance) {
        // Create hash map to record the balance for each merchant
        Map<String, Integer> initial = new HashMap<>();

        // Initialization
        for (List<String> x : initialBalance) {
            initial.put(x.get(0), Integer.parseInt(x.get(1)));
        }

        // Loop through transactions and update balance
        for (List<String> transaction : transactions) {
            String send = transaction.get(0);
            String get = transaction.get(1);
            int cost = Integer.parseInt(transaction.get(2));
            initial.put(send, initial.getOrDefault(send, 0) - cost);
            initial.put(get, initial.getOrDefault(get, 0) + cost);
        }

        List<String> sortKeys = new ArrayList<>(initial.keySet());
        Collections.sort(sortKeys);
        List<Integer> result = new ArrayList<>();
        for (String key : sortKeys) {
            result.add(initial.get(key));
        }
        
        return result;
    }
}
