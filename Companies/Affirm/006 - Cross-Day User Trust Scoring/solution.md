# Cross-Day User Trust Scoring

| Field | Value |
| --- | --- |
| Company | Affirm |
| Difficulty | MEDIUM |
| Topics | STRING, MATH |
| Interview stage | SCREENING |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/affirm/coding-questions/6897b2e8a543d38b79706c98/practice?questionId=6897c08aa543d38b79706ca6 |

## Problem

Design a purchase analyzer that builds a two-day per-user history and scores new purchases.

Implement the `PurchaseAnalyzer` class:

* `PurchaseAnalyzer(List<List<String>> day1Logs, List<List<String>> day2Logs)` Initializes the analyzer with two days of logs. Each log row is `[date, userId, orderType, amount]`, where `amount` is a string but parseable to a number. History is built **only** from these two days.

* `List<String> crossDayDiverseUsers()` Return the **lexicographically sorted** list of user IDs that meets the following reqirements:

  * Appear on both days of logs.
  * Have at least **two distinct** `orderType` values across the two days combined.

* `int trustScore(String userId, String orderType, double amount)` Compute and return an integer trust score in `[0, 100]` for a new purchase, as the sum of two components:

  * **Order-type component (0 to 50):** If the user has ever made a purchase of this order type in the two-day history, award the full `50` points. Otherwise, award `0` points.
  * **Amount component (0 to 50):** Look at the smallest and largest amounts the user has spent across the two days.
     - If the new amount falls within this historical range, award the full `50` points.
    - If it is above or below the range, measure how far it strays from the closest bound in percentage terms. For every full ten percent beyond that bound, deduct `10` points from the `50`-point baseline. This component never goes below zero.
    - If the user has no history, award zero for this part.

**Constraints:**
- 1 ≤ `day1Logs.length`, `day2Logs.length` ≤ `$$10^{\text{5}}$$`
- 0 < `amount`
- All input strings are non-empty.

**Example**

> **Input:**
> \["PurchaseAnalyzer", "crossDayDiverseUsers", "trustScore", "trustScore", "trustScore", "trustScore", "trustScore"]
>
> \[\[\[\["2025-08-01","u1","web","100"], \["2025-08-01","u1","app","120"], \["2025-08-01","u2","web","50"], \["2025-08-01","u3","phone","200"], \["2025-08-01","u4","web","80"]],[\["2025-08-02","u1","web","110"], \["2025-08-02","u2","web","60"], \["2025-08-02","u2","phone","70"], \["2025-08-02","u3","phone","190"], \["2025-08-02","u5","app","40"]]], \[], \["u1","app",115.0], \["u2","web",95.0], \["u3","web",210.0], \["u4","web",70.0], \["u2","app",60.0]]
>
> **Output:**
> \[null, \["u1", "u2"], 100, 70, 50, 90, 50]
>
> **Explanation:**
>
> * `PurchaseAnalyzer pa = new PurchaseAnalyzer(day1Logs, day2Logs);`
> * `pa.crossDayDiverseUsers();` // Return \["u1", "u2"]. Both appear on both days and have ≥ 2 distinct order types across the two days combined.
> * `pa.trustScore("u1","app",115.0);` // Return 100. Order type seen before (+50) and amount within "u1" range \[100, 120] (+50).
> * `pa.trustScore("u2","web",95.0);`  // Return 70. Type seen (+50); 95 exceeds max = 70 by 25 ⇒ 25 / 70 ≈ 35.7% ⇒ floor to 3 steps ⇒ in-range score 50 - 30 = 20; total 70.
> * `pa.trustScore("u3","web",210.0);` // Return 50. Type unseen (+0); "u3" range is \[190,200]; 210 is only 5% over ⇒ floor to 0 steps ⇒ in-range score 50.
> * `pa.trustScore("u4","web",70.0);`  // Return 90. Type seen (+50); 70 is 10 below min score (80) ⇒ 10 / 80 = 12.5% ⇒ 1 step ⇒ in-range score 50 - 10 = 40; total 90.
> * `pa.trustScore("u2","app",60.0);`  // Return 50. Type unseen (+0); amount within "u2" range \[50, 70] ⇒ in-range score +50.

## 推荐算法

**用两天的用户交集查活跃度，用历史区间给新订单打分**

是否跨天出现取决于两份用户集合，而购买类型和金额的范围要合并两天的数据。为每个人只记下类型集合、最低和最高金额，查询时就不必重放日志。用十进制数算满 10% 的档数，避免把 0.10 到 0.11 的涨幅误判成不足一档。

设日志数为 n、不同用户数为 u、输出人数为 k。建表平均时间 O(n)，筛选排序时间 O(u + k log k)，单次评分平均时间 O(1)，存储历史摘要的空间 O(n)。

## 伪代码

```text
逐日读取日志，登记当天用户，同时更新该用户的类型集合和金额上下界
取两天用户的交集，查询多样用户时仅保留至少有两种类型的人，按编号排序
评分时，若没有历史，返回 0
    类型曾经出现得 50 分，否则得 0 分
    金额先得 50 分；落在区间外时，按最近边界计算相对偏差
    扣分档数 ← 偏差金额乘 10 再整除最近的边界金额，最多 5 档
    每档扣 10 分，金额分最低为 0
返回类型分与金额分之和，不把这次查询计入历史
```

## Solution

```java
import java.math.BigDecimal;
import java.util.*;

class PurchaseAnalyzer {
    private static class History {
        final Set<String> types = new HashSet<>();
        BigDecimal low, high;
    }

    private final Map<String, History> history = new HashMap<>();
    private final Set<String> both;

    public PurchaseAnalyzer(List<List<String>> day1Logs, List<List<String>> day2Logs) {
        both = ingest(day1Logs);
        both.retainAll(ingest(day2Logs));
    }

    private Set<String> ingest(List<List<String>> logs) {
        Set<String> users = new HashSet<>();
        for (List<String> row : logs) {
            String id = row.get(1);
            users.add(id);
            History h = history.computeIfAbsent(id, k -> new History());
            h.types.add(row.get(2));
            BigDecimal amount = new BigDecimal(row.get(3));
            h.low = h.low == null ? amount : h.low.min(amount);
            h.high = h.high == null ? amount : h.high.max(amount);
        }
        return users;
    }

    public List<String> crossDayDiverseUsers() {
        return both.stream().filter(id -> history.get(id).types.size() >= 2).sorted().toList();
    }

    public int trustScore(String userId, String orderType, double amount) {
        History h = history.get(userId);
        if (h == null) return 0;
        int typeScore = h.types.contains(orderType) ? 50 : 0;
        BigDecimal value = BigDecimal.valueOf(amount);
        BigDecimal bound = value.max(h.low).min(h.high);
        BigDecimal steps = value.subtract(bound).abs().movePointRight(1).divideToIntegralValue(bound);
        int penalty = steps.min(BigDecimal.valueOf(5)).intValueExact() * 10;
        return typeScore + 50 - penalty;
    }
}
```

## Signature

```java
public List<String> crossDayDiverseUsers()
public int trustScore(String userId, String orderType, double amount)
```

## Test cases

**Case 1**

```
# PurchaseAnalyzer
Input:    arg0 = [["2025-08-01", "u1", "web", "100.0"], ["2025-08-01", "u1", "app", "120.0"], ["2025-08-01", "u2", "web", "50.0"], ["2025-08-01", "u3", "phone", "200.0"], ["2025-08-01", "u4", "web", "80.0"]]
Input:    arg1 = [["2025-08-02", "u1", "web", "110.0"], ["2025-08-02", "u2", "web", "60.0"], ["2025-08-02", "u2", "phone", "70.0"], ["2025-08-02", "u3", "phone", "190.0"], ["2025-08-02", "u5", "app", "40.0"]]
Expected: null
# crossDayDiverseUsers
Expected: ["u1", "u2"]
# trustScore
Input:    userId = "u1"
Input:    orderType = "app"
Input:    amount = 115
Expected: 100
# trustScore
Input:    userId = "u2"
Input:    orderType = "web"
Input:    amount = 95
Expected: 70
# trustScore
Input:    userId = "u3"
Input:    orderType = "web"
Input:    amount = 210
Expected: 50
# trustScore
Input:    userId = "u4"
Input:    orderType = "web"
Input:    amount = 70
Expected: 90
# trustScore
Input:    userId = "u2"
Input:    orderType = "app"
Input:    amount = 60
Expected: 50
```

**Case 2**

```
# PurchaseAnalyzer
Input:    arg0 = [["2025-09-01", "u1", "web", "150.0"], ["2025-09-01", "u1", "app", "180.0"], ["2025-09-01", "u2", "web", "55.0"], ["2025-09-01", "u2", "phone", "70.0"], ["2025-09-01", "u3", "phone", "300.0"], ["2025-09-01", "u4", "app", "250.0"], ["2025-09-01", "u5", "web", "100.0"], ["2025-09-01", "u6", "web", "500.0"], ["2025-09-01", "u6", "app", "450.0"]]
Input:    arg1 = [["2025-09-02", "u1", "web", "160.0"], ["2025-09-02", "u2", "web", "65.0"], ["2025-09-02", "u2", "phone", "90.0"], ["2025-09-02", "u3", "phone", "310.0"], ["2025-09-02", "u4", "app", "250.0"], ["2025-09-02", "u6", "app", "480.0"]]
Expected: null
# crossDayDiverseUsers
Expected: ["u1", "u2", "u6"]
# trustScore
Input:    userId = "u1"
Input:    orderType = "app"
Input:    amount = 210
Expected: 90
# trustScore
Input:    userId = "u2"
Input:    orderType = "web"
Input:    amount = 44
Expected: 80
# trustScore
Input:    userId = "u3"
Input:    orderType = "web"
Input:    amount = 210
Expected: 20
# trustScore
Input:    userId = "u4"
Input:    orderType = "app"
Input:    amount = 300
Expected: 80
# trustScore
Input:    userId = "u6"
Input:    orderType = "web"
Input:    amount = 800
Expected: 50
```

**Case 3**

```
# PurchaseAnalyzer
Input:    arg0 = [["2025-10-01", "u7", "web", "100.0"], ["2025-10-01", "u7", "app", "200.0"], ["2025-10-01", "u8", "web", "300.0"], ["2025-10-01", "u9", "app", "90.0"], ["2025-10-01", "u10", "phone", "100.0"], ["2025-10-01", "u11", "web", "50.0"]]
Input:    arg1 = [["2025-10-02", "u7", "phone", "180.0"], ["2025-10-02", "u7", "web", "220.0"], ["2025-10-02", "u8", "web", "330.0"], ["2025-10-02", "u10", "phone", "100.0"], ["2025-10-02", "u11", "app", "90.0"], ["2025-10-02", "u11", "phone", "55.0"]]
Expected: null
# crossDayDiverseUsers
Expected: ["u11", "u7"]
# trustScore
Input:    userId = "u7"
Input:    orderType = "app"
Input:    amount = 245
Expected: 90
# trustScore
Input:    userId = "u7"
Input:    orderType = "phone"
Input:    amount = 160
Expected: 100
# trustScore
Input:    userId = "u10"
Input:    orderType = "phone"
Input:    amount = 90
Expected: 90
# trustScore
Input:    userId = "u11"
Input:    orderType = "kiosk"
Input:    amount = 60
Expected: 50
# trustScore
Input:    userId = "u8"
Input:    orderType = "web"
Input:    amount = 297
Expected: 100
```
