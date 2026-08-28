import java.util.*;

class Item {
    String itemName;
    String seller;
    int price;
    String buyer;

    Item(String itemName, String seller, int price) {
        this.itemName = itemName;
        this.seller = seller;
        this.price = price;
        this.buyer = null;
    }

    Item(String itemName, String seller, int price, String buyer) {
        this.itemName = itemName;
        this.seller = seller;
        this.price = price;
        this.buyer = buyer;
    }
}

class BuyOrder {
    String buyerName;
    String itemName;
    int maxPrice;

    BuyOrder(String buyerName, String itemName, int maxPrice) {
        this.buyerName = buyerName;
        this.itemName = itemName;
        this.maxPrice = maxPrice;
    }
}

class TradingSystem {
    private final List<Item> items;
    // min-heap per itemName; lazily skip sold items during lookup
    private final Map<String, PriorityQueue<Item>> heapByName;

    public TradingSystem(String[][] items) {
        this.items = new ArrayList<>();
        if (items != null) {
            for (String[] row : items) {
                String buyer = (row.length > 3 && !row[3].isEmpty()) ? row[3] : null;
                this.items.add(new Item(row[0], row[1], Integer.parseInt(row[2]), buyer));
            }
        }
        this.heapByName = new HashMap<>();
        buildHeaps();
    }

    private void buildHeaps() {
        for (Item item : items) {
            if (item.buyer != null) {
                continue;
            }
            if (!heapByName.containsKey(item.itemName)) {
                heapByName.put(item.itemName, new PriorityQueue<>(Comparator.comparingInt((Item i) -> i.price)));
            }
            heapByName.get(item.itemName).offer(item);
        }
    }

    public List<String> processBuyOrders(String[][] buyOrders) {
        List<String> result = new ArrayList<>();

        if (buyOrders == null) {
            return result;
        }

        for (String[] row : buyOrders) {
            String buyerName = row[0];
            String itemName = row[1];
            int maxPrice = Integer.parseInt(row[2]);

            PriorityQueue<Item> heap = heapByName.get(itemName);
            if (heap == null) {
                continue;
            }

            // lazy deletion: discard items that have already been sold
            while (!heap.isEmpty() && heap.peek().buyer != null) {
                heap.poll();
            }

            if (heap.isEmpty() || heap.peek().price > maxPrice) {
                continue;
            }

            Item cheapest = heap.poll();
            cheapest.buyer = buyerName;
            result.add(itemName + ":" + cheapest.price);
        }

        return result;
    }

    public String[][] getAllItems() {
        String[][] result = new String[items.size()][4];
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            result[i][0] = item.itemName;
            result[i][1] = item.seller;
            result[i][2] = String.valueOf(item.price);
            result[i][3] = item.buyer != null ? item.buyer : "";
        }
        return result;
    }
}
