# Product Price Tracker

| Field | Value |
| --- | --- |
| Company | Oracle |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/oracle/coding-questions/68aceb681bf7d2097f647f60/practice?questionId=68aceb961bf7d2097f647f62 |

## Problem

A retailer wants to track how the price of a single product evolves over time.  You need to design a data structure that supports price updates at **arbitrary timestamp** and can always report the **latest**, **minimum**, and **maximum** price recorded so far.

Implement the `ProductPrice` class:

* `ProductPrice()`
  Constructs an empty tracker.

* `void update(int timestamp, int price)`
  Records that at the moment `timestamp` of the product `price`.
  If `timestamp` has been recorded before, replace its previous price.

* `int minimum()`
  Returns the **lowest** price ever recorded.

* `int maximum()`
  Returns the **highest** price ever recorded.

* `int latest()`
  Returns the price attached to the most recent  `timestamp` seen so far.

**Note:** All operations must run in *O(log N)* time or better.

**Constraints**
* Total number of operations ≤ `$$10^5$$`.
* 1 ≤ `timestamp` ≤ `$$10^5$$`, 1 ≤ `price` ≤ `$$10^5$$`.

**Example 1:**
> **Input:**
> \["ProductPrice", "update", "update", "minimum", "maximum", "latest", "update", "minimum", "maximum", "latest"]
> \[\[], \[1, 10], \[2, 5], \[], \[], \[], \[3, 7], \[], \[], \[]]
> **Output:**
> \[null, null, null, 5, 10, 5, null, 5, 10, 7]
> **Explanation:**
> - `ProductPrice pp = new ProductPrice();` // Returns null. Creates an empty tracker.
> - `pp.update(1, 10);` // Returns null. Records price 10 at t = 1.
> - `pp.update(2, 5);` // Returns null. Records price 5 at t = 2.
> - `pp.minimum();` // Returns 5. The lowest price so far.
> - `pp.maximum();` // Returns 10. The highest price so far.
> - `pp.latest();`  // Returns 5. The latest timestamp is 2.
> - `pp.update(3, 7);` // Returns null. Adds price 7 at t = 3.
> - `pp.minimum();` // Returns 5.
> - `pp.maximum();` // Returns 10.
> - `pp.latest();`  // Returns 7.

## Signature

```java
public void update(int timestamp, int price)
public int minimum()
public int maximum()
public int latest()
```

## Test cases

**Case 1**

```
# ProductPrice
Expected: null
# update
Input:    timestamp = 1
Input:    price = 10
Expected: null
# update
Input:    timestamp = 2
Input:    price = 5
Expected: null
# minimum
Expected: 5
# maximum
Expected: 10
# latest
Expected: 5
# update
Input:    timestamp = 3
Input:    price = 7
Expected: null
# minimum
Expected: 5
# maximum
Expected: 10
# latest
Expected: 7
```

**Case 2**

```
# ProductPrice
Expected: null
# update
Input:    timestamp = 1
Input:    price = 100
Expected: null
# minimum
Expected: 100
# maximum
Expected: 100
# update
Input:    timestamp = 3
Input:    price = 50
Expected: null
# maximum
Expected: 100
# minimum
Expected: 50
# update
Input:    timestamp = 2
Input:    price = 200
Expected: null
# latest
Expected: 50
# maximum
Expected: 200
```

**Case 3**

```
# ProductPrice
Expected: null
# update
Input:    timestamp = 10
Input:    price = 80
Expected: null
# update
Input:    timestamp = 20
Input:    price = 120
Expected: null
# update
Input:    timestamp = 30
Input:    price = 80
Expected: null
# minimum
Expected: 80
# maximum
Expected: 120
# latest
Expected: 80
```
