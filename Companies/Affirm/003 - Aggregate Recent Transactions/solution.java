import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

/* This is a provided API class. */
class TimeUtils {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static int hoursBetween(String earlierTime, String laterTime) {
        LocalDateTime earlier = LocalDateTime.parse(earlierTime, FORMATTER);
        LocalDateTime later = LocalDateTime.parse(laterTime, FORMATTER);
        return (int) ChronoUnit.HOURS.between(earlier, later);
    }
}

class Solution {
    public Map<String, Map<Integer, Integer>> aggregateTransactions(String[][] transactions, String currentTime) {
        Map<String, Map<Integer, Integer>> result = new HashMap<>();

        for (String[] transaction : transactions) {
            String status = transaction[2];

            if (!"COMPLETED".equals(status)) {
                continue;
            }

            String startTime = transaction[4];
            int diff = TimeUtils.hoursBetween(startTime, currentTime);
            if (diff < 0 || diff > 23) {
                continue;
            }

            int amount = Integer.parseInt(transaction[0]);
            String merchantId = transaction[1];
            Map<Integer, Integer> byHour = result.get(merchantId);
            if (byHour == null) {
                byHour = new HashMap<>();
                result.put(merchantId, byHour);
            }

            byHour.put(diff, byHour.getOrDefault(diff, 0) + amount);
        }

        return result;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");
        String currentTime = "2025-12-02 00:00";

        String[][] transactions = {
                {"20", "M1", "COMPLETED", "U1", "2025-12-01 01:00"},
                {"5", "M1", "COMPLETED", "U2", "2025-12-01 02:00"},
                {"100", "M1", "PENDING", "U3", "2025-12-01 03:00"},
                {"7", "M2", "COMPLETED", "U4", "2025-12-01 23:00"},
                {"9", "M2", "COMPLETED", "U5", "2025-11-30 23:00"}
        };

        System.out.println(new Solution().aggregateTransactions(
                transactions, currentTime));
        // Expected: {"M1": {22: 5, 23: 20}, "M2": {1: 7}}
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");
        String currentTime = "2026-01-10 12:00";

        String[][] transactions = {
                {"10", "M1", "COMPLETED", "U1", "2026-01-10 08:00"},
                {"15", "M1", "COMPLETED", "U2", "2026-01-10 08:00"},
                {"30", "M1", "FAILED", "U3", "2026-01-10 07:00"},
                {"40", "M1", "COMPLETED", "U4", "2026-01-09 12:00"},
                {"50", "M2", "COMPLETED", "U5", "2026-01-10 13:00"}
        };

        System.out.println(new Solution().aggregateTransactions(
                transactions, currentTime));
        // Expected: {"M1": {4: 25}}
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");
        String currentTime = "2026-03-05 10:00";

        String[][] transactions = {
                {"8", "M1", "COMPLETED", "U1", "2026-03-05 10:00"},
                {"9", "M1", "COMPLETED", "U2", "2026-03-04 11:00"},
                {"10", "M1", "COMPLETED", "U3", "2026-03-04 10:00"}
        };

        System.out.println(new Solution().aggregateTransactions(
                transactions, currentTime));
        // Expected: {"M1": {0: 8, 23: 9}}
    }

    private static void test4() {
        System.out.println("===== Test 4 =====");
        String currentTime = "2025-12-02 00:00";

        String[][] transactions = {
                {"12", "M1", "PENDING", "U1", "2025-12-01 23:00"},
                {"18", "M2", "FAILED", "U2", "2025-12-01 22:00"}
        };

        System.out.println(new Solution().aggregateTransactions(
                transactions, currentTime));
        // Expected: {}
    }

    private static void test5() {
        System.out.println("===== Test 5 =====");
        String currentTime = "2025-12-02 00:00";

        String[][] transactions = {
                {"5", "M1", "COMPLETED", "U1", "2025-12-01 22:00"},
                {"7", "M2", "COMPLETED", "U2", "2025-12-01 22:00"},
                {"11", "M1", "COMPLETED", "U3", "2025-12-01 18:00"},
                {"13", "M2", "COMPLETED", "U4", "2025-12-01 22:00"},
                {"17", "M3", "COMPLETED", "U5", "2025-12-01 18:00"}
        };

        System.out.println(new Solution().aggregateTransactions(
                transactions, currentTime));
        // Expected: {"M1": {2: 5, 6: 11}, "M2": {2: 20}, "M3": {6: 17}}
    }
}
