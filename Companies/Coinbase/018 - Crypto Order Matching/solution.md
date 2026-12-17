# Crypto Order Matching

| Field | Value |
| --- | --- |
| Company | Coinbase |
| Difficulty | EASY |
| Topics | HEAP, GREEDY |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/coinbase/coding-questions/678ebcaa3d1b82777aa24f99/practice?questionId=678ec4943d1b82777aa24f9a |

## Problem

You are managing a cryptocurrency trading platform for buying and selling Bitcoin (BTC) and are provided with initial lists of buy and sell order prices.

- A **buy order** indicates the maximum price a buyer is willing to pay. If there are multiple sell orders below the buy order price, the system will match the **lowest sell order** to minimize cost.

- A **sell order** indicates the minimum price a seller is willing to accept. If there are multiple buy orders above the sell order price, the system will match the **highest buy order** to maximize the benefits.

A transaction occurs when the **highest buy price** is greater than or equal to the **lowest sell price**. The transaction is executed at the **midpoint price** between the matched buy and sell orders. Initially, no pending transactions exist in the market.

Implement the `CryptoMarket` class:

- `CryptoMarket(int[] buyOrders, int[] sellOrders)`: Initializes the market with initial buy and sell orders.
- `double addOrder(int price, String orderType)`: Adds a new order to the market. `orderType` is either "buy" or "sell". If a transaction occurs after adding the order, return the fulfilled price. Otherwise, return -1.

**Constraints:**
- 1 <= `buyOrders.length`, `sellOrders.length` <= `$$10^5$$`
- 1 <= `price` <= `$$10^9$$`
- `orderType` is either "buy" or "sell"

**Example 1:**
> **Input:**
> ["CryptoMarket", "addOrder", "addOrder", "addOrder", "addOrder"]
> [[[100, 100, 98, 99, 97], [109, 110, 110, 114, 115, 119]], [200, "buy"], [105, "buy"], [100, "sell"], [130, "sell"]]
>
> **Output:**
> [null, 154.5, -1.0, 102.5, -1.0]
>
> **Explanation:**
> - `CryptoMarket market = new CryptoMarket(buyOrders, sellOrders);`
> - `market.addOrder(200, "buy");` // Return 154.5. For a buy order at price 200, the lowest available sell order price is 109, so transaction occurs at (200 + 109) / 2 = 154.5
> - `market.addOrder(105, "buy");` // Return -1.0. No transaction occurs as no sell order price is lower than the 105.
> - `market.addOrder(100, "sell");` // Return 102.5. Transaction occurs at (105 + 100) / 2 = 102.5
> - `market.addOrder(130, "sell");` // Return -1.0.

**Example 2:**
> **Input:**
> ["CryptoMarket", "addOrder", "addOrder", "addOrder", "addOrder"]
> [[[50, 24, 17, 38], [77, 67, 89, 99]], [25, "sell"], [40, "sell"], [50, "buy"], [100, "buy"]]
>
> **Output:**
> [null, 37.5, -1.0, 45.0, 83.5]

**Example 3:**
> **Input:**
> ["CryptoMarket", "addOrder", "addOrder", "addOrder", "addOrder", "addOrder", "addOrder", "addOrder"]
> [[[10, 20, 50, 40, 50], [60, 60, 80, 100]], [200, "sell"], [50, "buy"], [60, "buy"], [50, "sell"], [50, "sell"], [50, "sell"], [50, "sell"]]
>
> **Output:**
> [null, -1.0, -1.0, 60.0, 50.0, 50.0, 50.0, -1.0]

## 推荐算法

**买单用大根堆，卖单用小根堆**

最高买价还低于最低卖价时，任何一对都无法成交。反之，两个堆顶就是对双方最有利的报价。初始挂单互不匹配，每次只加一笔，所以最多新增一对成交。

设初始共 n 笔挂单，当前共 m 笔，挂单数峰值为 M。逐笔建堆时间 O(n log(n + 1))，新增并尝试撮合的摊还时间 O(log(m + 2))，两堆空间 O(M)。

## 伪代码

```text
把初始买价逐个放入大根堆，把初始卖价逐个放入小根堆
收到新订单时，按买卖方向放入对应的堆
    若任一堆为空，返回 -1，保留挂单
    若最高买价低于最低卖价，也返回 -1
    否则各弹出一笔，返回两者之和除以 2.0，保留半个价格单位
```

## Solution

```java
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
```

## Signature

```java
public double addOrder(int price, String orderType)
```

## Test cases

**Case 1**

```
# CryptoMarket
Input:    arg0 = [100, 100, 98, 99, 97]
Input:    arg1 = [109, 110, 110, 114, 115, 119]
Expected: null
# addOrder
Input:    price = 200
Input:    orderType = "buy"
Expected: 154.5
# addOrder
Input:    price = 105
Input:    orderType = "buy"
Expected: -1
# addOrder
Input:    price = 100
Input:    orderType = "sell"
Expected: 102.5
# addOrder
Input:    price = 130
Input:    orderType = "sell"
Expected: -1
```

**Case 2**

```
# CryptoMarket
Input:    arg0 = [50, 24, 17, 38]
Input:    arg1 = [77, 67, 89, 99]
Expected: null
# addOrder
Input:    price = 25
Input:    orderType = "sell"
Expected: 37.5
# addOrder
Input:    price = 40
Input:    orderType = "sell"
Expected: -1
# addOrder
Input:    price = 50
Input:    orderType = "buy"
Expected: 45
# addOrder
Input:    price = 100
Input:    orderType = "buy"
Expected: 83.5
```

**Case 3**

```
# CryptoMarket
Input:    arg0 = [10, 20, 50, 40, 50]
Input:    arg1 = [60, 60, 80, 100]
Expected: null
# addOrder
Input:    price = 200
Input:    orderType = "sell"
Expected: -1
# addOrder
Input:    price = 50
Input:    orderType = "buy"
Expected: -1
# addOrder
Input:    price = 60
Input:    orderType = "buy"
Expected: 60
# addOrder
Input:    price = 50
Input:    orderType = "sell"
Expected: 50
# addOrder
Input:    price = 50
Input:    orderType = "sell"
Expected: 50
# addOrder
Input:    price = 50
Input:    orderType = "sell"
Expected: 50
# addOrder
Input:    price = 50
Input:    orderType = "sell"
Expected: -1
```

**Case 4**

```
# CryptoMarket
Input:    arg0 = []
Input:    arg1 = []
Expected: null
# addOrder
Input:    price = 10
Input:    orderType = "sell"
Expected: -1
# addOrder
Input:    price = 20
Input:    orderType = "buy"
Expected: 15
# addOrder
Input:    price = 30
Input:    orderType = "sell"
Expected: -1
# addOrder
Input:    price = 40
Input:    orderType = "buy"
Expected: 35
```
