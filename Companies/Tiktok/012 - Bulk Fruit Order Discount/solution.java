import java.util.*;
import java.math.*;

class Solution {
    public int computeTotalPrice(String[][] orders, String[][] pricingTiers) {
        // Edge case: empty input
        if (orders.length == 0)
            return 0;

        // Build a map for pricing rules: fruit -> List of [quantity, priceDollars] tiers
        Map<String, List<int[]>> ruleMap = new HashMap<>();
        for (String[] rule : pricingTiers) {
            String fruit = rule[0];
            int quantity = Integer.parseInt(rule[1]);
            int priceDollars = Integer.parseInt(rule[2]);

            List<int[]> tiers = ruleMap.get(fruit);
            if (tiers == null) {
                tiers = new ArrayList<>();
                ruleMap.put(fruit, tiers);
            }
            tiers.add(new int[] {quantity, priceDollars});
        }

        // Sort pricing tiers by quantity (ascending) for each fruit
        for (List<int[]> tiers : ruleMap.values()) {
            tiers.sort(Comparator.comparingInt(a -> a[0]));
        }

        // Group orders by fruit name
        Map<String, List<long[]>> fruitOrders = new HashMap<>();
        for (String[] order : orders) {
            String fruit = order[0];
            int quantity = Integer.parseInt(order[1]);
            long timestamp = Long.parseLong(order[2]);

            List<long[]> orderList = fruitOrders.get(fruit);
            if (orderList == null) {
                orderList = new ArrayList<>();
                fruitOrders.put(fruit, orderList);
            }
            orderList.add(new long[] {timestamp, quantity});
        }

        int totalCostDollars = 0;
        long window = 600_000L; // 10 minutes in milliseconds

        // Process each fruit separately
        for (Map.Entry<String, List<long[]>> entry : fruitOrders.entrySet()) {
            String fruit = entry.getKey();
            List<long[]> list = entry.getValue();

            // Edge case: no orders for this fruit
            if (list.isEmpty())
                continue;

            Collections.sort(list, Comparator.comparingLong(a -> a[0])); // sort by timestamp

            List<int[]> priceTiers = ruleMap.get(fruit);
            if (priceTiers == null || priceTiers.isEmpty())
                continue; // Skip if no pricing rules

            // Collect all group quantities for this fruit
            List<Integer> groupQuantities = new ArrayList<>();
            long prevTime = list.get(0)[0];
            int groupQty = (int) list.get(0)[1];

            for (int i = 1; i < list.size(); i++) {
                long currTime = list.get(i)[0];
                int currQty = (int) list.get(i)[1];

                // If within 10-minute window, combine into same group
                if (currTime - prevTime <= window) {
                    groupQty += currQty;
                } else {
                    groupQuantities.add(groupQty);
                    groupQty = currQty;
                }
                prevTime = currTime;
            }
            // Add the last group
            groupQuantities.add(groupQty);

            int maxQty = groupQuantities.stream().mapToInt(Integer::intValue).max().orElse(0);
            if (maxQty == 0)
                continue;

            // Check for single-tier optimization
            if (priceTiers.size() == 1 && priceTiers.get(0)[0] == 1) {
                // Single unit pricing - no DP needed
                int unitPriceDollars = priceTiers.get(0)[1];
                for (int qty : groupQuantities) {
                    totalCostDollars += qty * unitPriceDollars;
                }
            } else {
                // Use optimized DP table
                int[] dpTable = computeDPTable(maxQty, priceTiers);
                for (int qty : groupQuantities) {
                    totalCostDollars += dpTable[qty];
                }
            }
        }

        return totalCostDollars;
    }

    // Compute DP table once per fruit for optimal cost calculation
    // All prices are in dollars
    private int[] computeDPTable(int maxQuantity, List<int[]> priceTiers) {
        int[] dp = new int[maxQuantity + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        // Apply tier pricing optimization
        for (int i = 1; i <= maxQuantity; i++) {
            for (int[] tier : priceTiers) {
                int tierQty = tier[0];
                int tierPriceDollars = tier[1];

                if (i >= tierQty && dp[i - tierQty] != Integer.MAX_VALUE) {
                    dp[i] = Math.min(dp[i], dp[i - tierQty] + tierPriceDollars);
                }
            }
        }

        return dp;
    }
}
