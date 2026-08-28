import java.util.*;
import java.math.*;

enum State {
    LIVE, PAUSED, COMPLETED, CANCELED
}

class Order {
    String id;
    String currency;
    int amount;
    long timestamp;
    String type;
    State state;

    public Order(String id, String currency, int amount, long timestamp, String type) {
        this.id = id;
        this.currency = currency;
        this.amount = amount;
        this.timestamp = timestamp;
        this.type = type;
        this.state = State.LIVE;
    }
}

class CryptoTradingSystem {
    private Map<State, Map<String, Order>> orderMap;

    public CryptoTradingSystem() {
        orderMap = new EnumMap<>(State.class);
        for (State state : State.values()) {
            orderMap.put(state, new HashMap<>());
        }
    }

    public String placeOrder(String id, String currency, int amount, int timestamp, String type) {
        if (findOrder(id) != null) {
            return "";
        }

        Order order = new Order(id, currency, amount, timestamp, type);
        orderMap.get(State.LIVE).put(id, order);
        return id;
    }

    public String pauseOrder(String id) {
        Order order = orderMap.get(State.LIVE).remove(id);
        if (order == null) {
            return "";
        }
        order.state = State.PAUSED;
        orderMap.get(State.PAUSED).put(id, order);
        return id;
    }

    public String resumeOrder(String id) {
        Order order = orderMap.get(State.PAUSED).remove(id);
        if (order == null) {
            return "";
        }
        order.state = State.LIVE;
        orderMap.get(State.LIVE).put(id, order);
        return id;
    }

    public String cancelOrder(String id) {
        State currentState = getOrderState(id);
        if (currentState == null || currentState == State.COMPLETED || currentState == State.CANCELED) {
            return "";
        }

        Order order = orderMap.get(currentState).remove(id);
        order.state = State.CANCELED;
        orderMap.get(State.CANCELED).put(id, order);
        return id;
    }

    public String completeOrder(String id) {
        Order order = orderMap.get(State.LIVE).remove(id);
        if (order == null) {
            return "";
        }
        order.state = State.COMPLETED;
        orderMap.get(State.COMPLETED).put(id, order);
        return id;
    }

    public List<String> displayLiveOrders() {
        List<Order> liveOrders = new ArrayList<>(orderMap.get(State.LIVE).values());
        liveOrders.sort(Comparator.comparingLong(o -> o.timestamp));
        List<String> orderIds = new ArrayList<>();
        for (Order order : liveOrders) {
            orderIds.add(order.id);
        }
        return orderIds;
    }

    private Order findOrder(String id) {
        for (Map<String, Order> orders : orderMap.values()) {
            if (orders.containsKey(id)) {
                return orders.get(id);
            }
        }
        return null;
    }

    private State getOrderState(String id) {
        for (State state : State.values()) {
            if (orderMap.get(state).containsKey(id)) {
                return state;
            }
        }
        return null;
    }
}
