import java.util.*;
import java.math.*;

class Solution {
    public List<List<String>> fractionInvent(List<List<String>> orders, List<List<String>> inventory) {
        Map<String, Integer> invDict = new HashMap<>();
        for (List<String> item : inventory) {
            String symbol = item.get(0);
            int qty = Integer.parseInt(item.get(1));
            invDict.put(symbol, qty);
        }

        for (List<String> order : orders) {
            String symbol = order.get(0);
            String side = order.get(1);
            String qtyStr = order.get(2);
            String currentPriceStr = order.get(3);
            int currentPrice = Integer.parseInt(currentPriceStr);  // price is multiplied by 100

            // Ensure the symbol exists in our inventory. If not, initialize to 0.
            if (!invDict.containsKey(symbol)) {
                invDict.put(symbol, 0);
            }

            int orderShares;
            if (qtyStr.startsWith("$")) {
                int dollarAmount = Integer.parseInt(qtyStr.substring(1));
                orderShares = (dollarAmount * 100) / currentPrice;
            } else {
                orderShares = Integer.parseInt(qtyStr);
            }

            // Process order based on buy or sell.
            if (side.equals("B")) {
                // Customer buys shares from us.
                if (invDict.get(symbol) >= orderShares) {
                    // We have enough inventory to fill the order.
                    invDict.put(symbol, invDict.get(symbol) - orderShares);
                } else {
                    // Not enough inventory, we need to purchase additional whole shares.
                    int deficit = orderShares - invDict.get(symbol);
                    int wholeSharesNeeded = (int) Math.ceil((double) deficit / 100);
                    // Purchase additional whole shares from the exchange.
                    invDict.put(symbol, invDict.get(symbol) + wholeSharesNeeded * 100);
                    invDict.put(symbol, invDict.get(symbol) - orderShares);
                }
            } else if (side.equals("S")) {
                // Customer sells shares to us; we add them to our inventory.
                invDict.put(symbol, invDict.get(symbol) + orderShares);
                invDict.put(symbol, invDict.get(symbol) % 100);
            }
        }

        List<List<String>> finalInventory = new ArrayList<>();
        List<String> symbols = new ArrayList<>(invDict.keySet());
        Collections.sort(symbols);
        for (String symbol : symbols) {
            finalInventory.add(Arrays.asList(symbol, String.valueOf(invDict.get(symbol))));
        }
        return finalInventory;
    }
}
