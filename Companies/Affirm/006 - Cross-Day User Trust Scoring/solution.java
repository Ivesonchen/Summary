import java.util.*;
import java.math.*;

class UserInfo {
    Set<String> types = new HashSet<>();
    Double minAmount = null;
    Double maxAmount = null;
}

class PurchaseAnalyzer {
    // Parse and collect users per day
    private final Set<String> usersDay1 = new HashSet<>();
    private final Set<String> usersDay2 = new HashSet<>();

    // Build full user history across both days:
    private final Map<String, UserInfo> userHistory = new HashMap<>();
    private final Set<String> commonUsers = new HashSet<>();

    public PurchaseAnalyzer(List<List<String>> day1Logs, List<List<String>> day2Logs) {
        ingest(day1Logs, usersDay1);
        ingest(day2Logs, usersDay2);
        for (String u : usersDay1) {
            if (usersDay2.contains(u)) {
                commonUsers.add(u);
            }
        }
    }

    private void ingest(List<List<String>> rows, Set<String> usersSet) {
        for (List<String> row : rows) {
            // Expect exactly 4 fields: date, userId, orderType, amount
            String date = row.get(0);
            String userId = row.get(1);
            String orderType = row.get(2);
            String amountStr = row.get(3);
            double amount = Double.parseDouble(amountStr); // parse from string
            usersSet.add(userId);

            UserInfo rec = userHistory.computeIfAbsent(userId, k -> new UserInfo());
            rec.types.add(orderType);
            if (rec.minAmount == null || amount < rec.minAmount) {
                rec.minAmount = amount;
            }
            if (rec.maxAmount == null || amount > rec.maxAmount) {
                rec.maxAmount = amount;
            }
        }
    }

    public List<String> crossDayDiverseUsers() {
        List<String> ans = new ArrayList<>();
        for (String u : commonUsers) {
            UserInfo info = userHistory.get(u);
            if (info != null && info.types.size() >= 2) {
                ans.add(u);
            }
        }
        Collections.sort(ans);
        return ans;
    }

    public int trustScore(String userId, String orderType, double amount) {
        UserInfo info = userHistory.get(userId);
        if (info == null) {
            return 0;
        }

        int typeScore = info.types.contains(orderType) ? 50 : 0;
        double minA = info.minAmount;
        double maxA = info.maxAmount;

        int amountScore;
        if (amount >= minA && amount <= maxA) {
            amountScore = 50;
        } else {
            double over;
            if (amount < minA) {
                over = (minA - amount) / minA;
            } else {
                over = (amount - maxA) / maxA;
            }
            int tenPctChunks = (int) Math.floor(over * 10.0);
            int penalty = 10 * tenPctChunks;
            amountScore = Math.max(0, 50 - penalty);
        }

        return typeScore + amountScore;
    }
}
