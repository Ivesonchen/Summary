import java.util.*;

class Solution {
    public List<List<String>> topValidTransactionAccounts(
            List<List<String>> accounts, List<List<String>> transactions) {
        // Build account balance lookup.
        Map<String, Long> balanceMap = new HashMap<>();
        for (List<String> account : accounts) {
            balanceMap.put(account.get(0), Long.parseLong(account.get(1)));
        }

        Map<String, Integer> countMap = new HashMap<>();
        for (List<String> tx : transactions) {
            String from = tx.get(1);
            String to = tx.get(2);
            long amount = Long.parseLong(tx.get(3));

            if (!balanceMap.containsKey(from) || !balanceMap.containsKey(to)) {
                continue;
            }
            if (amount > balanceMap.get(from)) {
                continue;
            }

            countMap.put(from, countMap.getOrDefault(from, 0) + 1);
        }

        // Sort by count descending, then account number ascending.
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(countMap.entrySet());
        entries.sort((a, b) -> {
            int countCompare = Integer.compare(b.getValue(), a.getValue());
            if (countCompare != 0) {
                return countCompare;
            }
            return a.getKey().compareTo(b.getKey());
        });

        List<List<String>> result = new ArrayList<>();
        for (int i = 0; i < Math.min(10, entries.size()); i++) {
            Map.Entry<String, Integer> entry = entries.get(i);
            result.add(Arrays.asList(entry.getKey(), String.valueOf(entry.getValue())));
        }

        return result;
    }
}
