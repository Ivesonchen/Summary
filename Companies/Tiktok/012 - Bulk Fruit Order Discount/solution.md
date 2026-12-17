# Bulk Fruit Order Discount

| Field | Value |
| --- | --- |
| Company | Tiktok |
| Difficulty | HARD |
| Topics | HASH_TABLE, DYNAMIC_PROGRAMMING |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/tiktok/coding-questions/685c5fa78515b8a3b59d19f8/practice?questionId=685c61e88515b8a3b59d19f9 |

## Problem

An online grocery store wants to reward customers who place multiple orders of the same fruit within a short timeframe by offering bulk discounts. The store records each individual fruit order as an array of strings:`[fruit_name, quantity, timestamp]`

- `fruit_name` is the name of the item (e.g. `"apple"`).
- `quantity` is the number of units ordered.
- `timestamp` is the timestamp of purchase in **milliseconds since epoch**.

Whenever a customer places **two or more orders of the same fruit within 10 minutes (600,000 ms)** of each other, those orders are combined into a single **purchase group** and are eligible for tiered pricing.

Pricing tiers are provided as another list of string arrays: `[fruit_name, tier_quantity, tier_price]`

- `tier_quantity` is the number of units covered by this tier.
- `tier_price` is the total price in **dollars** for exactly `tier_quantity` units.

For example, an apple might have:

```java
["apple", "1", "3"]    // 1 apple = $3
["apple", "3", "7"]    // 3 apples = $7
["apple", "5", "10"]   // 5 apples = $10
```

Your task is to compute the **minimum** total cost of all orders. You may use any tier multiple times. Leftover units that don't fill a larger tier are billed at the 1-unit tier price.

**Constraints:**

- `$$1$$` ≤ `orders.length` ≤ `$$10⁵$$`
- `$$1$$` ≤ `quantity, tier_quantity`
- `$$0$$` ≤ `timestamp` < `$$10¹³$$`

**Example 1:**

> **Input:** orders = [["apple","1","0"],["apple","2","300000"],["orange","3","0"],["orange","2","400000"]], pricingTiers = [["apple","1","3"],["apple","3","7"],["apple","5","10"],["orange","1","2"],["orange","2","3"],["orange","4","5"]]
> **Output:** 14
> **Explanation:**
>
> * **Apple group**: Orders at 0 ms and 300,000 ms fall within 10 minutes. So the quantity = 1 + 2 = 3.
>   Best pricing tier for 3 units is \$7.
> * **Orange group**: Quantity = 3 + 2 = 5. Best pricing is one 4-unit tier (\$5) + one 1-unit tier (\$2) = \$7.
> * **Total cost** = \$7 (apple) + \$7 (orange) = \$14.

**Example 2:**

> **Input:** orders = ["apple","3","0"],["apple","2","100000"]], pricingTiers = [["apple","1","3"],["apple","3","7"],["apple","5","10"]]
> **Output:** 10

**Example 3:**

> **Input:** orders = [["orange","7","0"]], pricingTiers = [["orange","1","2"]]
> **Output:** 14

## 推荐算法

**按水果和相邻时间分组，用完全背包求恰好买够的最低价**

按测试 8 的口径，同种水果相邻两单间隔不超过十分钟就能接成一组，首尾可超过十分钟。档位可以复用，最大包装不一定最省。枚举最后一包，从恰好买够剩余数量的最优费用转移。

订单数 n，档位总数 t，水果 f 的档位数为 t_f，最大组量为 Q_f。时间上界 O(n log(n + 1) + t + Σ Q_f t_f)，空间 O(n + t + max Q_f)。假定组量可建表、总价可用 int 表示。

## 伪代码

```text
按水果分别收集价格档位和订单，用长整数保存毫秒时间
对每种有报价的水果，将订单按时间升序排列
    若本单与上一单相差不超过 600000 毫秒就累加数量，否则另开一组
    收好最后一组，取最大组量 Q
    若只有单件价，直接把各组数量乘单价计入总额
    否则令费用表第 0 项为 0，其余为无穷大
        对数量 i 从 1 到 Q，枚举每个件数 q 不超过 i 的档位
        若 i − q 可达，尝试用其费用加本档总价更新费用表第 i 项的最小值
        按各组实际数量查表，把费用累加到总额
返回所有水果的总额，空订单返回 0
```

## Solution

```java
import java.util.*;

class Solution {
    private record Order(long time, int quantity) {}
    private record Tier(int quantity, int price) {}

    public int computeTotalPrice(String[][] orders, String[][] pricingTiers) {
        Map<String, List<Tier>> rates = new HashMap<>();
        Map<String, List<Order>> byFruit = new HashMap<>();
        for (String[] row : pricingTiers) {
            rates.computeIfAbsent(row[0], k -> new ArrayList<>())
                 .add(new Tier(Integer.parseInt(row[1]), Integer.parseInt(row[2])));
        }
        for (String[] row : orders) {
            byFruit.computeIfAbsent(row[0], k -> new ArrayList<>())
                   .add(new Order(Long.parseLong(row[2]), Integer.parseInt(row[1])));
        }
        long total = 0;
        for (var entry : byFruit.entrySet()) {
            List<Tier> tiers = rates.get(entry.getKey());
            if (tiers == null) continue;
            List<Order> list = entry.getValue();
            list.sort(Comparator.comparingLong(Order::time));
            List<Integer> groups = new ArrayList<>();
            long previous = list.get(0).time();
            int quantity = 0;
            for (Order order : list) {
                if (order.time() - previous > 600_000L) {
                    groups.add(quantity);
                    quantity = 0;
                }
                quantity = Math.addExact(quantity, order.quantity());
                previous = order.time();
            }
            groups.add(quantity);
            if (tiers.size() == 1 && tiers.get(0).quantity() == 1) {
                for (int size : groups) total += (long) size * tiers.get(0).price();
                continue;
            }
            long[] dp = new long[Collections.max(groups) + 1];
            Arrays.fill(dp, Long.MAX_VALUE);
            dp[0] = 0;
            for (int i = 1; i < dp.length; i++) {
                for (Tier tier : tiers) {
                    int rest = i - tier.quantity();
                    if (rest >= 0 && dp[rest] != Long.MAX_VALUE) {
                        dp[i] = Math.min(dp[i], dp[rest] + tier.price());
                    }
                }
            }
            for (int size : groups) total += dp[size];
        }
        return Math.toIntExact(total);
    }
}
```

## Signature

```java
public int computeTotalPrice(String[][] orders, String[][] pricingTiers)
```

## Test cases

**Case 1**

```
Input:    orders = [["apple", "1", "0"], ["apple", "2", "300000"], ["orange", "3", "0"], ["orange", "2", "400000"]]
Input:    pricingTiers = [["apple", "1", "3"], ["apple", "3", "7"], ["apple", "5", "10"], ["orange", "1", "2"], ["orange", "2", "3"], ["orange", "4", "5"]]
Expected: 14
```

**Case 2**

```
Input:    orders = [["apple", "3", "0"], ["apple", "2", "100000"]]
Input:    pricingTiers = [["apple", "1", "3"], ["apple", "3", "7"], ["apple", "5", "10"]]
Expected: 10
```

**Case 3**

```
Input:    orders = [["orange", "7", "0"]]
Input:    pricingTiers = [["orange", "1", "2"]]
Expected: 14
```

**Case 4**

```
Input:    orders = [["apple", "2", "0"], ["apple", "3", "200000"], ["apple", "1", "800000"]]
Input:    pricingTiers = [["apple", "1", "4"], ["apple", "2", "7"], ["apple", "5", "15"]]
Expected: 19
```

**Case 5**

```
Input:    orders = [["apple", "1", "0"], ["apple", "1", "599999"], ["apple", "1", "1200000"], ["banana", "7", "0"], ["orange", "2", "500000"], ["orange", "1", "1100000"]]
Input:    pricingTiers = [["apple", "1", "4"], ["apple", "3", "10"], ["banana", "1", "4"], ["banana", "5", "15"], ["banana", "10", "25"], ["orange", "1", "5"], ["orange", "3", "12"]]
Expected: 47
```

**Case 6**

```
Input:    orders = []
Input:    pricingTiers = [["apple", "1", "3"]]
Expected: 0
```

**Case 7**

```
Input:    orders = [["apple", "100", "0"]]
Input:    pricingTiers = [["apple", "1", "5"]]
Expected: 500
```

**Case 8**

```
Input:    orders = [["apple", "1", "0"], ["apple", "10", "500000"], ["apple", "100", "600001"]]
Input:    pricingTiers = [["apple", "1", "50"], ["apple", "11", "10"], ["apple", "110", "1"]]
Expected: 51
```
