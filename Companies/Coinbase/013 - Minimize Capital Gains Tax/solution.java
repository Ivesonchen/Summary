import java.util.*;
import java.math.*;

class transaction {
    int amount;
    double price;

    transaction(int amount, double price) {
        this.amount = amount;
        this.price = price;
    }
}

public class Solution {
    public double calculateMinimalTax(List<List<String>> transactions) {
        // Priority queue to store buy transactions sorted by price descending
        PriorityQueue<transaction> buyHeap = new PriorityQueue<>(
                (a, b) -> Double.compare(b.price, a.price)
        );
        double totalTax = 0.0;

        for (List<String> record : transactions) {
            String type = record.get(1);
            int amount = Integer.parseInt(record.get(2));
            double price = Double.parseDouble(record.get(3));

            if (type.equals("buy")) {
                buyHeap.offer(new transaction(amount, price));
            } else {
                int remaining = amount;
                while (remaining > 0 && !buyHeap.isEmpty()) {
                    transaction topBuy = buyHeap.poll();
                    int sellAmount = Math.min(remaining, topBuy.amount);
                    double profit = (price - topBuy.price) * sellAmount;

                    if (profit > 0) {
                        totalTax += 0.1 * profit;
                    }

                    topBuy.amount -= sellAmount;
                    remaining -= sellAmount;
                    if (topBuy.amount > 0) {
                        buyHeap.offer(topBuy);
                    }
                }
            }
        }

        return totalTax;
    }
}
