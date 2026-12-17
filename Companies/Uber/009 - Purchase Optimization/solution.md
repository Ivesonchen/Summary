# Purchase Optimization

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/69e93b29fbaf3da6418286ba/practice?questionId=69e93b39fbaf3da6418286bb |

## Problem

Alex is shopping at a mall with `n` cubicles in a row. Each cubicle sells exactly one item, and the prices are given in the non-decreasing array `prices`, where `prices[i]` is the price at cubicle `i + 1` (1-indexed). Alex can buy **at most one item** per cubicle.

You are given `q` queries, represented by two arrays `pos` and `amount` of length `q`. For each query `j`, Alex starts at cubicle `pos[j]` (1-indexed) and visits every cubicle from `pos[j]` to `n` in order. Return the **maximum** number of items Alex can buy for each query without exceeding a budget of `amount[j]`.

**Constraints:**
- 1 ≤ `n`, `q` ≤ `$$10^5$$`
- 1 ≤ `prices[i]` ≤ `$$10^4$$`
- `prices` is non-decreasing
- 1 ≤ `pos[j]` ≤ `n`
- 0 ≤ `amount[j]` ≤ `$$10^9$$`

**Example 1:**
> **Input:** prices = [3, 4, 5, 5, 7], pos = [2, 1, 5], amount = [10, 24, 5]
> **Output:** [2, 5, 0]
> **Explanation:**
> - For the first query, Alex starts at cubicle 2 and sees prices [4, 5, 5, 7]. Buying the two cheapest items costs 4 + 5 = 9 ≤ 10, but adding a third would cost 4 + 5 + 5 = 14 > 10, so the answer is 2.
> - For the second query, Alex can afford all 5 items (3 + 4 + 5 + 5 + 7 = 24).
> - For the third query, the only reachable item costs 7 > 5, so nothing can be bought.

**Example 2:**
> **Input:** prices = [2, 2, 2, 2, 2], pos = [3], amount = [4]
> **Output:** [2]

**Example 3:**
> **Input:** prices = [1, 1, 1, 100], pos = [4], amount = [50]
> **Output:** [0]

## 推荐算法

**用价格前缀和二分预算能覆盖的最远终点**

价格按摊位不降，想从起点以后买 k 件，最便宜的选择就是从起点连续买 k 件。正价格使连续购买的花费严格递增，找到预算内最远的右端，就得到最多件数。

摊位数 n，查询数 q。预处理时间 O(n)，每次查询时间 O(log(n + 1))，前缀表空间 O(n)，答案空间 O(q)。

## 伪代码

```text
设 P[0] 为 0，依次累加价格，令 P[i] 表示前 i 个摊位的总价
按顺序处理每次查询
    起点前的摊位数 l 为 pos 减一，前缀上限为 P[l] 加本次预算
    在 [l, n] 二分最大的 r，使 P[r] 不超过上限
        取偏右中点，买得起就保留中点及其右侧，否则退到中点之前
    把 r − l 加入答案，连第一件都买不起时为 0
返回所有查询的件数列表
```

## Solution

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {

    public List<Integer> findMaximumValue(List<Integer> prices, List<Integer> pos, List<Integer> amount) {
        int n = prices.size();
        int q = pos.size();

        int[] prefixSums = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            prefixSums[i] = prefixSums[i - 1] + prices.get(i - 1);
        }

        List<Integer> answer = new ArrayList<>();

        for (int j = 0; j < q; j++) {
            int leftIdx = pos.get(j) - 1;
            int targetSum = prefixSums[leftIdx] + amount.get(j);

            // Find farthest prefix index where prefixSums[idx] <= targetSum
            int low = leftIdx;
            int high = n;
            while (low < high) {
                int mid = low + (high - low + 1) / 2;
                if (prefixSums[mid] <= targetSum) {
                    low = mid;
                } else {
                    high = mid - 1;
                }
            }

            answer.add(low - leftIdx);
        }

        return answer;
    }
}
```

## Signature

```java
public List<Integer> findMaximumValue(List<Integer> prices, List<Integer> pos, List<Integer> amount)
```

## Test cases

**Case 1**

```
Input:    prices = [3, 4, 5, 5, 7]
Input:    pos = [2, 1, 5]
Input:    amount = [10, 24, 5]
Expected: [2, 5, 0]
```

**Case 2**

```
Input:    prices = [5]
Input:    pos = [1]
Input:    amount = [5]
Expected: [1]
```

**Case 3**

```
Input:    prices = [5]
Input:    pos = [1]
Input:    amount = [4]
Expected: [0]
```

**Case 4**

```
Input:    prices = [2, 2, 2, 2, 2]
Input:    pos = [3]
Input:    amount = [4]
Expected: [2]
```

**Case 5**

```
Input:    prices = [1, 2, 4, 8]
Input:    pos = [2]
Input:    amount = [6]
Expected: [2]
```

**Case 6**

```
Input:    prices = [1, 3, 3, 10]
Input:    pos = [2]
Input:    amount = [16]
Expected: [3]
```

**Case 7**

```
Input:    prices = [1, 1, 1, 100]
Input:    pos = [4]
Input:    amount = [50]
Expected: [0]
```

**Case 8**

```
Input:    prices = [10, 20, 30, 40, 50]
Input:    pos = [1, 2, 3, 5]
Input:    amount = [60, 90, 120, 100]
Expected: [3, 3, 3, 1]
```
