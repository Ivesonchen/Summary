# Minimize Capital Gains Tax

| Field | Value |
| --- | --- |
| Company | Coinbase |
| Difficulty | MEDIUM |
| Topics | HEAP, GREEDY |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/coinbase/coding-questions/679698ffb10bc587828f27ad/practice?questionId=6796992ab10bc587828f27ae |

## Problem

Given a list of stock transactions ordered by timestamp. Each transaction is either a `"buy"` or a `"sell"` and is represented as a list of strings in the format of: `[<timestamp>, <type>, <amount>, <price>]`. Each sell transaction incurs a 10% tax on the **profit** earned. If no profit is made, the tax is zero.

Assume a person follows a strategy of selling the highest-cost stock first to avoid tax when possible. Calculate the total tax on all sales.

**Constraints:**
- Transactions are sorted by timestamp in ascending order.
- `timestamp`, `amount`, and `price` are integers in string format.
- All sell transactions have sufficient stock from previous buy transactions.
- 1 <= `transactions.length` <= `$$10^5$$`
- 1 <= `amount` <= `$$10^5$$`
- 1 <= `price` <= `$$10^5$$`

**Example 1:**
> **Input:**  transactions = [["1","buy","100","20"], ["2","buy","50","30"], ["3","sell","80","25"], ["4","sell","60","35"]]
>**Output:** 105.0
> **Explanation:** According to the rules, the following steps are taken during the sell operations:
> - **Sell 80 units at $25:**
>   - Sell 50 units bought at $30: Profit per unit = $25 - $30 = -$5 (no tax).
>   - Sell remaining 30 units bought at $20: Profit per unit = $25 - $20 = $5.
>   - Total profit from this sale = 30 * $5 = $150.
>   - Tax = 10% of $150 = $15.
> - **Sell 60 units at $35:**
>   - Sell 60 units bought at $20: Profit per unit = $35 - $20 = $15.
>   - Total profit from this sale = 60 * $15 = $900.
>   - Tax = 10% of $900 = $90.
> - **Total Tax Paid:** $15 + $90 = $105.

**Example 2:**
> **Input:** transactions = [["1","buy","20","50"], ["2","sell","10","60"], ["3","buy","15","55"], ["4","sell","10","65"], ["5","sell","10","70"]]
**Output:** 37.5

**Example 3:**
> **Input:** transactions = [["1","buy","10","10"], ["2","buy","20","20"], ["3","buy","30","105"], ["4","sell","10","100"], ["5","sell","20","120"], ["6","sell","30","50"]]
**Output:** 130.0

## 推荐算法

**用大根堆优先卖出成本最高的批次**

按买入单价排堆，不按购买时间排。一次卖出可能跨多个批次，示例要求每批单独算正利润，亏损不能抵消别批的盈利。每次取堆顶，要么耗尽一批库存，要么完成这次卖出。

设有 n 笔交易。取出批次的总次数不超过买入和卖出次数之和，总时间 O(n log(n + 1))，空间 O(n)。

## 伪代码

```text
建立按买入价从高到低取出的堆，总税额置零
按时间顺序读取交易
    若为买入，把单价和数量作为一批入堆
    若为卖出，在待卖数量大于零时反复执行
        取出最贵的一批，本次成交量取待卖量与该批余量的较小值
        总税额加上 10% × 成交量 × 最大值(卖价 − 买价, 0)
        两边各扣除成交量，该批有剩余才放回堆
返回总税额
```

## Solution

```java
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
```

## Signature

```java
public double calculateMinimalTax(List<List<String>> transactions)
```

## Test cases

**Case 1**

```
Input:    transactions = [["1", "buy", "100", "20"], ["2", "buy", "50", "30"], ["3", "sell", "80", "25"], ["4", "sell", "60", "35"]]
Expected: 105
```

**Case 2**

```
Input:    transactions = [["1", "buy", "20", "50"], ["2", "sell", "10", "60"], ["3", "buy", "15", "55"], ["4", "sell", "10", "65"], ["5", "sell", "10", "70"]]
Expected: 37.5
```

**Case 3**

```
Input:    transactions = [["1", "buy", "10", "10"], ["2", "buy", "20", "20"], ["3", "buy", "30", "105"], ["4", "sell", "10", "100"], ["5", "sell", "20", "120"], ["6", "sell", "30", "50"]]
Expected: 130
```

**Case 4**

```
Input:    transactions = [["1", "buy", "50", "10"], ["2", "sell", "20", "15"], ["3", "buy", "30", "12"], ["4", "sell", "40", "20"], ["5", "buy", "10", "25"], ["6", "buy", "30", "50"], ["7", "sell", "10", "5"]]
Expected: 44
```

**Case 5**

```
Input:    transactions = [["1", "buy", "50", "25"], ["2", "buy", "10", "40"], ["3", "sell", "20", "6"], ["4", "sell", "60", "12"]]
Expected: 0
```
