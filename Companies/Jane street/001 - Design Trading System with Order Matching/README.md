# Design Trading System with Order Matching

| Field | Value |
| --- | --- |
| Company | Jane_street |
| Difficulty | HARD |
| Topics | DESIGN |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/jane_street/coding-questions/69baec777d8d5a1c30371749/practice?questionId=69baff097d8d5a1c3037177a |

## Problem

A marketplace trading system enables buyers to purchase items from sellers at competitive prices. The system maintains an inventory where multiple sellers may list the same item at different prices. When a buyer submits an order for an item with a maximum price they're willing to pay, the system matches them with the **cheapest** available listing that meets their budget.

Implement the `TradingSystem` class:

- `TradingSystem(String[][] items)` Initializes the trading system with marketplace inventory. Each row represents one item listing and contains `[itemName, seller, price, buyer]`, where `buyer` is an empty string if unsold; non-empty indicates already sold and unavailable.

- `List<String> processBuyOrders(String[][] buyOrders)` Processes a batch of buy orders. Each row represents one buy order for a single item and contains `[buyerName, itemName, maxPrice]`. Each `itemName` appears **at most once** in a single call. Returns a list where each successful purchase is encoded as `"itemName:price"`. A purchase succeeds only if the **cheapest** available item has price less than or equal to `maxPrice`.

- `String[][] getAllItems()` Returns the current state of all items as a 2D array where each row is `[itemName, seller, price, buyer]`, reflecting any buyer updates made by `processBuyOrders`.

**Constraints:**
- 1 ≤ `items.length` ≤ 10<sup>4</sup>
- 1 ≤ `price` ≤ 10<sup>9</sup>
- `itemName` values are non-empty strings
- Multiple items can share the same `itemName` (different sellers, different prices)
- An item is available only if its `buyer` field is an empty string
- When multiple available items share the same `itemName`, always match with the **cheapest** one

**Example:**

> **Input:**
> ["TradingSystem", "processBuyOrders", "getAllItems"]
> [[[["book", "Alice", "100", ""], ["book", "Bob", "120", ""], ["pen", "Carol", "50", ""], ["book", "David", "90", ""]]], [[["Charlie", "book", "110"], ["Eve", "pen", "40"]]], []]
>
> **Output:**
> [null, ["book:90"], [["book", "Alice", "100", ""], ["book", "Bob", "120", ""], ["pen", "Carol", "50", ""], ["book", "David", "90", "Charlie"]]]
>
> **Explanation:** 
> - `TradingSystem system = new TradingSystem(items);` // Initialize with four items: three books at prices 100 (Alice), 120 (Bob), and 90 (David), plus one pen at price 50 (Carol). All items are initially unsold.
> - `system.processBuyOrders([["Charlie", "book", "110"], ["Eve", "pen", "40"]]);` // Returns ["book:90"]. Charlie requests a book with maxPrice 110. The system identifies three available books with prices 100, 120, and 90. It selects David's book at price 90 (the cheapest), which is within Charlie's budget. The purchase succeeds and David's book buyer field is updated to "Charlie". Eve requests a pen with maxPrice 40. The only available pen costs 50, which exceeds Eve's budget, so no transaction occurs.
> - `system.getAllItems();` // Returns [["book", "Alice", "100", ""], ["book", "Bob", "120", ""], ["pen", "Carol", "50", ""], ["book", "David", "90", "Charlie"]]. David's book now has buyer="Charlie"; all other items remain unsold.

## Signature

```java
public List<String> processBuyOrders(String[][] buyOrders)
public String[][] getAllItems()
```

## Test cases

**Case 1**

```
# TradingSystem
Input:    arg0 = [["book", "Alice", "100", ""], ["book", "Bob", "120", ""], ["pen", "Carol", "50", ""], ["book", "David", "90", ""]]
Expected: null
# processBuyOrders
Input:    buyOrders = [["Charlie", "book", "110"], ["Eve", "pen", "40"]]
Expected: ["book:90"]
# getAllItems
Expected: [["book", "Alice", "100", ""], ["book", "Bob", "120", ""], ["pen", "Carol", "50", ""], ["book", "David", "90", "Charlie"]]
```

**Case 2**

```
# TradingSystem
Input:    arg0 = [["laptop", "Alice", "1000", ""], ["laptop", "Bob", "900", ""], ["laptop", "Carol", "950", ""]]
Expected: null
# processBuyOrders
Input:    buyOrders = [["Dave", "laptop", "950"]]
Expected: ["laptop:900"]
# processBuyOrders
Input:    buyOrders = [["Eve", "laptop", "960"]]
Expected: ["laptop:950"]
# processBuyOrders
Input:    buyOrders = [["Frank", "laptop", "990"]]
Expected: []
# getAllItems
Expected: [["laptop", "Alice", "1000", ""], ["laptop", "Bob", "900", "Dave"], ["laptop", "Carol", "950", "Eve"]]
```

**Case 3**

```
# TradingSystem
Input:    arg0 = [["phone", "Alice", "200", "PreBuyer"], ["phone", "Bob", "300", ""]]
Expected: null
# processBuyOrders
Input:    buyOrders = [["Charlie", "phone", "250"]]
Expected: []
# processBuyOrders
Input:    buyOrders = [["Dave", "phone", "300"]]
Expected: ["phone:300"]
# getAllItems
Expected: [["phone", "Alice", "200", "PreBuyer"], ["phone", "Bob", "300", "Dave"]]
```

**Case 4**

```
# TradingSystem
Input:    arg0 = [["book", "Alice", "80", ""], ["book", "Bob", "100", ""]]
Expected: null
# processBuyOrders
Input:    buyOrders = [["Charlie", "book", "90"]]
Expected: ["book:80"]
# processBuyOrders
Input:    buyOrders = [["Dave", "book", "110"]]
Expected: ["book:100"]
# getAllItems
Expected: [["book", "Alice", "80", "Charlie"], ["book", "Bob", "100", "Dave"]]
```

**Case 5**

```
# TradingSystem
Input:    arg0 = [["pen", "Alice", "30", ""]]
Expected: null
# processBuyOrders
Input:    buyOrders = [["Bob", "laptop", "500"]]
Expected: []
# processBuyOrders
Input:    buyOrders = [["Charlie", "pen", "50"]]
Expected: ["pen:30"]
# processBuyOrders
Input:    buyOrders = [["Dave", "pen", "50"]]
Expected: []
# getAllItems
Expected: [["pen", "Alice", "30", "Charlie"]]
```
