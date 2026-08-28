import java.util.*;
import java.math.*;

class Solution {
    public double calculateDasherPay(List<List<String>> activities) {
        // Sort activities by time
        activities.sort((a, b) -> convertTimeToMinutes(a.get(0)) - convertTimeToMinutes(b.get(0)));

        Set<String> ongoingOrders = new HashSet<>();
        double totalPay = 0.0;
        double baseRate = 0.3;

        int prevTime = convertTimeToMinutes(activities.get(0).get(0));

        for (List<String> activity : activities) {
            String timeStr = activity.get(0);
            String action = activity.get(1);
            String orderId = activity.get(2);

            int currentTime = convertTimeToMinutes(timeStr);
            int duration = currentTime - prevTime;

            totalPay += ongoingOrders.size() * baseRate * duration;

            if (action.equals("ACCEPTED")) {
                ongoingOrders.add(orderId);
            } else if (action.equals("FULFILLED")) {
                ongoingOrders.remove(orderId);
            }

            prevTime = currentTime;
        }

        return totalPay;
    }

    private int convertTimeToMinutes(String timeStr) {
        String[] parts = timeStr.split(":");
        int hours = Integer.parseInt(parts[0]);
        int minutes = Integer.parseInt(parts[1]);
        return hours * 60 + minutes;
    }
}
