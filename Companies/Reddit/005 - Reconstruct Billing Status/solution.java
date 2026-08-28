import java.util.*;
import java.math.*;

public class Solution {
    public List<List<String>> processTransactions(List<List<String>> transactions) {
        Map<String, int[]> accountMap = new HashMap<>();

        // Sort by timestamp
        List<List<String>> sorted = new ArrayList<>(transactions);
        sorted.sort((a, b) -> {
            long timestampA = Long.parseLong(a.get(4));
            long timestampB = Long.parseLong(b.get(4));
            return Long.compare(timestampA, timestampB);
        });

        for (List<String> txn : sorted) {
            String userId = txn.get(1);
            String adDeliveryStr = txn.get(2);
            String paymentStr = txn.get(3);

            int[] account = accountMap.get(userId);
            if (account == null) {
                account = new int[] {0, 0};
                accountMap.put(userId, account);
            }

            if (!adDeliveryStr.isEmpty()) {
                account[0] = account[0] + Integer.parseInt(adDeliveryStr);
            }

            if (!paymentStr.isEmpty()) {
                account[1] = account[1] + Integer.parseInt(paymentStr);
            }
        }

        // Convert to output format sorted by userId
        List<List<String>> result = new ArrayList<>();
        List<String> userIds = new ArrayList<>(accountMap.keySet());
        Collections.sort(userIds);

        for (String userId : userIds) {
            int[] account = accountMap.get(userId);
            result.add(Arrays.asList(userId, String.valueOf(account[0]), String.valueOf(account[1])));
        }

        return result;
    }
}
