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
