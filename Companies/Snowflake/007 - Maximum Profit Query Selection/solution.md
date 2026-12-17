# Maximum Profit Query Selection

| Field | Value |
| --- | --- |
| Company | Snowflake |
| Difficulty | EASY |
| Topics | GREEDY |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/snowflake/coding-questions/69bdad561cbff60a929beab1/practice?questionId=69bdad5c1cbff60a929beab2 |

## Problem

You are optimizing query execution for a virtual data warehouse. There are `n` different types of queries available, each with a fixed execution time and profit. You can choose **exactly one** query type and run it repeatedly within a time limit of `k` minutes. Your goal is to select the query type that **maximizes** total profit.

The selected query type can be executed multiple times (as many as fit within `k` minutes). Each query type has a fixed execution time (in minutes) and a fixed profit per execution. If multiple query types yield the same **maximum** profit, select the one with the **smallest** index.

Return both the maximum profit achievable and the index of the optimal query type. If no query can be executed within the time limit, return `[0, -1]`.

**Constraints:**
- 1 ≤ `queries.length` ≤ `$$10^4$$`
- `queries[i].length` = 2
- `queries[i]` = `[executionTime_i, profit_i]`
- 1 ≤ `executionTime_i` ≤ `$$10^5$$`
- 1 ≤ `profit_i` ≤ `$$10^4$$`
- 1 ≤ `k` ≤ `$$10^5$$`
- The maximum total profit will not exceed `$$2^{31} - 1$$`

**Example 1:**
> **Input:** queries = [[3, 10], [2, 8], [5, 20]], k = 10
> **Output:** [40, 1]
> **Explanation:** For each query type, we calculate the total profit within 10 minutes:
> - Query 0: executes 3 times (10/3=3), earning 3×10=30
> - Query 1: executes 5 times (10/2=5), earning 5×8=40 ← maximum
> - Query 2: executes 2 times (10/5=2), earning 2×20=40 ← same maximum
>
> Both Query 1 and Query 2 achieve the maximum profit of 40. Since Query 1 has a smaller index, we return [40, 1].

**Example 2:**
> **Input:** queries = [[5, 7]], k = 5
> **Output:** [7, 0]

**Example 3:**
> **Input:** queries = [[6, 100], [7, 200]], k = 5
> **Output:** [0, -1]

## 推荐算法

**逐种试算整次执行能赚多少，严格变好才换方案**

只能反复执行一种查询，剩余时间不足一次就没有收益。单次利润都为正，选定类型后必然是执行尽可能多次最划算。按下标升序比较总利润，平局不替换自然保留最小下标。

设查询类型有 n 种。时间 O(n)，额外空间 O(1)。

## 伪代码

```text
令最高利润为 0，最优下标为 −1
按下标从小到大检查查询类型
    用总分钟数 k 整除单次耗时，得到能完整执行的次数
    总利润为完整次数乘单次利润
    只有总利润严格更高时，才同时更新最高利润和最优下标
返回 [最高利润，最优下标]，没有能执行的查询就得到 [0, −1]
```

## Solution

```java
import java.util.*;

class Solution {
    public int[] maxProfitQuery(int[][] queries, int k) {
        if (queries == null || queries.length == 0) {
            return new int[]{0, -1};
        }

        int bestProfit = 0;
        int bestIndex = -1;

        for (int i = 0; i < queries.length; i++) {
            int time = queries[i][0];
            int profitPerRun = queries[i][1];

            int runs = k / time;
            int totalProfit = runs * profitPerRun;

            if (totalProfit > bestProfit) {
                bestProfit = totalProfit;
                bestIndex = i;
            }
        }

        if (bestProfit == 0) {
            return new int[]{0, -1};
        }

        return new int[]{bestProfit, bestIndex};
    }
}
```

## Signature

```java
public int[] maxProfitQuery(int[][] queries, int k)
```

## Test cases

**Case 1**

```
Input:    queries = [[3, 10], [2, 8], [5, 20]]
Input:    k = 10
Expected: [40, 1]
```

**Case 2**

```
Input:    queries = [[5, 7]]
Input:    k = 5
Expected: [7, 0]
```

**Case 3**

```
Input:    queries = [[6, 100], [7, 200]]
Input:    k = 5
Expected: [0, -1]
```

**Case 4**

```
Input:    queries = [[2, 5], [4, 10]]
Input:    k = 8
Expected: [20, 0]
```

**Case 5**

```
Input:    queries = [[3, 4], [2, 3]]
Input:    k = 4
Expected: [6, 1]
```

**Case 6**

```
Input:    queries = [[1, 10000]]
Input:    k = 100000
Expected: [1000000000, 0]
```

**Case 7**

```
Input:    queries = [[10, 1], [3, 2]]
Input:    k = 3
Expected: [2, 1]
```

**Case 8**

```
Input:    queries = [[5, 2], [4, 1], [2, 5]]
Input:    k = 6
Expected: [15, 2]
```
