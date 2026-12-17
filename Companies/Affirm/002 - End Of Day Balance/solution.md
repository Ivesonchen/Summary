# End Of Day Balance

| Field | Value |
| --- | --- |
| Company | Affirm |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, GREEDY |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/affirm/coding-questions/6769d68d11bbd512d60ce761/practice?questionId=677b5ef978175fce2ecdfc12 |

## Problem

A financial company provides customers a way to buy something now and pay for it later by issuing them loans. However, the correct parties need to be paid the correct amounts - merchants need to be paid the full amount upfront, even though customers are paying that amount over time. This means that money cannot be dispensed directly from the customers to the merchants. Therefore, in order for the logistics of buy now pay later to happen, money needs to be moved between multiple parties - customers, companies, merchants, and third-party entities that the company works with.

Given a list of pending transactions and the current end-of-day bank account balances, determine the updated balance for each party after applying the transactions. Return a list **sorted alphabetically** by party name.

**Constraints:**
- Each transaction involves two parties and a positive integer amount.
- Initial balances and transaction amounts are integers.
- Ignore the number limit of transactions and merchants.

**Example 1:**
> **Input:**
> transactions = [["Alice","Bob","50"],["Bob","Charlie","30"],["Charlie","Alice","20"],["Alice","David","70"]]
> initialBalance = [["Alice","100"],["Bob","50"],["Charlie","75"],["David","25"]]
> **Output:** [0, 70, 85, 95]
>**Explanation:** After all transactions are enacted, the end-of-day balances for "Alice", "Bob", "Charlie," and "David" (sorted alphabetically) are calculated as:
> - Alice: 100 (initial) - 50 (to Bob) - 70 (to David) + 20 (from Charlie) = 0
> - Bob: 50 (initial) + 50 (from Alice) - 30 (to Charlie) = 70
> - Charlie: 75 (initial) + 30 (from Bob) - 20 (to Alice) = 85
> - David: 25 (initial) + 70 (from Alice) = 95

**Example 2:**
> **Input:**
> transactions = [["Alice","Bob","300"],["Charlie","David","400"],["Eve","Frank","200"],["George","Hank","100"],["Alice","Charlie","150"],["David","Eve","300"],["Frank","George","250"],["Bob","Hank","100"],["Charlie","Alice","200"],["Eve","David","150"]]
> initialBalance = [["Alice","1000"],["Bob","600"],["Charlie","500"],["David","700"],["Eve","600"],["Frank","400"],["George","200"],["Hank","100"],["Ivy","300"],["Jack","400"]]
> **Output:** [750, 800, 50, 950, 550, 350, 350, 300, 300, 400]

**Example 3:**
> **Input:**
> transactions = [["Alice","Bob","150"],["Charlie","Alice","200"],["David","Bob","50"],["Eve","Charlie","100"],["Bob","Eve","300"],["David","Alice","50"],["Alice","Eve","100"],["Charlie","Bob","150"]]
> initialBalance = [["Alice","500"],["Bob","300"],["Charlie","200"],["David","150"],["Eve","250"]]
> **Output:** [500, 350, -50, 50, 550]

## 推荐算法

**用姓名索引余额，逐笔记借贷**

一笔转账只改变付款方和收款方的余额。先按名字找到双方，分别减去和加上同一笔金额，就能保持总额不变。排序只影响最终的展示顺序，不必每记一笔都排一次。

设有 t 笔交易、u 个账户，按姓名比较为常数计，平均时间 O(t + u log u)，空间 O(u)。

## 伪代码

```text
把每个人的初始余额放入按姓名查询的表
依次读入付款人、收款人和金额：
    从付款人的余额扣除这笔钱，未见过的人从 0 开始
    把相同金额记到收款人的余额上
将出现过的所有姓名按字典序排列
按这个顺序依次取出余额，返回数字列表
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> getEndOfDayBalance(List<List<String>> transactions, List<List<String>> initialBalance) {
        // Create hash map to record the balance for each merchant
        Map<String, Integer> initial = new HashMap<>();

        // Initialization
        for (List<String> x : initialBalance) {
            initial.put(x.get(0), Integer.parseInt(x.get(1)));
        }

        // Loop through transactions and update balance
        for (List<String> transaction : transactions) {
            String send = transaction.get(0);
            String get = transaction.get(1);
            int cost = Integer.parseInt(transaction.get(2));
            initial.put(send, initial.getOrDefault(send, 0) - cost);
            initial.put(get, initial.getOrDefault(get, 0) + cost);
        }

        List<String> sortKeys = new ArrayList<>(initial.keySet());
        Collections.sort(sortKeys);
        List<Integer> result = new ArrayList<>();
        for (String key : sortKeys) {
            result.add(initial.get(key));
        }

        return result;
    }
}
```

## Signature

```java
public List<Integer> getEndOfDayBalance(List<List<String>> transactions, List<List<String>> initialBalance)
```

## Test cases

**Case 1**

```
Input:    transactions = [["Alice", "Bob", "50"], ["Bob", "Charlie", "30"], ["Charlie", "Alice", "20"], ["Alice", "David", "70"]]
Input:    initialBalance = [["Alice", "100"], ["Bob", "50"], ["Charlie", "75"], ["David", "25"]]
Expected: [0, 70, 85, 95]
```

**Case 2**

```
Input:    transactions = [["Alice", "Bob", "300"], ["Charlie", "David", "400"], ["Eve", "Frank", "200"], ["George", "Hank", "100"], ["Alice", "Charlie", "150"], ["David", "Eve", "300"], ["Frank", "George", "250"], ["Bob", "Hank", "100"], ["Charlie", "Alice", "200"], ["Eve", "David", "150"]]
Input:    initialBalance = [["Alice", "1000"], ["Bob", "600"], ["Charlie", "500"], ["David", "700"], ["Eve", "600"], ["Frank", "400"], ["George", "200"], ["Hank", "100"], ["Ivy", "300"], ["Jack", "400"]]
Expected: [750, 800, 50, 950, 550, 350, 350, 300, 300, 400]
```

**Case 3**

```
Input:    transactions = [["Alice", "Bob", "150"], ["Charlie", "Alice", "200"], ["David", "Bob", "50"], ["Eve", "Charlie", "100"], ["Bob", "Eve", "300"], ["David", "Alice", "50"], ["Alice", "Eve", "100"], ["Charlie", "Bob", "150"]]
Input:    initialBalance = [["Alice", "500"], ["Bob", "300"], ["Charlie", "200"], ["David", "150"], ["Eve", "250"]]
Expected: [500, 350, -50, 50, 550]
```

**Case 4**

```
Input:    transactions = []
Input:    initialBalance = [["Alice", "100"], ["Bob", "200"], ["Charlie", "300"]]
Expected: [100, 200, 300]
```
