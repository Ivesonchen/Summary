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

## 推荐算法

**时间表保存修正后的价格，有序频次表维护价格两端**

同一时刻的更正会使旧报价失效，但其他时刻可能仍保留相同价格，所以只有频次归零才能删去该价。最近一次调用不一定是时间最晚的报价，另记最大时间戳就能正确查到最新价。

设有 n 个时间戳和 d 种现存价格。更新平均时间 O(log(d+2))，最低价和最高价查询时间 O(log(d+2))，最新价查询平均时间 O(1)，总空间 O(n+d)。

## 伪代码

```text
建立空的时间到价格表和按价格有序的频次表，最大时间戳置为最小整数
更新时若该时刻有旧价，就把旧价次数减 1，归零时删除这一价格
    覆盖该时刻的价格，把新价次数加 1
    若时间戳更大就更新最大时间戳
已有报价时，最低价取有序表首键，最高价取末键
查询最新价时按最大时间戳从时间表取值
```

## Solution

```java
import java.util.*;

class ProductPrice {
    private final Map<Integer, Integer> timeToPrice = new HashMap<>();
    private final TreeMap<Integer, Integer> priceFreq = new TreeMap<>();

    private int latestTimestamp = Integer.MIN_VALUE;

    public ProductPrice() { }

    public void update(int timestamp, int price) {
        if (timeToPrice.containsKey(timestamp)) {
            int old = timeToPrice.get(timestamp);
            int cnt = priceFreq.get(old) - 1;

            if (cnt == 0) {
                priceFreq.remove(old);
            } else {
                priceFreq.put(old, cnt);
            }
        }

        timeToPrice.put(timestamp, price);
        priceFreq.put(price, priceFreq.getOrDefault(price, 0) + 1);

        if (timestamp > latestTimestamp) {
            latestTimestamp = timestamp;
        }
    }

    public int minimum() {
        return priceFreq.firstKey();
    }

    public int maximum() {
        return priceFreq.lastKey();
    }

    public int latest() {
        return timeToPrice.get(latestTimestamp);
    }
}
```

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
