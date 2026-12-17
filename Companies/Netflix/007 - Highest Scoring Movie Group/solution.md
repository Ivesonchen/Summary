# Highest Scoring Movie Group

| Field | Value |
| --- | --- |
| Company | Netflix |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/netflix/coding-questions/68f5af2ca269f53ea0eff89f/practice?questionId=68f5af31a269f53ea0eff8a0 |

## Problem

You are building a movie recommendation system. Given a **source movie** that a user has liked, you are provided with:
- An array of similarity scores, where `similarityScores[i]` is the similarity between the source movie and target movie `i`.
- A list of groups, where each group is a list of target movie IDs.
- An integer `k`, representing the number of top movies to consider within each group.

Your task is to rank the groups based on their scores. The score of a group is calculated by selecting the top `k` highest similarity scores among the movies in the group and summing them. If a group contains fewer than `k` movies, use **all** its available scores.

Return the index of the group with the **highest** score. If there are multiple groups with the same highest score, return the smallest index.

**Constraints:**

* 1 ≤ `similarityScores.length` ≤ `$$10^5$$`
* 1 ≤ `groups.length` ≤ `$$10^4$$`
* 0 ≤ `similarityScores[i]` ≤ 1

**Example 1:**

> **Input:** similarityScores = [0.3, 0.2, 0.1, 0.4, 0.5], groups = [[1, 2, 4], [0, 3]], k = 2
> **Output:** 0
> **Explanation:**
> - Group 0 has scores [0.2, 0.1, 0.5], top 2 are [0.5, 0.2], sum is 0.7
>  - Group 1 has scores [0.3, 0.4], top 2 are [0.4, 0.3], sum is 0.7
>
>  Both tie, but the smallest index is 0.

**Example 2:**

> **Input:** similarityScores = [0.1, 0.7, 0.8, 0.6], groups = [[1, 2], [0, 3]], k = 1
> **Output:** 0

**Example 3:**

> **Input:** similarityScores = [0.1, 0.3, 0.2, 0.9, 0.8], groups = [[0, 1, 2], [3, 4]], k = 2
> **Output:** 1

## 推荐算法

**每组用小顶堆保留最高的 k 个分数，按十进制求和比较**

堆满时丢弃最小项，剩下的就是当前最高的 k 项。直接累加浮点数会让相同分数因相加顺序不同而失去平局。按输入分数的十进制表示相加，只在严格更高时换组，就能保留最小组号。

设组数为 g，各组共列出 m 个电影编号。按固定精度输入和随机访问列表计，时间 O(g+m log(k+2))，额外空间 O(k+1)。

## 伪代码

```text
按下标从小到大考察电影组，初始无最佳组
每组准备一个空的小顶堆
    通过电影编号查出相似度并放入堆中
    每次插入后若超过 k 项，移除最小项
    将堆中分数按十进制相加，不足 k 项就用全组
    若还没有最佳组，或本组总分严格更高，记录总分和组下标
返回最佳组下标
```

## Solution

```java
import java.math.BigDecimal;
import java.util.*;

class Solution {
    public int bestGroupIndex(double[] similarityScores, List<List<Integer>> groups, int k) {
        int bestIdx = -1;
        BigDecimal bestScore = null;
        for (int idx = 0; idx < groups.size(); idx++) {
            PriorityQueue<Double> top = new PriorityQueue<>();
            for (int movieId : groups.get(idx)) {
                top.offer(similarityScores[movieId]);
                if (top.size() > k) top.poll();
            }
            BigDecimal sum = BigDecimal.ZERO;
            for (double score : top) sum = sum.add(BigDecimal.valueOf(score));
            if (bestScore == null || sum.compareTo(bestScore) > 0) {
                bestScore = sum;
                bestIdx = idx;
            }
        }
        return bestIdx;
    }
}
```

## Signature

```java
public int bestGroupIndex(double[] similarityScores, List<List<Integer>> groups, int k)
```

## Test cases

**Case 1**

```
Input:    similarityScores = [0.3, 0.2, 0.1, 0.4, 0.5]
Input:    groups = [[1, 2, 4], [0, 3]]
Input:    k = 2
Expected: 0
```

**Case 2**

```
Input:    similarityScores = [0.1, 0.7, 0.8, 0.6]
Input:    groups = [[1, 2], [0, 3]]
Input:    k = 1
Expected: 0
```

**Case 3**

```
Input:    similarityScores = [0.1, 0.3, 0.2, 0.9, 0.8]
Input:    groups = [[0, 1, 2], [3, 4]]
Input:    k = 2
Expected: 1
```

**Case 4**

```
Input:    similarityScores = [0.1, 0.2, 0.3]
Input:    groups = [[2]]
Input:    k = 1
Expected: 0
```

**Case 5**

```
Input:    similarityScores = [0.5, 0.5, 0.1, 0.1]
Input:    groups = [[0, 2], [1, 3]]
Input:    k = 1
Expected: 0
```

**Case 6**

```
Input:    similarityScores = [0.8, 0.8, 0.7, 0.6, 0.5]
Input:    groups = [[0, 2, 4], [1, 3, 4]]
Input:    k = 2
Expected: 0
```

**Case 7**

```
Input:    similarityScores = [0.1, 0.2, 0.3, 0.4, 0.5, 0.6, 0.7, 0.8, 0.9]
Input:    groups = [[0, 1, 2, 3], [4, 5, 6, 7], [0, 4, 8, 1, 5]]
Input:    k = 3
Expected: 1
```

**Case 8**

```
Input:    similarityScores = [0.15, 0.25, 0.35, 0.45, 0.55, 0.65, 0.75, 0.85]
Input:    groups = [[0, 1, 2, 3], [4, 5, 6, 7], [0, 2, 4, 6, 7]]
Input:    k = 4
Expected: 1
```

**Case 9**

```
Input:    similarityScores = [0.05, 0.1, 0.15, 0.2, 0.25, 0.3, 0.35, 0.4, 0.45, 0.5, 0.55, 0.6]
Input:    groups = [[0, 1, 2, 3, 4, 5, 6], [5, 6, 7, 8, 9, 10, 11], [0, 2, 4, 6, 8, 10]]
Input:    k = 7
Expected: 1
```

**Case 10**

```
Input:    similarityScores = [0.333, 0.334, 0.335, 0.666, 0.667, 0.668, 0.999, 1]
Input:    groups = [[0, 1, 2], [3, 4, 5], [6, 7]]
Input:    k = 3
Expected: 1
```
