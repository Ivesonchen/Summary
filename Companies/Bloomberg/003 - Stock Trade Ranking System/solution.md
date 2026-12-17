# Stock Trade Ranking System

| Field | Value |
| --- | --- |
| Company | Bloomberg |
| Difficulty | EASY |
| Topics | HASH_TABLE, SORTING |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/bloomberg/coding-questions/68dc0afd9736cfa4e90623e8/practice?questionId=68dc6c86dd5418be11109b14 |

## Problem

Design a system to track stock trades and rank them by total quantity. The system must efficiently handle a high volume of trades and provide ranked lists on demand, especially when the ranking is requested multiple times in a row.

Implement the `StockTracker` class:

- `StockTracker()`
  Initializes the tracking system.

- `void recordTrade(String stockName, int quantity)`
  Records a trade for a given `stockName` with a specific `quantity`. If a stock has prior trades, the new quantity is added to its existing total.

- `List<List<String>> getRankedTrades()`
  Returns a list of all stocks and their total trade quantities. The quantities should be returned as strings. The list must be sorted in **descending** order by quantity. If two stocks have the same quantity, they must be sorted **lexicographically** by `stockName`.

**Note:** Multiple consecutive calls to `getRankedTrades` may occur between trades. Your implementation should be optimized for this usage pattern.

**Constraints:**

-   1 ≤ `quantity` ≤ `$$10^{4}$$`
-   1 ≤ `stockName.length` ≤ 10
-   `stockName` consists of uppercase English letters.
-   At most `$$10^{5}$$` total calls will be made to the methods.

**Example:**

> **Input:**
> ["StockTracker", "recordTrade", "recordTrade", "getRankedTrades", "recordTrade", "recordTrade", "getRankedTrades"]
> [[], ["AAPL", 50], ["TSLA", 30], [], ["AAPL", 20], ["MSFT", 30], []]
>
> **Output:**
> [null, null, null, [["AAPL", "50"], ["TSLA", "30"]], null, null, [["AAPL", "70"], ["MSFT", "30"], ["TSLA", "30"]]]
>
> **Explanation:**
> - `StockTracker stockTracker = new StockTracker();`
> - `stockTracker.recordTrade("AAPL", 50);`
> - `stockTracker.recordTrade("TSLA", 30);`
> - `stockTracker.getRankedTrades();` // Returns [["AAPL", "50"], ["TSLA", "30"]].
> - `stockTracker.recordTrade("AAPL", 20);` // Adds 20 shares to "AAPL", which is now 70.
> - `stockTracker.recordTrade("MSFT", 30);`
> - `stockTracker.getRankedTrades();` // Returns [["AAPL", "70"], ["MSFT", "30"], ["TSLA", "30"]].

## 推荐算法

**用有序集合维护排名，只在有新成交后重建榜单**

哈希表能找到某只股票的旧成交量，有序集合按总量和股票名保存排名。先移除旧排名再插入新排名，同一只股票就不会出现两行。两次查询之间若没有成交，返回同一份缓存列表即可，调用者需把它视为只读。

股票数 n。记录一次成交时间 O(log(n + 1))，变更后首次查询 O(n + 1)，连续查询返回缓存引用 O(1)，总空间 O(n)。

## 伪代码

```text
建立按股票名查总量的表和按总量降序、同量按股票名升序的集合
收到成交时，把榜单标为过期
    查出该股票旧总量，若已有记录就移除旧的排名项
    加上成交量，写回总量表，并把新排名项放入有序集合
查询时，若缓存未过期，直接返回缓存
    否则按排名依次生成 [股票名, 总量字符串]
    保存新列表并标为有效，返回列表
```

## Solution

```java
import java.util.*;
import java.math.*;

class StockTracker {
    private Map<String, Integer> trades;
    private TreeSet<Trade> sortedTrades;
    private List<List<String>> cachedRankedTrades;
    private boolean isDirty;

    class Trade implements Comparable<Trade> {
        int quantity;
        String stockName;

        Trade(int quantity, String stockName) {
            this.quantity = quantity;
            this.stockName = stockName;
        }

        @Override
        public int compareTo(Trade other) {
            if (this.quantity != other.quantity) {
                return Integer.compare(other.quantity, this.quantity); // Descending order by quantity
            }
            return this.stockName.compareTo(other.stockName); // Ascending order by name
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Trade trade = (Trade) obj;
            return quantity == trade.quantity && Objects.equals(stockName, trade.stockName);
        }

        @Override
        public int hashCode() {
            return Objects.hash(quantity, stockName);
        }
    }

    public StockTracker() {
        this.trades = new HashMap<>();
        this.sortedTrades = new TreeSet<>();
        this.cachedRankedTrades = null;
        this.isDirty = true;
    }

    public void recordTrade(String stockName, int quantity) {
        // The cache is now outdated.
        this.isDirty = true;
        int oldQuantity = this.trades.getOrDefault(stockName, 0);

        // If the stock has been traded before, its old entry must be removed
        if (oldQuantity > 0) {
            this.sortedTrades.remove(new Trade(oldQuantity, stockName));
        }

        int newQuantity = oldQuantity + quantity;
        this.trades.put(stockName, newQuantity);

        this.sortedTrades.add(new Trade(newQuantity, stockName));
    }

    public List<List<String>> getRankedTrades() {
        if (!this.isDirty && this.cachedRankedTrades != null) {
            return this.cachedRankedTrades;
        }

        this.cachedRankedTrades = new ArrayList<>();
        for (Trade trade : this.sortedTrades) {
            List<String> entry = Arrays.asList(trade.stockName, String.valueOf(trade.quantity));
            this.cachedRankedTrades.add(entry);
        }

        // The cache is now up-to-date.
        this.isDirty = false;

        return this.cachedRankedTrades;
    }
}
```

## Signature

```java
public void recordTrade(String stockName, int quantity)
public List<List<String>> getRankedTrades()
```

## Test cases

**Case 1**

```
# StockTracker
Expected: null
# recordTrade
Input:    stockName = "AAPL"
Input:    quantity = 50
Expected: null
# recordTrade
Input:    stockName = "TSLA"
Input:    quantity = 30
Expected: null
# getRankedTrades
Expected: [["AAPL", "50"], ["TSLA", "30"]]
# getRankedTrades
Expected: [["AAPL", "50"], ["TSLA", "30"]]
# recordTrade
Input:    stockName = "AAPL"
Input:    quantity = 20
Expected: null
# recordTrade
Input:    stockName = "MSFT"
Input:    quantity = 30
Expected: null
# getRankedTrades
Expected: [["AAPL", "70"], ["MSFT", "30"], ["TSLA", "30"]]
# getRankedTrades
Expected: [["AAPL", "70"], ["MSFT", "30"], ["TSLA", "30"]]
```

**Case 2**

```
# StockTracker
Expected: null
# recordTrade
Input:    stockName = "GOOG"
Input:    quantity = 100
Expected: null
# recordTrade
Input:    stockName = "AMZN"
Input:    quantity = 50
Expected: null
# recordTrade
Input:    stockName = "GOOG"
Input:    quantity = 25
Expected: null
# getRankedTrades
Expected: [["GOOG", "125"], ["AMZN", "50"]]
# getRankedTrades
Expected: [["GOOG", "125"], ["AMZN", "50"]]
```

**Case 3**

```
# StockTracker
Expected: null
# recordTrade
Input:    stockName = "NFLX"
Input:    quantity = 10
Expected: null
# recordTrade
Input:    stockName = "NFLX"
Input:    quantity = 20
Expected: null
# recordTrade
Input:    stockName = "NFLX"
Input:    quantity = 30
Expected: null
# getRankedTrades
Expected: [["NFLX", "60"]]
```

**Case 4**

```
# StockTracker
Expected: null
# recordTrade
Input:    stockName = "ZZZ"
Input:    quantity = 50
Expected: null
# recordTrade
Input:    stockName = "AAA"
Input:    quantity = 50
Expected: null
# recordTrade
Input:    stockName = "MMM"
Input:    quantity = 50
Expected: null
# recordTrade
Input:    stockName = "BBB"
Input:    quantity = 50
Expected: null
# getRankedTrades
Expected: [["AAA", "50"], ["BBB", "50"], ["MMM", "50"], ["ZZZ", "50"]]
```

**Case 5**

```
# StockTracker
Expected: null
# recordTrade
Input:    stockName = "AAPL"
Input:    quantity = 100
Expected: null
# recordTrade
Input:    stockName = "AAPL"
Input:    quantity = 50
Expected: null
# recordTrade
Input:    stockName = "TSLA"
Input:    quantity = 200
Expected: null
# recordTrade
Input:    stockName = "MSFT"
Input:    quantity = 75
Expected: null
# recordTrade
Input:    stockName = "GOOG"
Input:    quantity = 150
Expected: null
# recordTrade
Input:    stockName = "AMZN"
Input:    quantity = 125
Expected: null
# recordTrade
Input:    stockName = "MSFT"
Input:    quantity = 25
Expected: null
# recordTrade
Input:    stockName = "TSLA"
Input:    quantity = 50
Expected: null
# recordTrade
Input:    stockName = "META"
Input:    quantity = 100
Expected: null
# recordTrade
Input:    stockName = "NFLX"
Input:    quantity = 100
Expected: null
# getRankedTrades
Expected: [["TSLA", "250"], ["AAPL", "150"], ["GOOG", "150"], ["AMZN", "125"], ["META", "100"], ["MSFT", "100"], ["NFLX", "100"]]
# getRankedTrades
Expected: [["TSLA", "250"], ["AAPL", "150"], ["GOOG", "150"], ["AMZN", "125"], ["META", "100"], ["MSFT", "100"], ["NFLX", "100"]]
```

**Case 6**

```
# StockTracker
Expected: null
# getRankedTrades
Expected: []
```

**Case 7**

```
# StockTracker
Expected: null
# recordTrade
Input:    stockName = "SOLO"
Input:    quantity = 999
Expected: null
# getRankedTrades
Expected: [["SOLO", "999"]]
```
