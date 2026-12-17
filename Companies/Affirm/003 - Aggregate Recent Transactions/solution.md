# Aggregate Recent Transactions

| Field | Value |
| --- | --- |
| Company | Affirm |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/affirm/coding-questions/6a629dc3190ed618c6e6b221/practice?questionId=6a629dc8190ed618c6e6b223 |

## Problem

A payment platform maintains transaction records and periodically generates a summary of its recently completed transactions.

Each `transactions[i]` contains five strings in this order: `[amount, merchantId, status, userId, startTime]`.

* `amount` is a decimal string representing the transaction amount.
* `merchantId` identifies the merchant associated with the transaction.
* `status` is `"COMPLETED"`, `"PENDING"`, or `"FAILED"`.
* `userId` identifies the user associated with the transaction.
* `startTime` is the transaction's start time.

The summary is generated relative to `currentTime`. The whole-hour difference between a transaction's `startTime` and `currentTime` is defined by the provided helper function `TimeUtils.hoursBetween(startTime, currentTime)`.

Only transactions with status `"COMPLETED"` and a whole-hour difference from `0` to `23`, inclusive, are part of the summary. Transactions with any other status, or whose hour difference falls outside this range, are ignored.

Qualifying transactions are grouped by `merchantId` and whole-hour difference. If multiple qualifying transactions belong to the same merchant and have the same hour difference, their amounts are added together.

Return a JSON-like object from each merchant ID to another map containing its qualifying hour differences and the corresponding total transaction amounts. Merchants with no qualifying transactions are not included. The order of keys in both maps does not matter.

**Constraints:**

- 0 ≤ `transactions.length` ≤ 10<sup>5</sup>.
- All transaction fields are non-empty strings.
- 1 ≤ `amount` ≤ 10<sup>9</sup>.
- Every `startTime` and `currentTime` is valid for `TimeUtils.hoursBetween`.
- The total amount in every merchant-hour group fits in a signed 32-bit integer.

**Example 1:**

> **Input:** transactions = [["20", "M1", "COMPLETED", "U1", "2025-12-01 01:00"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["5", "M1", "COMPLETED", "U2", "2025-12-01 02:00"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["100", "M1", "PENDING", "U3", "2025-12-01 03:00"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["7", "M2", "COMPLETED", "U4", "2025-12-01 23:00"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["9", "M2", "COMPLETED", "U5", "2025-11-30 23:00"]],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;currentTime = "2025-12-02 00:00"
> **Output:** {"M1": {22: 5, 23: 20}, "M2": {1: 7}}
> **Explanation:** The two completed transactions for "M1" have hour differences of 23 and 22, so they are included in separate groups. The pending transaction is excluded. For "M2", the transaction with an hour difference of 1 qualifies, while the transaction with an hour difference of 25 is outside the allowed range.

**Example 2:**

> **Input:** transactions = [["10", "M1", "COMPLETED", "U1", "2026-01-10 08:00"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["15", "M1", "COMPLETED", "U2", "2026-01-10 08:00"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["30", "M1", "FAILED", "U3", "2026-01-10 07:00"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["40", "M1", "COMPLETED", "U4", "2026-01-09 12:00"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["50", "M2", "COMPLETED", "U5", "2026-01-10 13:00"]],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;currentTime = "2026-01-10 12:00"
> **Output:** {"M1": {4: 25}}

**Example 3:**

> **Input:** transactions = [["8", "M1", "COMPLETED", "U1", "2026-03-05 10:00"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["9", "M1", "COMPLETED", "U2", "2026-03-04 11:00"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["10", "M1", "COMPLETED", "U3", "2026-03-04 10:00"]],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;currentTime = "2026-03-05 10:00"
> **Output:** {"M1": {0: 8, 23: 9}}

## 推荐算法

**按商家和距今的整小时数分桶**

先判断一笔交易有没有资格进入统计，再决定放进哪一个桶。题目以给定函数算出的完整小时数为准，不能用钟表上显示的小时直接相减，否则跨日时会分错组。

设 n 为记录数，b 为实际出现的商家与小时组合数。固定长度时间格式下平均时间 O(n)，结果空间 O(b)。

## 伪代码

```text
准备「商家 → 各小时金额」的空表
扫描每笔交易，状态不是 COMPLETED 就跳过
    按时间函数计算开始时间到当前时间的整小时差 h
    若 h 不在 0 至 23 之间，跳过这笔记录
    找到或创建商家的统计表，把金额累加到第 h 桶
返回统计表，未发生合格交易的商家不占一行
```

## Solution

```java
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

/* This is a provided API class. */
class TimeUtils {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static int hoursBetween(String earlierTime, String laterTime) {
        LocalDateTime earlier = LocalDateTime.parse(earlierTime, FORMATTER);
        LocalDateTime later = LocalDateTime.parse(laterTime, FORMATTER);
        return (int) ChronoUnit.HOURS.between(earlier, later);
    }
}

class Solution {
    public Map<String, Map<Integer, Integer>> aggregateTransactions(String[][] transactions, String currentTime) {
        Map<String, Map<Integer, Integer>> result = new HashMap<>();

        for (String[] transaction : transactions) {
            String status = transaction[2];

            if (!"COMPLETED".equals(status)) {
                continue;
            }

            String startTime = transaction[4];
            int diff = TimeUtils.hoursBetween(startTime, currentTime);
            if (diff < 0 || diff > 23) {
                continue;
            }

            int amount = Integer.parseInt(transaction[0]);
            String merchantId = transaction[1];
            Map<Integer, Integer> byHour = result.get(merchantId);
            if (byHour == null) {
                byHour = new HashMap<>();
                result.put(merchantId, byHour);
            }

            byHour.put(diff, byHour.getOrDefault(diff, 0) + amount);
        }

        return result;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");
        String currentTime = "2025-12-02 00:00";

        String[][] transactions = {
                {"20", "M1", "COMPLETED", "U1", "2025-12-01 01:00"},
                {"5", "M1", "COMPLETED", "U2", "2025-12-01 02:00"},
                {"100", "M1", "PENDING", "U3", "2025-12-01 03:00"},
                {"7", "M2", "COMPLETED", "U4", "2025-12-01 23:00"},
                {"9", "M2", "COMPLETED", "U5", "2025-11-30 23:00"}
        };

        System.out.println(new Solution().aggregateTransactions(
                transactions, currentTime));
        // Expected: {"M1": {22: 5, 23: 20}, "M2": {1: 7}}
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");
        String currentTime = "2026-01-10 12:00";

        String[][] transactions = {
                {"10", "M1", "COMPLETED", "U1", "2026-01-10 08:00"},
                {"15", "M1", "COMPLETED", "U2", "2026-01-10 08:00"},
                {"30", "M1", "FAILED", "U3", "2026-01-10 07:00"},
                {"40", "M1", "COMPLETED", "U4", "2026-01-09 12:00"},
                {"50", "M2", "COMPLETED", "U5", "2026-01-10 13:00"}
        };

        System.out.println(new Solution().aggregateTransactions(
                transactions, currentTime));
        // Expected: {"M1": {4: 25}}
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");
        String currentTime = "2026-03-05 10:00";

        String[][] transactions = {
                {"8", "M1", "COMPLETED", "U1", "2026-03-05 10:00"},
                {"9", "M1", "COMPLETED", "U2", "2026-03-04 11:00"},
                {"10", "M1", "COMPLETED", "U3", "2026-03-04 10:00"}
        };

        System.out.println(new Solution().aggregateTransactions(
                transactions, currentTime));
        // Expected: {"M1": {0: 8, 23: 9}}
    }

    private static void test4() {
        System.out.println("===== Test 4 =====");
        String currentTime = "2025-12-02 00:00";

        String[][] transactions = {
                {"12", "M1", "PENDING", "U1", "2025-12-01 23:00"},
                {"18", "M2", "FAILED", "U2", "2025-12-01 22:00"}
        };

        System.out.println(new Solution().aggregateTransactions(
                transactions, currentTime));
        // Expected: {}
    }

    private static void test5() {
        System.out.println("===== Test 5 =====");
        String currentTime = "2025-12-02 00:00";

        String[][] transactions = {
                {"5", "M1", "COMPLETED", "U1", "2025-12-01 22:00"},
                {"7", "M2", "COMPLETED", "U2", "2025-12-01 22:00"},
                {"11", "M1", "COMPLETED", "U3", "2025-12-01 18:00"},
                {"13", "M2", "COMPLETED", "U4", "2025-12-01 22:00"},
                {"17", "M3", "COMPLETED", "U5", "2025-12-01 18:00"}
        };

        System.out.println(new Solution().aggregateTransactions(
                transactions, currentTime));
        // Expected: {"M1": {2: 5, 6: 11}, "M2": {2: 20}, "M3": {6: 17}}
    }
}
```
