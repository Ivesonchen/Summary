# Find Maximum Trade Shares

| Field | Value |
| --- | --- |
| Company | Robinhood |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | SCREENING, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/robinhood/coding-questions/67e4c55150b60b77022f3867/practice?questionId=67e8af3a7131f7c901ffd7a1 |

## Problem

You are given a list of order records for a single stock. Each record is a list containing the limit price (a number), quantity (number of shares), and order type (either `"buy"` or `"sell"`).

Your task is to calculate the total number of shares traded based on the following rules:

-  A **buy** order can be matched with a **sell** order if the sell price is **less than or equal to** the buy price.
-  A **sell** order can be matched with a **buy** order if the buy price is **greater than or equal to** the sell price.
-  If no matching order exists, the order is stored until a matching counter-order arrives.
-  Orders must be matched at the **best possible price**:
   - Buy orders match with the **lowest** sell price available.
   - Sell orders match with the **highest** buy price available.
-  Orders may be **partially filled** if the available quantity is less than the order's quantity.

Return the total number of shares successfully traded.

**Example 1:**

> **Input:** orders = [["150", "5", "buy"],["190", "1", "sell"],["200", "1", "sell"],["100", "9", "buy"],["140", "8", "sell"],["210", "4", "buy"]]
> **Output:** 9
> **Explanation:** There's no trade in the first four orders. Trading begins with the fifth order, a sell at 140 for 8 shares, which matches a stored buy order at 150, executing 5 shares. The sixth order, a buy at 210 for 4 shares, then triggers trading by matching the remaining 3 shares from the sell at 140 and 1 share from the sell at 190. In total, 5 + 4 = 9 shares are traded.

**Example 2:**

> **Input:** orders = [["100","10","buy"],["105","5","buy"],["110","8","buy"]]
> **Output:** 0

**Example 3:**
> **Input:** orders = [["120","10","buy"],["115","5","sell"],["110","3","sell"]]
> **Output:** 8

## 推荐算法

**用最高买价堆和最低卖价堆按到达顺序撮合**

新买单先看最低卖价，连这个价都太高时，所有卖单都无法成交。新卖单对最高买价做对称判断。每次撮合至少耗尽一笔订单，只把成交股数记一次。限价按十进制数比较，假定累计成交股数能由返回类型 int 表示。

设有 n 笔订单，按定长报价和股数计。总撮合次数不超过 n，时间 O(n log n)，两堆合计空间 O(n)。

## 伪代码

```text
建立买单最高价优先、卖单最低价优先的两个堆，总成交量置零
按到达顺序读取新单，选出对方的堆
    当新单仍有余量且对方有挂单时，查看对方最优价
        若买价低于卖价就停止撮合，价格相等也可以成交
        取双方剩余股数的较小值作为成交量，加进总量并从双方扣除
        对方订单耗尽就出堆，否则保留原价和剩余股数
    新单若还有余量，按原价放入己方堆
返回总成交股数
```

## Solution

```java
import java.math.BigDecimal;
import java.util.*;

class Solution {
    private static class Order {
        final BigDecimal price;
        long shares;

        Order(String price, String shares) {
            this.price = new BigDecimal(price);
            this.shares = Long.parseLong(shares);
        }
    }

    public int findMaxTradeShares(List<List<String>> orders) {
        Comparator<Order> byPrice = Comparator.comparing(o -> o.price);
        PriorityQueue<Order> buys = new PriorityQueue<>(byPrice.reversed());
        PriorityQueue<Order> sells = new PriorityQueue<>(byPrice);
        long executed = 0;
        for (List<String> row : orders) {
            Order incoming = new Order(row.get(0), row.get(1));
            boolean buy = row.get(2).equals("buy");
            PriorityQueue<Order> opposite = buy ? sells : buys;
            while (incoming.shares > 0 && !opposite.isEmpty()) {
                Order best = opposite.peek();
                int cmp = incoming.price.compareTo(best.price);
                if (buy ? cmp < 0 : cmp > 0) {
                    break;
                }
                long amount = Math.min(best.shares, incoming.shares);
                executed += amount;
                incoming.shares -= amount;
                best.shares -= amount;
                if (best.shares == 0) {
                    opposite.poll();
                }
            }
            if (incoming.shares > 0) {
                (buy ? buys : sells).offer(incoming);
            }
        }
        return Math.toIntExact(executed);
    }
}
```

## Signature

```java
public int findMaxTradeShares(List<List<String>> orders)
```

## Test cases

**Case 1**

```
Input:    orders = [["150", "5", "buy"], ["190", "1", "sell"], ["200", "1", "sell"], ["100", "9", "buy"], ["140", "8", "sell"], ["210", "4", "buy"]]
Expected: 9
```

**Case 2**

```
Input:    orders = [["100", "10", "buy"], ["105", "5", "buy"], ["110", "8", "buy"]]
Expected: 0
```

**Case 3**

```
Input:    orders = [["120", "10", "buy"], ["115", "5", "sell"], ["110", "3", "sell"]]
Expected: 8
```

**Case 4**

```
Input:    orders = [["100", "5", "buy"], ["95", "10", "sell"], ["105", "8", "buy"], ["90", "4", "sell"]]
Expected: 13
```

**Case 5**

```
Input:    orders = [["200", "4", "sell"], ["195", "3", "sell"], ["210", "5", "buy"], ["205", "6", "buy"], ["190", "5", "sell"], ["180", "2", "sell"], ["210", "1", "buy"]]
Expected: 12
```
