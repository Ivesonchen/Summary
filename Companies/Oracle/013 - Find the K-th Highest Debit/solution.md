# Find the K-th Highest Debit

| Field | Value |
| --- | --- |
| Company | Oracle |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/oracle/coding-questions/688e61fe8cf2da976a9c6902/practice?questionId=688e62068cf2da976a9c6903 |

## Problem

You are building analytics for a peer-to-peer lending platform that records every loan as a triplet: `[<borrower>, <lender>, <amount>]`. Here, `borrower` and `lender` are non-empty strings, and `amount` is a **string** representing a non-negative integer.

Define each person's **net debt** as the difference between the total amount they borrowed and the total amount they lent. A **positive** net debt means the person owes money overall.

Given the list `transactions` and an integer `k`, return the **k-th largest** **distinct** **positive** net debt among all participants. If fewer than `k` people have a net debt greater than `0`, return `-1`.

**Constraints:**

* 1 ≤ `transactions.length` ≤ 10⁵
* `borrower`, `lender` are strings of length ≤ 10
* 0 ≤ `amount` ≤ 10⁶ (given as a string)
* 1 ≤ `k` ≤ 10⁵

**Example 1:**

> **Input:** transactions = [["A", "B", "50"], ["C", "D", "30"], ["E", "F", "20"], ["B", "C", "10"], ["D", "E", "5"]], k = 2
> **Output:** 20
> **Explanation:**
>
> * A nets 50 (borrowed 50, lent 0)
> * B nets -40 (borrowed 10, lent 50)
> * C nets 20 (borrowed 30, lent 10)
> * D nets -40 (lent 40)
> * E nets 15 (borrowed 20, lent 5)
>   Distinct positive debts are [50, 20, 15]; the 2nd largest is 20.

**Example 2:**

> **Input:** transactions = [["A", "B", "10"], ["B", "C", "5"], ["C", "A", "3"]], k = 2
> **Output:** -1

**Example 3:**
> **Input:** transactions = [["A", "B", "50"], ["C", "D", "50"], ["E", "F", "30"]], k = 3
> **Output:** -1

## 推荐算法

**用长整数汇总每个人的净欠款，按不同正值降序取第 k 名**

每笔借款同时增加借款人的净欠款、减少出借人的净欠款。先结清同一个人的全部收支，再筛正数。按题意及并列示例排名的是不同金额，同额多人只占一个名次。十万笔金额累加可能超过 int。

设有 n 笔交易、u 名参与者、d 个不同正值。平均时间 O(n+u log(d+2)+min(k,d))，空间 O(u+d)。

## 伪代码

```text
建立每人净欠款表，未出现过的人从 0 开始
逐笔把金额读为长整数，给借款人加上该金额，给出借人减去该金额
遍历最终净欠款，只把正值放入降序有序集合，自动去重
从大到小每经过一个金额就将 k 减 1，减到 0 时返回当前金额
遍历完仍未找到就返回 −1；原 int 接口在金额越界时抛出算术异常
```

## Solution

```java
import java.util.*;

class Solution {
    public int kthHighestDebt(String[][] transactions, int k) {
        return Math.toIntExact(kthHighestDebtLong(transactions, k));
    }

    public long kthHighestDebtLong(String[][] transactions, int k) {
        Map<String, Long> net = new HashMap<>();
        for (String[] transaction : transactions) {
            long amount = Long.parseLong(transaction[2]);
            net.merge(transaction[0], amount, Long::sum);
            net.merge(transaction[1], -amount, Long::sum);
        }
        Set<Long> positive = new TreeSet<>(Comparator.reverseOrder());
        for (long debt : net.values()) {
            if (debt > 0) positive.add(debt);
        }
        for (long debt : positive) {
            if (--k == 0) return debt;
        }
        return -1;
    }
}
```

## Signature

```java
public int kthHighestDebt(String[][] transactions, int k)
```

## Test cases

**Case 1**

```
Input:    transactions = [["A", "B", "50"], ["C", "D", "30"], ["E", "F", "20"], ["B", "C", "10"], ["D", "E", "5"]]
Input:    k = 2
Expected: 20
```

**Case 2**

```
Input:    transactions = [["A", "B", "10"], ["B", "C", "5"], ["C", "A", "3"]]
Input:    k = 2
Expected: -1
```

**Case 3**

```
Input:    transactions = [["A", "B", "50"], ["C", "D", "50"], ["E", "F", "30"]]
Input:    k = 3
Expected: -1
```

**Case 4**

```
Input:    transactions = [["A", "B", "100"], ["C", "D", "100"], ["E", "F", "100"], ["G", "H", "50"]]
Input:    k = 2
Expected: 50
```

**Case 5**

```
Input:    transactions = [["A", "B", "100"], ["B", "C", "50"], ["C", "D", "10"]]
Input:    k = 5
Expected: -1
```

**Case 6**

```
Input:    transactions = [["A", "B", "40"], ["B", "A", "40"], ["C", "D", "10"], ["D", "C", "10"]]
Input:    k = 1
Expected: -1
```

**Case 7**

```
Input:    transactions = [["A", "B", "1000000"], ["B", "A", "1000000"], ["C", "D", "999999"]]
Input:    k = 1
Expected: 999999
```

**Case 8**

```
Input:    transactions = [["U0", "U100", "10000"], ["U1", "U101", "9900"], ["U2", "U102", "9800"], ["U3", "U103", "9700"], ["U4", "U104", "9600"], ["U5", "U105", "9500"], ["U6", "U106", "9400"], ["U7", "U107", "9300"], ["U8", "U108", "9200"], ["U9", "U109", "9100"], ["U10", "U110", "9000"], ["U11", "U111", "8900"], ["U12", "U112", "8800"], ["U13", "U113", "8700"], ["U14", "U114", "8600"], ["U15", "U115", "8500"], ["U16", "U116", "8400"], ["U17", "U117", "8300"], ["U18", "U118", "8200"], ["U19", "U119", "8100"], ["U20", "U120", "8000"], ["U21", "U121", "7900"], ["U22", "U122", "7800"], ["U23", "U123", "7700"], ["U24", "U124", "7600"], ["U25", "U125", "7500"], ["U26", "U126", "7400"], ["U27", "U127", "7300"], ["U28", "U128", "7200"], ["U29", "U129", "7100"], ["U30", "U130", "7000"], ["U31", "U131", "6900"], ["U32", "U132", "6800"], ["U33", "U133", "6700"], ["U34", "U134", "6600"], ["U35", "U135", "6500"], ["U36", "U136", "6400"], ["U37", "U137", "6300"], ["U38", "U138", "6200"], ["U39", "U139", "6100"], ["U40", "U140", "6000"], ["U41", "U141", "5900"], ["U42", "U142", "5800"], ["U43", "U143", "5700"], ["U44", "U144", "5600"], ["U45", "U145", "5500"], ["U46", "U146", "5400"], ["U47", "U147", "5300"], ["U48", "U148", "5200"], ["U49", "U149", "5100"], ["U50", "U150", "5000"], ["U51", "U151", "4900"], ["U52", "U152", "4800"], ["U53", "U153", "4700"], ["U54", "U154", "4600"], ["U55", "U155", "4500"], ["U56", "U156", "4400"], ["U57", "U157", "4300"], ["U58", "U158", "4200"], ["U59", "U159", "4100"], ["U60", "U160", "4000"], ["U61", "U161", "3900"], ["U62", "U162", "3800"], ["U63", "U163", "3700"], ["U64", "U164", "3600"], ["U65", "U165", "3500"], ["U66", "U166", "3400"], ["U67", "U167", "3300"], ["U68", "U168", "3200"], ["U69", "U169", "3100"], ["U70", "U170", "3000"], ["U71", "U171", "2900"], ["U72", "U172", "2800"], ["U73", "U173", "2700"], ["U74", "U174", "2600"], ["U75", "U175", "2500"], ["U76", "U176", "2400"], ["U77", "U177", "2300"], ["U78", "U178", "2200"], ["U79", "U179", "2100"], ["U80", "U180", "2000"], ["U81", "U181", "1900"], ["U82", "U182", "1800"], ["U83", "U183", "1700"], ["U84", "U184", "1600"], ["U85", "U185", "1500"], ["U86", "U186", "1400"], ["U87", "U187", "1300"], ["U88", "U188", "1200"], ["U89", "U189", "1100"], ["U90", "U190", "1000"], ["U91", "U191", "900"], ["U92", "U192", "800"], ["U93", "U193", "700"], ["U94", "U194", "600"], ["U95", "U195", "500"], ["U96", "U196", "400"], ["U97", "U197", "300"], ["U98", "U198", "200"], ["U99", "U199", "100"]]
Input:    k = 100
Expected: 100
```
