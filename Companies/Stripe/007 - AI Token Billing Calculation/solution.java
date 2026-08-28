import java.util.*;

class Solution {
    public List<String> calculateMonthlyBilling(List<String> sessions) {
        Map<String, Long> charges = new TreeMap<>();

        for (String session : sessions) {
            String[] parts = session.split(",");
            String userId = parts[0];
            int inputTokens = Integer.parseInt(parts[1]);
            int outputTokens = Integer.parseInt(parts[2]);

            long cost = (inputTokens / 100) * 3L + (outputTokens / 100) * 4L;
            charges.put(userId, charges.getOrDefault(userId, 0L) + cost);
        }

        List<String> result = new ArrayList<>();
        for (Map.Entry<String, Long> entry : charges.entrySet()) {
            result.add(String.format("%s: $%.2f", entry.getKey(), entry.getValue() / 100.0));
        }

        return result;
    }
}
