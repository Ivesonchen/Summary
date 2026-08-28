import java.util.*;
import java.math.*;

class CryptoMarket {
    PriorityQueue<Integer> buyOrdersHeap;
    PriorityQueue<Integer> sellOrdersHeap;

    public CryptoMarket(int[] buyOrders, int[] sellOrders) {
        buyOrdersHeap = new PriorityQueue<>(Collections.reverseOrder()); // max heap
        sellOrdersHeap = new PriorityQueue<>(); // min heap

        for (int orderPrice : buyOrders) {
            buyOrdersHeap.offer(orderPrice);
        }
        for (int orderPrice : sellOrders) {
            sellOrdersHeap.offer(orderPrice);
        }

    }


    public double addOrder(int price, String orderType) {
        if (orderType.equals("sell")) {
            sellOrdersHeap.offer(price);
        } else if (orderType.equals("buy")) {
            buyOrdersHeap.offer(price);
        }

        //check match is present
        if (buyOrdersHeap.size() > 0 && sellOrdersHeap.size() > 0) {
            if (buyOrdersHeap.peek() >= sellOrdersHeap.peek()) {
                // transaction happened
                int sellPrice = sellOrdersHeap.poll();
                int buyPrice = buyOrdersHeap.poll();
                return (sellPrice + buyPrice) / 2.0;
            }
        }
        return -1;
    }
}
