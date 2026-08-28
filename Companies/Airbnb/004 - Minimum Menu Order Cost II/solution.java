import java.util.*;
import java.math.*;

class MemoResult {
    double cost;
    Set<List<String>> combinations;

    MemoResult(double cost, Set<List<String>> combinations) {
        this.cost = cost;
        this.combinations = combinations;
    }
}

public class Solution { 
    private String[][] menu;
    private Map<Set<String>, MemoResult> memo;

    public List<List<String>> minCostToOrder(String[][] menu, String[] userWants) {
        this.menu = menu;
        this.memo = new HashMap<>();

        Set<String> wantedItems = new HashSet<>(Arrays.asList(userWants));
        MemoResult result = dfs(wantedItems);
        
        return result.cost == Double.MAX_VALUE ? new ArrayList<>() : new ArrayList<>(result.combinations);
    }

    private MemoResult dfs(Set<String> remainingItems) {
        // Base case
        if (remainingItems.isEmpty()) {
            Set<List<String>> baseCombo = new HashSet<>();
            baseCombo.add(new ArrayList<>());
            return new MemoResult(0.0, baseCombo);
        }

        if (memo.containsKey(remainingItems)) {
            return memo.get(remainingItems);
        }

        double minCost = Double.MAX_VALUE;
        Set<List<String>> minCostCombinations = new HashSet<>();

        // Iterate through every menu entry to see if it can satisfy some remaining items.
        for (String[] menuEntry : this.menu) {
            String id = menuEntry[0];
            double price = Double.parseDouble(menuEntry[1]);
            String[] itemsOnMenu = menuEntry[2].split(",");

            // Find which of the remaining wanted items this menu entry provides.
            Set<String> providedItems = new HashSet<>();
            for (String item : itemsOnMenu) {
                if (remainingItems.contains(item)) {
                    providedItems.add(item);
                }
            }

            if (providedItems.isEmpty()) {
                continue;
            }

            // Calculate the new set of items needed after buying this menu entry.
            Set<String> newRemainingItems = new HashSet<>(remainingItems);
            newRemainingItems.removeAll(providedItems);

            MemoResult subResult = dfs(newRemainingItems);
            
            if (subResult.cost != Double.MAX_VALUE) {
                double currentPathCost = price + subResult.cost;
                double epsilon = 1e-6; // For safe floating-point comparison.

                if (currentPathCost < minCost - epsilon) {
                    minCost = currentPathCost;
                    minCostCombinations.clear(); // Discard more expensive combinations.
                }

                // If this path is equally cheap, add its combinations.
                if (Math.abs(currentPathCost - minCost) < epsilon) {
                     for (List<String> subCombo : subResult.combinations) {
                        List<String> newCombo = new ArrayList<>(subCombo);
                        newCombo.add(id);

                        Collections.sort(newCombo);
                        minCostCombinations.add(newCombo);
                    }
                }
            }
        }

        MemoResult finalResult = new MemoResult(minCost, minCostCombinations);
        memo.put(remainingItems, finalResult);
        
        return finalResult;
    }
}
