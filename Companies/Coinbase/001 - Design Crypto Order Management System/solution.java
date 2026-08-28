import java.util.*;

class OrderManagementSystem {
    private final Map<String, Integer> totalQty;
    private final Map<String, Integer> filledQty;

    public OrderManagementSystem() {
        this.totalQty = new HashMap<>();
        this.filledQty = new HashMap<>();
    }

    public void consumeMessages(List<String> messages) {
        for (String message : messages) {
            processMessage(message);
        }
    }

    private void processMessage(String message) {
        String[] parts = message.split(",");
        String orderId = parts[0].trim();
        int qty = Integer.parseInt(parts[3].trim());
        String eventType = parts[4].trim();

        if (eventType.equals("NEW")) {
            totalQty.put(orderId, qty);
            filledQty.put(orderId, 0);
        } else if (eventType.equals("FILLED")) {
            int currentFilled = filledQty.get(orderId);
            filledQty.put(orderId, currentFilled + qty);
        }
    }

    public String getOrderStatus(String orderId) {
        int total = totalQty.get(orderId);
        int filled = filledQty.get(orderId);

        if (filled == total) {
            return "COMPLETED";
        } else if (filled > 0) {
            return "IN_PROGRESS";
        } else {
            return "NEW";
        }
    }
}
