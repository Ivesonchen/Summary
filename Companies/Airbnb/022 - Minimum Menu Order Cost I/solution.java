import java.util.*;
import java.math.*;

class Solution {
    private String[][] menu;
    private Map<Set<String>, Double> memo;

    public double minCostToOrder(String[][] menu, String[] userWants) {
        this.menu = menu;
        this.memo = new HashMap<>();

        Set<String> wantedItems = new HashSet<>(Arrays.asList(userWants));
        double result = findMinCost(wantedItems);

        return result == Double.MAX_VALUE ? -1 : result;
    }

    private double findMinCost(Set<String> remainingItems) {
        if (remainingItems.isEmpty()) {
            return 0.0;
        }

        if (memo.containsKey(remainingItems)) {
            return memo.get(remainingItems);
        }

        double minCost = Double.MAX_VALUE;
        for (String[] menuEntry : menu) {
            double price = Double.parseDouble(menuEntry[1]);
            String[] items = menuEntry[2].split(",");

            // Find which wanted items this menu entry provides
            Set<String> providedItems = new HashSet<>();
            for (String item : items) {
                if (remainingItems.contains(item)) {
                    providedItems.add(item);
                }
            }

            // Skip if this menu entry doesn't provide any wanted items
            if (providedItems.isEmpty()) {
                continue;
            }

            // Calculate remaining items after using this menu entry
            Set<String> newRemainingItems = new HashSet<>(remainingItems);
            newRemainingItems.removeAll(providedItems);

            // Recursively solve for remaining items
            double subCost = findMinCost(newRemainingItems);
            if (subCost != Double.MAX_VALUE) {
                minCost = Math.min(minCost, price + subCost);
            }
        }

        memo.put(remainingItems, minCost);
        return minCost;
    }
}
