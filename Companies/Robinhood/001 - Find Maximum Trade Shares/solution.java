import java.util.*;
import java.math.*;

class Solution {
    public int findMaxTradeShares(List<List<String>> orders) {
        PriorityQueue<int[]> buyMaxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        PriorityQueue<int[]> sellMinHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        int executedShares = 0;
        
        for (List<String> order : orders) {
            int price = Integer.parseInt(order.get(0));
            int shares = Integer.parseInt(order.get(1));
            int initShares = shares;
            String orderType = order.get(2);
            
            if (orderType.equals("buy")) {
                while (shares > 0 && !sellMinHeap.isEmpty()) {
                    int[] sellOrder = sellMinHeap.peek();
                    int minSellPrice = sellOrder[0];
                    int minSellShares = sellOrder[1];
                    
                    if (minSellPrice <= price) {
                        // Check if the sell shares less than or equal to price
                        sellMinHeap.poll();
                        if (shares < minSellShares) {
                            // Execute all shares and re push remainders into sellMinHeap
                            sellMinHeap.offer(new int[]{minSellPrice, minSellShares - shares});
                            shares = 0;
                        } else {
                            // Execute minSellShares
                            shares -= minSellShares;
                        }
                    } else {
                        break;
                    }
                }
                if (shares > 0) {
                    buyMaxHeap.offer(new int[]{price, shares});
                }
            } else {
                while (shares > 0 && !buyMaxHeap.isEmpty()) {
                    int[] buyOrder = buyMaxHeap.peek();
                    int maxBuyPrice = buyOrder[0];
                    int maxBuyShares = buyOrder[1];
                    
                    if (maxBuyPrice >= price) {
                        // Check if the buy shares greater than or equal to price
                        buyMaxHeap.poll();
                        if (shares < maxBuyShares) {
                            // Execute all shares and re push remainders into buyMaxHeap
                            buyMaxHeap.offer(new int[]{maxBuyPrice, maxBuyShares - shares});
                            shares = 0;
                        } else {
                            // Execute maxBuyShares
                            shares -= maxBuyShares;
                        }
                    } else {
                        break;
                    }
                }
                if (shares > 0) {
                    sellMinHeap.offer(new int[]{price, shares});
                }
            }
            executedShares += (initShares - shares);
        }
        return executedShares;
    }
}
