# Design Crypto Trading System

| Field | Value |
| --- | --- |
| Company | Coinbase |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, DESIGN |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/coinbase/coding-questions/678ede8e3d1b82777aa24f9b/practice?questionId=678f1bf5f0089e5ca02db266 |

## Problem

Design a crypto trading system to manage cryptocurrency orders, supporting operations such as placing, pausing, resuming, canceling, and displaying live orders. Each order includes the following attributes:
- **ID**: The current order ID.
- **Currency**: The cryptocurrency being traded.
- **Amount**: The amount of cryptocurrency in the order.
- **Timestamp**: The time the order was placed.
- **Order Type**: Either `buy` or `sell`.
- **State**: One of `live`, `paused`, `completed`, or `canceled`.

Implement the`CryptoTradingSystem` class:
- `CryptoTradingSystem()` Initialize the trading system.
- `String placeOrder(String id, String currency, int amount, int timestamp, String type)` Place a new order with `live` status. Returns the order ID if successful, otherwise an empty string.
- `String pauseOrder(String id)` Pause an `live` order. Returns the order ID if successful, otherwise an empty string.
- `String resumeOrder(String id)` Resume a `paused` order. Returns the order ID if successful, otherwise an empty string.
- `String cancelOrder(String id)` Cancel an existing order that is either `live` or `paused`. Returns the order ID if successful, otherwise an empty string.
- `String completeOrder(String id)` Complete an `live` order.  Returns the order ID if successful, otherwise an empty string.
- `List<String> displayLiveOrders()` Display all `live` orders, sorted by ascending timestamp.

**Constraints:**
- Order IDs are unique strings.
- The system should handle multiple orders efficiently.
- Operations should maintain the correct state transitions for each order.

**Example:**
> **Input:**
["CryptoTradingSystem","placeOrder","placeOrder","placeOrder","pauseOrder","displayLiveOrders","resumeOrder","resumeOrder","cancelOrder","completeOrder","completeOrder","displayLiveOrders"]
>
>[[],["order-1","BTC",100,1,"buy"],["order-2","ETH",50,2,"sell"],["order-3","BNB",30,3,"buy"],["order-1"],[],["order-1"],["order-2"],["order-2"],["order-3"],["order-3"],[]]
**Output:**
[null,"order-1","order-2","order-3","order-1",["order-2","order-3"],"order-1","", "order-2","order-3","",["order-1"]]
>**Explanation:**
> - `CryptoTradingSystem system = new CryptoTradingSystem()`
> - `system.placeOrder("order-1","BTC",100,1,"buy");` // Return "order-1".
> - `system.placeOrder("order-2","ETH",50,2,"sell");` // Return "order-2".
> - `system.placeOrder("order-3","BNB",30,3,"buy");` // Return "order-3".
> - `system.pauseOrder("order-1");` // Return "order-1".
> - `system.displayLiveOrders();` // Return ["order-2","order-3"] as "order-1" is paused.
> - `system.resumeOrder("order-1");` // Return "order-1".
> - `system.resumeOrder("order-2");` // Return ""  as "order-2" is not paused.
> - `system.cancelOrder("order-2");` // Return "order-2".
> - `system.completeOrder("order-3")` // Return "order-3".
> - `system.completeOrder("order-3")` // Return ""  as "order-3" was completed before.
> - `system.displayLiveOrders()`// Return ["order-1"] as "order-1" is the only live order ("order-2" is canceled and "order-3" is completed).

## 推荐算法

**用四张按编号索引的表表示订单状态**

一笔订单只在一张状态表中。只有从允许的起始状态才能移走订单，更新状态后再放进目标表。保留已完成和已取消的订单，既能阻止再次操作，也能防止重复使用编号。

设共 n 笔订单，其中 k 笔处于活动状态。状态数固定，下单和单次状态变更平均时间 O(1)，展示时间 O(1 + k log(k + 1))，存储空间 O(n)，展示另用 O(k) 空间。

## 伪代码

```text
为活动、暂停、已完成、已取消分别建一张编号表
下单时在四张表里查重，若是新编号就创建活动订单
暂停只允许活动转暂停，恢复只允许暂停转活动
完成只允许活动转已完成，取消允许活动或暂停转已取消
    若允许变更，从原表取出订单，修改状态并放入目标表
    下单或变更成功返回编号，重复编号、订单不存在或状态不符返回空字符串
展示时只复制活动订单，按原下单时间升序排序，返回编号列表
```

## Solution

```java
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
```

## Signature

```java
public String placeOrder(String id, String currency, int amount, int timestamp, String type)
public String pauseOrder(String id)
public String resumeOrder(String id)
public String cancelOrder(String id)
public String completeOrder(String id)
public List<String> displayLiveOrders()
```

## Test cases

**Case 1**

```
# CryptoTradingSystem
Expected: null
# placeOrder
Input:    id = "order-1"
Input:    currency = "BTC"
Input:    amount = 100
Input:    timestamp = 1
Input:    type = "buy"
Expected: "order-1"
# placeOrder
Input:    id = "order-2"
Input:    currency = "ETH"
Input:    amount = 50
Input:    timestamp = 2
Input:    type = "sell"
Expected: "order-2"
# placeOrder
Input:    id = "order-3"
Input:    currency = "BNB"
Input:    amount = 30
Input:    timestamp = 3
Input:    type = "buy"
Expected: "order-3"
# pauseOrder
Input:    id = "order-1"
Expected: "order-1"
# displayLiveOrders
Expected: ["order-2", "order-3"]
# resumeOrder
Input:    id = "order-1"
Expected: "order-1"
# resumeOrder
Input:    id = "order-2"
Expected: ""
# cancelOrder
Input:    id = "order-2"
Expected: "order-2"
# completeOrder
Input:    id = "order-3"
Expected: "order-3"
# completeOrder
Input:    id = "order-3"
Expected: ""
# displayLiveOrders
Expected: ["order-1"]
```

**Case 2**

```
# CryptoTradingSystem
Expected: null
# placeOrder
Input:    id = "order-1"
Input:    currency = "BTC"
Input:    amount = 200
Input:    timestamp = 1
Input:    type = "buy"
Expected: "order-1"
# placeOrder
Input:    id = "order-2"
Input:    currency = "ETH"
Input:    amount = 100
Input:    timestamp = 2
Input:    type = "sell"
Expected: "order-2"
# placeOrder
Input:    id = "order-3"
Input:    currency = "BTC"
Input:    amount = 100
Input:    timestamp = 3
Input:    type = "buy"
Expected: "order-3"
# displayLiveOrders
Expected: ["order-1", "order-2", "order-3"]
# completeOrder
Input:    id = "order-2"
Expected: "order-2"
# pauseOrder
Input:    id = "order-1"
Expected: "order-1"
# cancelOrder
Input:    id = "order-1"
Expected: "order-1"
# placeOrder
Input:    id = "order-4"
Input:    currency = "DOGE"
Input:    amount = 100
Input:    timestamp = 4
Input:    type = "buy"
Expected: "order-4"
# pauseOrder
Input:    id = "order-3"
Expected: "order-3"
# displayLiveOrders
Expected: ["order-4"]
# resumeOrder
Input:    id = "order-3"
Expected: "order-3"
# displayLiveOrders
Expected: ["order-3", "order-4"]
```

**Case 3**

```
# CryptoTradingSystem
Expected: null
# placeOrder
Input:    id = "order-1"
Input:    currency = "DOGE"
Input:    amount = 500
Input:    timestamp = 1
Input:    type = "buy"
Expected: "order-1"
# placeOrder
Input:    id = "order-2"
Input:    currency = "SHIB"
Input:    amount = 1000
Input:    timestamp = 2
Input:    type = "sell"
Expected: "order-2"
# placeOrder
Input:    id = "order-2"
Input:    currency = "BTC"
Input:    amount = 100
Input:    timestamp = 3
Input:    type = "sell"
Expected: ""
# pauseOrder
Input:    id = "order-1"
Expected: "order-1"
# displayLiveOrders
Expected: ["order-2"]
# resumeOrder
Input:    id = "order-1"
Expected: "order-1"
# displayLiveOrders
Expected: ["order-1", "order-2"]
# completeOrder
Input:    id = "order-2"
Expected: "order-2"
# displayLiveOrders
Expected: ["order-1"]
```
