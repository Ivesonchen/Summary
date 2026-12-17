# Customer Service Rating

| Field | Value |
| --- | --- |
| Company | Atlassian |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, SORTING |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/atlassian/coding-questions/68c87695df5a6365aa774b1d/practice?questionId=68c87699df5a6365aa774b1e |

## Problem

A customer service platform wants to track and analyze the monthly performance of its support agents based on customer feedback. Every feedback rating is associated with an `agentId`, a `score`, and a `month`.

Your task is to implement a system to record these ratings and report each agent's general average score and average score of a specific month, sorted by performance.

Implement the `CustomerSupportSystem` class:

* `CustomerSupportSystem()` Initializes a new instance of the rating system.

* `void addRating(String agentId, int score, String month)` Records a new rating with the given `agentId`, `score`, and `month`.

  * `agentId`: The unique identifier for the support agent.
  * `score`: Integer value from 1 to 5 (inclusive).
  * `month`: Timestamp in `"YYYY-MM"` format (e.g., `"2024-01"`).

* `List<List<String>> getAgentAverageRatings()` Return a list of all agents who received at least one rating across all periods, along with their average score (calculated using all of their ratings).
  * Each element of the result is a list of two strings: the agent's ID and their average score formatted to exactly **one digit after the decimal point** (e.g., `"4.5"`, `"3.0"`, `"5.0"`), even if the average is an integer.
  * The list should be sorted by average score from high to low.
  * If two agents have the same average score, sort them lexicographically by `agentId` in ascending order.

* `List<List<String>> getAgentAverageMonthRatings(String month)`  Return a list of all agents who received at least one rating in the specified `month`, along with their average score for that month.
  * Each element of the result is a list of two strings: the agent's ID and their average score for that month, formatted to exactly **one digit after the decimal point** (e.g., `"4.5"`, `"3.0"`, `"5.0"`), even if the average is an integer.
  * The list should be sorted by average score from high to low.
  * If two agents have the same average score, sort them lexicographically by `agentId` in ascending order.

**Constraints:**

* `$$1$$` ≤ number of ratings ≤ `$$10^5$$`
* `$$1$$` ≤ `score` ≤ `$$5$$`
* `month` is always in `"YYYY-MM"` format

**Example:**
> **Input:**
> ["CustomerSupportSystem", "addRating", "addRating", "addRating", "addRating", "addRating", "addRating", "addRating", "addRating", "addRating", "addRating", "addRating", "getAgentAverageMonthRatings", "getAgentAverageMonthRatings", "getAgentAverageRatings"]
>
> [[], ["A1", 5, "2024-01"], ["A1", 4, "2024-01"], ["A2", 2, "2024-01"], ["A2", 3, "2024-01"], ["A2", 2, "2024-01"], ["A3", 5, "2024-01"], ["A1", 2, "2024-02"], ["A1", 3, "2024-02"], ["A2", 4, "2024-02"], ["A3", 1, "2024-02"], ["A3", 2, "2024-02"], ["2024-01"], ["2024-02"], []]
>
> **Output:**
> [null, null, null, null, null, null, null, null, null, null, null, [["A3", "5.0"], ["A1", "4.5"], ["A2", "2.3"]], [["A2", "4.0"], ["A1", "2.5"], ["A3", "1.5"]], [["A1", "3.5"], ["A2", "2.8"], ["A3", "2.7"]]]
>
> **Explanation:**
>
> * `CustomerSupportSystem system = new CustomerSupportSystem();`
> * `system.addRating("A1", 5, "2024-01");` // Adds 5 for agent A1 (Jan).
> * `system.addRating("A1", 4, "2024-01");` // Adds 4 for agent A1 (Jan).
> * `system.addRating("A2", 2, "2024-01");` // Adds 2 for agent A2 (Jan).
> * `system.addRating("A2", 3, "2024-01");` // Adds 3 for agent A2 (Jan).
> * `system.addRating("A2", 2, "2024-01");` // Adds 2 for agent A2 (Jan).
> * `system.addRating("A3", 5, "2024-01");` // Adds 5 for agent A3 (Jan).
> * `system.addRating("A1", 2, "2024-02");` // Adds 2 for agent A1 (Feb).
> * `system.addRating("A1", 3, "2024-02");` // Adds 3 for agent A1 (Feb).
> * `system.addRating("A2", 4, "2024-02");` // Adds 4 for agent A2 (Feb).
> * `system.addRating("A3", 1, "2024-02");` // Adds 1 for agent A3 (Feb).
> * `system.addRating("A3", 2, "2024-02");` // Adds 2 for agent A3 (Feb).
> * `system.getAgentAverageMonthRatings("2024-01");` // Returns [["A3", "5.0"], ["A1", "4.5"], ["A2", "2.3"]].
> * `system.getAgentAverageMonthRatings("2024-02");` // Returns [["A2", "4.0"], ["A1", "2.5"], ["A3", "1.5"]].
> * `system.getAgentAverageRatings();` // Returns [["A1", "3.5"], ["A2", "2.8"], ["A3", "2.7"]].

## 推荐算法

**同步维护总评与月评的分数和及次数**

每条评分在总榜和当月榜各贡献一次，用总分除以总次数才能让每条评价权重相同。排序时用交叉相乘比较真实平均分。例如 3.04 与 3.00 虽然都显示 3.0，前者仍应排在前面。只在输出时四舍五入。

有 a 位客服、b 个不同的月份与客服组合，某次榜单有 r 人。新增评分平均时间 O(1)，查榜时间 O(r log(r + 1) + 1)，存储空间 O(a + b)，查榜另用 O(r)。

## 伪代码

```text
建立按客服统计的总表，以及按月份、客服统计的月表
录入评分时，在两张表的对应记录上同时累加分数和次数
查总榜就选总表，查月榜只选指定月份，月份不存在就返回空列表
对选中表里的客服排序
    比较甲总分乘乙次数与乙总分乘甲次数，较大的平均分在前
    两个乘积相等时，编号字典序较小的在前
按排名把平均分四舍五入到十分位，返回 [客服编号, 一位小数的分数] 列表
```

## Solution

```java
import java.util.*;

public class CustomerSupportSystem {
    private static class Rating {
        long sum;
        int count;

        void add(int score) {
            sum += score;
            count++;
        }

        String display() {
            long tenths = (10 * sum + count / 2) / count;
            return tenths / 10 + "." + tenths % 10;
        }
    }

    private final Map<String, Rating> all = new HashMap<>();
    private final Map<String, Map<String, Rating>> monthly = new HashMap<>();

    public void addRating(String agentId, int score, String month) {
        all.computeIfAbsent(agentId, id -> new Rating()).add(score);
        monthly.computeIfAbsent(month, m -> new HashMap<>())
                .computeIfAbsent(agentId, id -> new Rating()).add(score);
    }

    public List<List<String>> getAgentAverageRatings() {
        return rank(all);
    }

    public List<List<String>> getAgentAverageMonthRatings(String month) {
        return rank(monthly.getOrDefault(month, Map.of()));
    }

    private List<List<String>> rank(Map<String, Rating> ratings) {
        List<String> ids = new ArrayList<>(ratings.keySet());
        ids.sort((a, b) -> {
            Rating x = ratings.get(a), y = ratings.get(b);
            int order = Long.compare(y.sum * x.count, x.sum * y.count);
            return order != 0 ? order : a.compareTo(b);
        });
        List<List<String>> result = new ArrayList<>();
        for (String id : ids) result.add(List.of(id, ratings.get(id).display()));
        return result;
    }
}
```

## Signature

```java
public void addRating(String agentId, int score, String month)
public List<List<String>> getAgentAverageRatings()
public List<List<String>> getAgentAverageMonthRatings(String month)
```

## Test cases

**Case 1**

```
# CustomerSupportSystem
Expected: null
# addRating
Input:    agentId = "A1"
Input:    score = 5
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "A1"
Input:    score = 4
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "A2"
Input:    score = 2
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "A2"
Input:    score = 3
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "A2"
Input:    score = 2
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "A3"
Input:    score = 5
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "A1"
Input:    score = 2
Input:    month = "2024-02"
Expected: null
# addRating
Input:    agentId = "A1"
Input:    score = 3
Input:    month = "2024-02"
Expected: null
# addRating
Input:    agentId = "A2"
Input:    score = 4
Input:    month = "2024-02"
Expected: null
# addRating
Input:    agentId = "A3"
Input:    score = 1
Input:    month = "2024-02"
Expected: null
# addRating
Input:    agentId = "A3"
Input:    score = 2
Input:    month = "2024-02"
Expected: null
# getAgentAverageMonthRatings
Input:    month = "2024-01"
Expected: [["A3", "5.0"], ["A1", "4.5"], ["A2", "2.3"]]
# getAgentAverageMonthRatings
Input:    month = "2024-02"
Expected: [["A2", "4.0"], ["A1", "2.5"], ["A3", "1.5"]]
# getAgentAverageRatings
Expected: [["A1", "3.5"], ["A2", "2.8"], ["A3", "2.7"]]
```

**Case 2**

```
# CustomerSupportSystem
Expected: null
# addRating
Input:    agentId = "Agent1"
Input:    score = 5
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent1"
Input:    score = 4
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent1"
Input:    score = 3
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent2"
Input:    score = 2
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent2"
Input:    score = 3
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent2"
Input:    score = 2
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent3"
Input:    score = 4
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent3"
Input:    score = 5
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent1"
Input:    score = 2
Input:    month = "2024-02"
Expected: null
# addRating
Input:    agentId = "Agent2"
Input:    score = 4
Input:    month = "2024-02"
Expected: null
# addRating
Input:    agentId = "Agent2"
Input:    score = 5
Input:    month = "2024-02"
Expected: null
# addRating
Input:    agentId = "Agent4"
Input:    score = 3
Input:    month = "2024-02"
Expected: null
# addRating
Input:    agentId = "Agent4"
Input:    score = 4
Input:    month = "2024-02"
Expected: null
# addRating
Input:    agentId = "Agent4"
Input:    score = 2
Input:    month = "2024-02"
Expected: null
# getAgentAverageMonthRatings
Input:    month = "2024-01"
Expected: [["Agent3", "4.5"], ["Agent1", "4.0"], ["Agent2", "2.3"]]
# getAgentAverageMonthRatings
Input:    month = "2024-02"
Expected: [["Agent2", "4.5"], ["Agent4", "3.0"], ["Agent1", "2.0"]]
# getAgentAverageRatings
Expected: [["Agent3", "4.5"], ["Agent1", "3.5"], ["Agent2", "3.2"], ["Agent4", "3.0"]]
```

**Case 3**

```
# CustomerSupportSystem
Expected: null
# addRating
Input:    agentId = "Agent1"
Input:    score = 1
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent1"
Input:    score = 2
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent1"
Input:    score = 3
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent2"
Input:    score = 2
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent2"
Input:    score = 3
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent2"
Input:    score = 3
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent3"
Input:    score = 1
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent3"
Input:    score = 2
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent3"
Input:    score = 4
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent1"
Input:    score = 1
Input:    month = "2024-02"
Expected: null
# addRating
Input:    agentId = "Agent1"
Input:    score = 2
Input:    month = "2024-02"
Expected: null
# addRating
Input:    agentId = "Agent2"
Input:    score = 5
Input:    month = "2024-02"
Expected: null
# addRating
Input:    agentId = "Agent3"
Input:    score = 1
Input:    month = "2024-02"
Expected: null
# addRating
Input:    agentId = "Agent3"
Input:    score = 1
Input:    month = "2024-02"
Expected: null
# addRating
Input:    agentId = "Agent3"
Input:    score = 1
Input:    month = "2024-02"
Expected: null
# getAgentAverageMonthRatings
Input:    month = "2024-01"
Expected: [["Agent2", "2.7"], ["Agent3", "2.3"], ["Agent1", "2.0"]]
# getAgentAverageMonthRatings
Input:    month = "2024-02"
Expected: [["Agent2", "5.0"], ["Agent1", "1.5"], ["Agent3", "1.0"]]
# getAgentAverageRatings
Expected: [["Agent2", "3.3"], ["Agent1", "1.8"], ["Agent3", "1.7"]]
```

**Case 4**

```
# CustomerSupportSystem
Expected: null
# addRating
Input:    agentId = "Charlie"
Input:    score = 2
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Charlie"
Input:    score = 3
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Charlie"
Input:    score = 4
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Alice"
Input:    score = 1
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Alice"
Input:    score = 2
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Alice"
Input:    score = 4
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Bob"
Input:    score = 2
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Bob"
Input:    score = 3
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Bob"
Input:    score = 4
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Zebra"
Input:    score = 4
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Zebra"
Input:    score = 2
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Alice"
Input:    score = 4
Input:    month = "2024-02"
Expected: null
# addRating
Input:    agentId = "Alice"
Input:    score = 5
Input:    month = "2024-02"
Expected: null
# addRating
Input:    agentId = "Bob"
Input:    score = 1
Input:    month = "2024-02"
Expected: null
# addRating
Input:    agentId = "Bob"
Input:    score = 2
Input:    month = "2024-02"
Expected: null
# getAgentAverageMonthRatings
Input:    month = "2024-01"
Expected: [["Bob", "3.0"], ["Charlie", "3.0"], ["Zebra", "3.0"], ["Alice", "2.3"]]
# getAgentAverageMonthRatings
Input:    month = "2024-02"
Expected: [["Alice", "4.5"], ["Bob", "1.5"]]
# getAgentAverageRatings
Expected: [["Alice", "3.2"], ["Charlie", "3.0"], ["Zebra", "3.0"], ["Bob", "2.4"]]
```

**Case 5**

```
# CustomerSupportSystem
Expected: null
# getAgentAverageMonthRatings
Input:    month = "2024-01"
Expected: []
# getAgentAverageRatings
Expected: []
# addRating
Input:    agentId = "Agent1"
Input:    score = 1
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent1"
Input:    score = 2
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent1"
Input:    score = 3
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent1"
Input:    score = 2
Input:    month = "2024-03"
Expected: null
# addRating
Input:    agentId = "Agent1"
Input:    score = 3
Input:    month = "2024-03"
Expected: null
# addRating
Input:    agentId = "Agent1"
Input:    score = 1
Input:    month = "2024-03"
Expected: null
# addRating
Input:    agentId = "Agent2"
Input:    score = 1
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent2"
Input:    score = 3
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent2"
Input:    score = 2
Input:    month = "2024-01"
Expected: null
# addRating
Input:    agentId = "Agent2"
Input:    score = 4
Input:    month = "2024-02"
Expected: null
# addRating
Input:    agentId = "Agent2"
Input:    score = 5
Input:    month = "2024-02"
Expected: null
# getAgentAverageMonthRatings
Input:    month = "2024-01"
Expected: [["Agent1", "2.0"], ["Agent2", "2.0"]]
# getAgentAverageMonthRatings
Input:    month = "2024-04"
Expected: []
# getAgentAverageRatings
Expected: [["Agent2", "3.0"], ["Agent1", "2.0"]]
```
