# Margin Call

| Field | Value |
| --- | --- |
| Company | Robinhood |
| Difficulty | HARD |
| Topics | HASH_TABLE, GREEDY |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/robinhood/coding-questions/67d25b3c5e44a1b0c201ee78/practice?questionId=67d266555e44a1b0c201ee79 |

## Problem

You are given a list of trade transactions that represent a customer's trading activity. Each trade is provided as a list of strings in the format: `["timestamp", "symbol", "direction", "quantity", "price"]`. The direction is either `"B"` for buy or `"S"` for sell. The trades are already ordered by their timestamps, and the customer starts with an initial cash balance of *$1000*.

Your task is to process the trades sequentially to build the customer's final portfolio. When processing:
- A buy (`"B"`) record reduces cash by (quantity × price) and adds the corresponding shares of the stock to the portfolio.
- A sell (`"S"`) record increases cash by (quantity × price) and removes the shares sold from the portfolio. If the quantity is 0, remove that stock from the portfolio.

After processing all the trades, return the final portfolio as a list of lists, where each position is formatted as `["symbol", "quantity"]`. Use `"CASH"` as the symbol for the remaining cash balance, and list the stocks in alphabetical order by their symbol.

**Constraints**
- All given trade transactions can be executed sequentially and successfully.
- The quantity for each stock is always non-negative.
- The remaining cash is always non-negative.

**Example 1:**
> **Input:** trades = [["1", "AAPL", "B", "10", "10"], ["3", "GOOG", "B", "20", "5"], ["10", "AAPL", "S", "5", "15"]]
> **Output:** [["CASH", "875"], ["AAPL", "5"], ["GOOG", "20"]]
> **Explanation:**
> - Start with $1000 in cash.
> - At timestamp 1, buy 10 shares of "AAPL" at $10 each. Cash decreases by 10×10 = $100, leaving $900, and you own 10 shares of "AAPL".
> - At timestamp 3, buy 20 shares of "GOOG" at $5 each. Cash decreases by 20×5 = $100, leaving $800, and you own 20 shares of "GOOG".
> - At timestamp 10, sell 5 shares of "AAPL" at $15 each. Cash increases by 5×15 = $75, resulting in $875, and "AAPL" shares reduce to 5.
> - The final portfolio, with stocks sorted alphabetically, is [["CASH", "875"], ["AAPL", "5"], ["GOOG", "20"]].

**Example 2:**
> **Input:** trades = [["1", "AAPL", "B", "10", "10"], ["3", "GOOG", "B", "20", "5"], ["10", "AAPL", "S", "10", "15"]]
> **Output:** [["CASH", "950"], ["GOOG", "20"]]

**Example 3:**
> **Input:** trades = [["1", "AMZN", "B", "10", "50"], ["2", "AMZN", "S", "5", "60"]]
> **Output:** [["CASH", "800"], ["AMZN", "5"]]

## 推荐算法

**逐笔更新现金和持仓，用有序表输出剩余股票**

题目保证交易都能执行，现金和持仓都不会为负，不需要额外模拟强制平仓。买卖对现金与股数的影响方向正好相反。按用例用整数计价，乘积和余额都用大整数，卖出后即使余额超过 32 位也能准确输出。

设有 n 笔交易、涉及 k 种股票。按定长代码和数字计，时间 O(n log(k+1) + k)，空间 O(k)。大数运算与格式化还取决于数字位数。

## 伪代码

```text
从 1000 现金和空的按股票代码升序排列的持仓表开始
按时间顺序取每笔交易，计算交易额 = 股数 × 单价
    买入就增加股数并扣除交易额，卖出就减少股数并加回交易额
    持仓变成 0 就从表中移除该股票
先写一行 [CASH，现金余额字符串]
按股票代码升序追加 [股票代码，股数字符串]，返回全部行
```

## Solution

```java
import java.math.BigInteger;
import java.util.*;

class Solution {
    public List<List<String>> buildPortfolio(List<List<String>> trades) {
        BigInteger cash = BigInteger.valueOf(1000);
        Map<String, BigInteger> shares = new TreeMap<>();
        for (List<String> trade : trades) {
            String symbol = trade.get(1);
            BigInteger change = new BigInteger(trade.get(3));
            BigInteger price = new BigInteger(trade.get(4));
            if (trade.get(2).equals("S")) {
                change = change.negate();
            }
            cash = cash.subtract(change.multiply(price));
            if (shares.merge(symbol, change, BigInteger::add).signum() == 0) {
                shares.remove(symbol);
            }
        }
        List<List<String>> result = new ArrayList<>();
        result.add(List.of("CASH", cash.toString()));
        shares.forEach((symbol, count) -> result.add(List.of(symbol, count.toString())));
        return result;
    }
}
```

## Signature

```java
public List<List<String>> buildPortfolio(List<List<String>> trades)
```

## Test cases

**Case 1**

```
Input:    trades = [["1", "AAPL", "B", "10", "10"], ["3", "GOOG", "B", "20", "5"], ["10", "AAPL", "S", "5", "15"]]
Expected: [["CASH", "875"], ["AAPL", "5"], ["GOOG", "20"]]
```

**Case 2**

```
Input:    trades = [["1", "AAPL", "B", "10", "10"], ["3", "GOOG", "B", "20", "5"], ["10", "AAPL", "S", "10", "15"]]
Expected: [["CASH", "950"], ["GOOG", "20"]]
```

**Case 3**

```
Input:    trades = [["1", "AMZN", "B", "10", "50"], ["2", "AMZN", "S", "5", "60"]]
Expected: [["CASH", "800"], ["AMZN", "5"]]
```
