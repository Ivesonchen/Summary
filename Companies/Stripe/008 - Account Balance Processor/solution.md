# Account Balance Processor

| Field | Value |
| --- | --- |
| Company | Stripe |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/stripe/coding-questions/69810d31f8f2604d5eecfff3/practice?questionId=69810d3cf8f2604d5eecfff4 |

## Problem

Digital payment providers receive a stream of transaction logs that must be consolidated into account statements. Each log is passed as a string with four comma-separated fields:

* `transaction_id`: Unique identifier for the transaction (e.g., `"txn_001"`).
* `account_id`: Non-empty string representing the wallet, customer, or business account (e.g., `"user_A"`, `"company_X"`).
* `amount`: Integer, positive for deposit (credit) and negative for withdrawal (debit).
* `timestamp`: Integer, which may not be in chronological order.

Given a list of such strings, `transactions`, your goal is to calculate the **final balance** for every account after applying all transactions in **chronological order** (by `timestamp`).

Return a JSON object, where:

* The top-level key must be `"balances"`.
* The value is an object where each key is an `account_id` with a **non-zero** balance, and the value is the final integer balance.

**Constraints:**

* 1 ≤ `transactions.length` ≤ 10<sup>5</sup>
* Each transaction is a valid, four-field comma-separated string as described above.
* All `amount` values are integers within the 32-bit signed range.
* No two transactions for the **same** account share the **same** timestamp.
* Each `transaction_id` is unique.
* The `account_id` and `transaction_id` are non-empty strings.

**Example 1:**

> **Input:** transactions = ["txn_01,user_A,1000,1",
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"txn_02,user_A,500,2",
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"txn_03,company_X,400,3",
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"txn_04,company_X,-400,4"]
> **Output:** { "balances": { "user_A": 1500 } }
> **Explanation:** "user_A" receives two deposits: 1000 and 500, ending with 1500. "company_X" has a deposit of 400 and a withdrawal of 400, resulting in zero, and is excluded from the output.

**Example 2:**

> **Input:** transactions = ["txn_05,alice,200,1", "txn_06,bob,300,2", "txn_07,alice,100,3"]
> **Output:** { "balances": { "alice": 300, "bob": 300 } }

**Example 3:**

> **Input:** transactions = ["txn_08,acc1,5000,10",
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"txn_09,acc2,-1500,5",
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"txn_10,acc1,-2000,15",
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"txn_11,acc3,7500,20",
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"txn_12,acc2,2000,8",
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"txn_13,acc1,-1500,12",
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"txn_14,acc3,-3000,25",
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"txn_15,acc4,10000,30",
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"txn_16,acc2,-500,18",
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"txn_17,acc4,-10000,35",
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"txn_18,acc1,500,22"]
> **Output:** { "balances": { "acc1": 2000, "acc3": 4500 } }

## 推荐算法

**按时间排序流水，用长整数分账户记账**

先还原交易顺序，再把每笔带符号的金额加到账户余额。单笔金额能装进 int，不代表十万笔的和也能装下，因此用 long 记账。只在最终结算时去掉归零账户，保留负余额。

流水数 n，输入共 L 个字符。解析与哈希汇总平均时间 O(L)，计入排序总时间 O(L + n log n)，空间 O(L + n)。

## 伪代码

```text
把每条流水拆成交易号、账户、带符号金额和时间戳
将交易按时间戳数值从小到大排列
依次读取交易
    账户首次出现时余额按 0 计
    用长整数把本笔金额加到该账户，负数自然扣减
删去最终余额恰为 0 的条目
以 balances 为唯一外层键返回余额表，即使内表为空也保留该键
```

## Solution

```java
import java.util.*;

record Transaction(String txnId, String accountId, int amount, int timestamp) {}

public class Solution {
    public Map<String, Object> processTransactions(List<String> transactions) {
        List<Transaction> parsed = new ArrayList<>();
        for (String transaction : transactions) {
            String[] fields = transaction.split(",");
            parsed.add(new Transaction(fields[0], fields[1], Integer.parseInt(fields[2]),
                                       Integer.parseInt(fields[3])));
        }
        parsed.sort(Comparator.comparingInt(Transaction::timestamp));
        Map<String, Long> balances = new HashMap<>();
        for (Transaction txn : parsed) {
            balances.merge(txn.accountId(), (long) txn.amount(), Long::sum);
        }
        balances.values().removeIf(value -> value == 0);
        Map<String, Object> result = new HashMap<>();
        result.put("balances", balances);
        return result;
    }
}
```
