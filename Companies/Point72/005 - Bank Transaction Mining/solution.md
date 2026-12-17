# Bank Transaction Mining

| Field | Value |
| --- | --- |
| Company | Point72 |
| Difficulty | EASY |
| Topics | HASH_TABLE, SORTING |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/point72/coding-questions/6a5164ea665efda9311f618b/practice?questionId=6a516506665efda9311f618d |

## Problem

You are given two datasets representing bank accounts and transactions. Each dataset is a list of rows. All field values are strings.

- `accounts`: each row is `[accountNumber, balance]`.
- `transactions`: each row is `[transactionId, fromAccountNumber, toAccountNumber, transferAmount]`.

All amounts are non-negative integers represented as decimal strings.

A transaction is **valid** if all three of the following hold:

1. `fromAccountNumber` exists in `accounts`.
2. `toAccountNumber` exists in `accounts`.
3. `transferAmount <= balance` of `fromAccountNumber`.

Among the valid transactions, count how many transactions each `fromAccountNumber` made. Return the **top 10** accounts by transaction count, sorted by count descending, with ties broken by `fromAccountNumber` lexicographically ascending.

If fewer than 10 accounts have valid transactions, return only those that do. Each result row is `[fromAccountNumber, count]`, where `count` is a string represented integer.

**Constraints:**

- 0 ≤ `accounts.size()` ≤ 10<sup>5</sup>
- 0 ≤ `transactions.size()` ≤ 10<sup>5</sup>
- 0 ≤ `balance` ≤ 10<sup>8</sup>
- 0 ≤ `transferAmount` ≤ 10<sup>8</sup>
- All strings are non-null and non-empty.
- `accountNumber` values in `accounts` are unique.

**Example 1:**
> **Input:** accounts = [["ACC001","1000"],["ACC002","200"],["ACC003","500"]], transactions = [["T1","ACC001","ACC002","100"],["T2","ACC001","ACC003","50"],["T3","ACC002","ACC001","300"],["T4","ACC001","ACC999","100"],["T5","ACC002","ACC001","500"]]
> **Output:** [["ACC001","2"]]
> **Explanation:** The validity of each transaction is:
> - T1: ACC001, ACC002, 100 ≤ 1000 → valid.
> - T2: ACC001, ACC003, 50 ≤ 1000 → valid.
> - T3: ACC002, ACC001, 300 > 200 → invalid.
> - T4: ACC999 does not exist in `accounts` → invalid.
> - T5: ACC002, ACC001, 500 > 200 → invalid.
>
> Only T1 and T2 are valid, both from ACC001.

**Example 2:**
> **Input:** accounts = [["A1","500"],["B2","500"],["C3","500"]], transactions = [["T1","A1","B2","100"],["T2","B2","C3","100"],["T3","C3","A1","100"]]
> **Output:** [["A1","1"],["B2","1"],["C3","1"]]

**Example 3:**
> **Input:** accounts = [["ACC1","100"],["ACC2","200"]], transactions = [["T1","ACC1","ACC2","100"],["T2","ACC1","ACC2","101"]]
> **Output:** [["ACC1","1"]]

## 推荐算法

**用账户余额表筛选交易，再按转出次数排名**

这里核对的是每笔交易相对于原始余额是否合法，不需要更新双方余额。两端账户都存在且金额不超过转出方余额，才给转出方记一次。这样计数表自然排除了从未有效转出的账户。

设有 a 个账户、t 笔交易、k 个有效转出账户。按定长字段计，平均时间 O(a + t + k log k)，空间 O(a + k)。

## 伪代码

```text
把每个账号和对应的整数余额存入查找表
逐笔查看交易的转出账号、转入账号和整数金额
    任一账号不在表中，或金额大于转出方余额，就跳过
    否则将转出方的有效次数加 1，余额表不变
把有记录的账号按次数降序排列，同次数按账号字典序升序排列
取前 10 项，不足则全取，返回各项的账号和转成字符串的次数
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<String>> topValidTransactionAccounts(
            List<List<String>> accounts, List<List<String>> transactions) {
        // Build account balance lookup.
        Map<String, Long> balanceMap = new HashMap<>();
        for (List<String> account : accounts) {
            balanceMap.put(account.get(0), Long.parseLong(account.get(1)));
        }

        Map<String, Integer> countMap = new HashMap<>();
        for (List<String> tx : transactions) {
            String from = tx.get(1);
            String to = tx.get(2);
            long amount = Long.parseLong(tx.get(3));

            if (!balanceMap.containsKey(from) || !balanceMap.containsKey(to)) {
                continue;
            }
            if (amount > balanceMap.get(from)) {
                continue;
            }

            countMap.put(from, countMap.getOrDefault(from, 0) + 1);
        }

        // Sort by count descending, then account number ascending.
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(countMap.entrySet());
        entries.sort((a, b) -> {
            int countCompare = Integer.compare(b.getValue(), a.getValue());
            if (countCompare != 0) {
                return countCompare;
            }
            return a.getKey().compareTo(b.getKey());
        });

        List<List<String>> result = new ArrayList<>();
        for (int i = 0; i < Math.min(10, entries.size()); i++) {
            Map.Entry<String, Integer> entry = entries.get(i);
            result.add(Arrays.asList(entry.getKey(), String.valueOf(entry.getValue())));
        }

        return result;
    }
}
```

## Signature

```java
public List<List<String>> topValidTransactionAccounts(List<List<String>> accounts, List<List<String>> transactions)
```

## Test cases

**Case 1**

```
Input:    accounts = [["ACC001", "1000"], ["ACC002", "200"], ["ACC003", "500"]]
Input:    transactions = [["T1", "ACC001", "ACC002", "100"], ["T2", "ACC001", "ACC003", "50"], ["T3", "ACC002", "ACC001", "300"], ["T4", "ACC001", "ACC999", "100"], ["T5", "ACC002", "ACC001", "500"]]
Expected: [["ACC001", "2"]]
```

**Case 2**

```
Input:    accounts = [["A1", "500"], ["B2", "500"], ["C3", "500"]]
Input:    transactions = [["T1", "A1", "B2", "100"], ["T2", "B2", "C3", "100"], ["T3", "C3", "A1", "100"]]
Expected: [["A1", "1"], ["B2", "1"], ["C3", "1"]]
```

**Case 3**

```
Input:    accounts = [["X", "300"], ["Y", "100"], ["Z", "500"]]
Input:    transactions = [["T1", "X", "Y", "100"], ["T2", "X", "Z", "200"], ["T3", "X", "Z", "400"], ["T4", "Y", "X", "200"], ["T5", "Y", "MISSING", "50"], ["T6", "Z", "X", "100"]]
Expected: [["X", "2"], ["Z", "1"]]
```

**Case 4**

```
Input:    accounts = [["ACC1", "100"], ["ACC2", "200"]]
Input:    transactions = [["T1", "ACC1", "ACC2", "100"], ["T2", "ACC1", "ACC2", "101"]]
Expected: [["ACC1", "1"]]
```

**Case 5**

```
Input:    accounts = [["BANK", "999999"], ["ACC01", "999999"], ["ACC02", "999999"], ["ACC03", "999999"], ["ACC04", "999999"], ["ACC05", "999999"], ["ACC06", "999999"], ["ACC07", "999999"], ["ACC08", "999999"], ["ACC09", "999999"], ["ACC10", "999999"], ["ACC11", "999999"]]
Input:    transactions = [["T1", "ACC01", "BANK", "1"], ["T2", "ACC02", "BANK", "1"], ["T3", "ACC03", "BANK", "1"], ["T4", "ACC04", "BANK", "1"], ["T5", "ACC05", "BANK", "1"], ["T6", "ACC06", "BANK", "1"], ["T7", "ACC07", "BANK", "1"], ["T8", "ACC08", "BANK", "1"], ["T9", "ACC09", "BANK", "1"], ["T10", "ACC10", "BANK", "1"], ["T11", "ACC11", "BANK", "1"]]
Expected: [["ACC01", "1"], ["ACC02", "1"], ["ACC03", "1"], ["ACC04", "1"], ["ACC05", "1"], ["ACC06", "1"], ["ACC07", "1"], ["ACC08", "1"], ["ACC09", "1"], ["ACC10", "1"]]
```

**Case 6**

```
Input:    accounts = [["ACC1", "100"]]
Input:    transactions = []
Expected: []
```

**Case 7**

```
Input:    accounts = []
Input:    transactions = [["T1", "ACC1", "ACC2", "50"]]
Expected: []
```
