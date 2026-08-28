import java.util.*;
import java.math.*;

class Solution {
    public int calculateSalary(List<List<String>> records, List<List<Integer>> doublePayPeriods, int salaryRate) {
        Map<String, Integer> acceptTimes = new HashMap<>();
        int totalSalary = 0;

        // Process each record
        for (List<String> r : records) {
            String orderId = r.get(0);
            int timestamp = Integer.parseInt(r.get(1));
            String status = r.get(2);

            if (status.equals("ACCEPTED")) {
                acceptTimes.put(orderId, timestamp);
            } else if (status.equals("CANCELED")) {
                // Fixed pay for canceled
                totalSalary += 5;
            } else if (status.equals("DELIVERED")) {
                int start = acceptTimes.get(orderId);
                int end = timestamp;
                int duration = end - start;
                // Normal pay
                int orderPay = duration * salaryRate;

                // Double pay if within doublePayPeriods
                for (List<Integer> period : doublePayPeriods) {
                    int ps = period.get(0), pe = period.get(1);
                    int overlapStart = Math.max(start, ps);
                    int overlapEnd = Math.min(end, pe);

                    if (overlapEnd > overlapStart) {
                        // Add extra pay for overlapped duration
                        orderPay += (overlapEnd - overlapStart) * salaryRate;
                    }
                }

                totalSalary += orderPay;
            }
        }

        return totalSalary;
    }
}
