# Design Crypto Order Management System

| Field | Value |
| --- | --- |
| Company | Coinbase |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/coinbase/coding-questions/69a9055b4b133b6a8f3a609a/practice?questionId=69a905614b133b6a8f3a609c |

## Problem

A cryptocurrency trading platform receives a continuous stream of order events published to a message queue. Each event describes an update to a buy or sell order, either a brand-new order being placed, or a portion of an existing order being executed. Your task is to build the system that consumes these messages and reports the current status of any given order.

Each message is a comma-separated string with the format `"<orderId>, <operation>, <symbol>, <quantity>, <eventType>"`. The `eventType` field is either `"NEW"` (a new order has been placed for the given `quantity`) or `"FILLED"` (some units of an existing order have been executed).

An order transitions through the following statuses:
- `"NEW"`: The order has been placed, but no portion has been filled yet.
- `"IN_PROGRESS"`: At least one fill has been received, but the cumulative filled quantity is still less than the original order quantity.
- `"COMPLETED"`: The cumulative filled quantity equals the original quantity recorded at the time of the `"NEW"` event.

Implement the `OrderManagementSystem` class:
- `OrderManagementSystem()` Initializes the system with empty in-memory storage.

- `void consumeMessages(List<String> messages)` Processes a batch of order event messages in sequence. Each message updates the internal state of the corresponding order.

- `String getOrderStatus(String orderId)` Returns the current status string for the order identified by `orderId`. The returned value is one of `"NEW"`, `"IN_PROGRESS"`, or `"COMPLETED"`.

**Constraints:**
- 1 ≤ `messages.length` ≤ 10<sup>5</sup>
- `orderId` is a non-empty string
- 1 ≤ `quantity` ≤ 10<sup>6</sup>
- For any `orderId`, a `"NEW"` event is guaranteed to arrive before any `"FILLED"` events for that order.
- The cumulative filled quantity for any order will never exceed the original quantity from the `"NEW"` event.
- `getOrderStatus` is only called with `orderId` values that exist in the system (i.e., have been seen in at least one `"NEW"` event).

**Example**

> **Input:**
> ["OrderManagementSystem", "consumeMessages", "getOrderStatus", "getOrderStatus", "getOrderStatus", "getOrderStatus"]
> [[],
&nbsp;[["1234, BUY, BTC, 10, NEW",
&nbsp;&nbsp;&nbsp;"1234, BUY, BTC, 5, FILLED",
&nbsp;&nbsp;&nbsp;"1234, BUY, BTC, 3, FILLED",
&nbsp;&nbsp;&nbsp;"1234, BUY, BTC, 2, FILLED",
&nbsp;&nbsp;&nbsp;"5678, SELL, BTC, 20, NEW",
&nbsp;&nbsp;&nbsp;"5678, SELL, BTC, 10, FILLED",
&nbsp;&nbsp;&nbsp;"5678, SELL, BTC, 10, FILLED",
&nbsp;&nbsp;&nbsp;"0, BUY, BTC, 10, NEW",
&nbsp;&nbsp;&nbsp;"1111, BUY, BTC, 10, NEW",
&nbsp;&nbsp;&nbsp;"1111, BUY, BTC, 5, FILLED"]],
&nbsp;["1234"], ["5678"], ["0"], ["1111"]]
>
> **Output:**
> [null, null, "COMPLETED", "COMPLETED", "NEW", "IN_PROGRESS"]
>
> **Explanation:**
> - `OrderManagementSystem oms = new OrderManagementSystem();`
> - `oms.consumeMessages(messages);` // All 10 messages are processed in a single batch.
> - `oms.getOrderStatus("1234");` // Returns "COMPLETED". Order 1234: NEW(10), FILLED(5), FILLED(3), FILLED(2). Total filled = 10.
> - `oms.getOrderStatus("5678");` // Returns "COMPLETED". Order 5678: NEW(20), FILLED(10), FILLED(10). Total filled = 20.
> - `oms.getOrderStatus("0");` // Returns "NEW". Order 0: No fills received for this order.
> - `oms.getOrderStatus("1111");` // Returns "IN_PROGRESS". Order 1111: NEW(10) and FILLED(5). Only 5 of 10 units filled.

## 推荐算法

**按订单号分开保存原始数量与累计成交量**

一次成交只说明这次完成了多少，不能直接据此判断整单是否完成。消息保证先建单、总成交不超原量，因此对每单保留原量与累计量就能推导状态，无需另存一份可能过期的状态字段。

一批消息共 S 个字符，系统中有 n 笔订单。处理整批平均时间 O(S)，按固定长度订单号计，查询平均时间 O(1)，持久占用的内存空间 O(n)。

## 伪代码

```text
建立按订单号查询的原始数量表和累计成交量表
按收到的顺序逐条处理消息，从逗号分隔的字段中取出订单号、数量和事件类型
    NEW：登记原始数量，把该单累计成交量设为 0
    FILLED：给该单累计成交量加上本次成交数量
跨批保留两张表，查询时取出该单两种数量
    若累计量等于原量就返回 COMPLETED
    否则若累计量大于 0 就返回 IN_PROGRESS，仍为 0 则返回 NEW
```

## Solution

```java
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
```

## Signature

```java
public void consumeMessages(List<String> messages)
public String getOrderStatus(String orderId)
```

## Test cases

**Case 1**

```
# OrderManagementSystem
Expected: null
# consumeMessages
Input:    messages = ["1234, BUY, BTC, 10, NEW", "1234, BUY, BTC, 5, FILLED", "1234, BUY, BTC, 3, FILLED", "1234, BUY, BTC, 2, FILLED", "5678, SELL, BTC, 20, NEW", "5678, SELL, BTC, 10, FILLED", "5678, SELL, BTC, 10, FILLED", "0, BUY, BTC, 10, NEW", "1111, BUY, BTC, 10, NEW", "1111, BUY, BTC, 5, FILLED"]
Expected: null
# getOrderStatus
Input:    orderId = "1234"
Expected: "COMPLETED"
# getOrderStatus
Input:    orderId = "5678"
Expected: "COMPLETED"
# getOrderStatus
Input:    orderId = "0"
Expected: "NEW"
# getOrderStatus
Input:    orderId = "1111"
Expected: "IN_PROGRESS"
```

**Case 2**

```
# OrderManagementSystem
Expected: null
# consumeMessages
Input:    messages = ["100, BUY, ETH, 5, NEW", "100, BUY, ETH, 5, FILLED"]
Expected: null
# getOrderStatus
Input:    orderId = "100"
Expected: "COMPLETED"
```

**Case 3**

```
# OrderManagementSystem
Expected: null
# consumeMessages
Input:    messages = ["200, SELL, BTC, 50, NEW"]
Expected: null
# getOrderStatus
Input:    orderId = "200"
Expected: "NEW"
```

**Case 4**

```
# OrderManagementSystem
Expected: null
# consumeMessages
Input:    messages = ["300, BUY, BTC, 100, NEW", "300, BUY, BTC, 30, FILLED"]
Expected: null
# getOrderStatus
Input:    orderId = "300"
Expected: "IN_PROGRESS"
# consumeMessages
Input:    messages = ["300, BUY, BTC, 70, FILLED"]
Expected: null
# getOrderStatus
Input:    orderId = "300"
Expected: "COMPLETED"
```
