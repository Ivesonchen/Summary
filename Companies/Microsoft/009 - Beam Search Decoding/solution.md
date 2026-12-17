# Beam Search Decoding

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6a4d607660d5cca82da2fdb7/practice?questionId=6a4d607d60d5cca82da2fdb8 |

## Problem

You are implementing a simplified decoding step for a language model. At each time step, the model produces scores for several candidate tokens, and greedy sampling selects the highest-scoring token at every time step independently, without considering any other time step.

Given `scores`, where `scores[i][j]` is the score for token `j` at time step `i`, return a sequence containing the index of the **highest-scoring** token at each time step. If two tokens tie for the highest score at the same time step, choose the **smaller** token index.

**Constraints:**
- 1 ≤ `scores.size()` ≤ 100
- 1 ≤ `scores[i].size()` ≤ 100
- `$$-10^6$$` ≤ `scores[i][j]` ≤ `$$10^6$$`
- `scores[i][j]` may be a non-integer (floating-point) value.

**Example 1:**
> **Input:** scores = [[0.1, 0.7, 0.2], [0.5, 0.4, 0.1], [0.2, 0.2, 0.6]]
> **Output:** [1, 0, 2]
> **Explanation:** At the first time step, token 1 has the highest score (0.7), so it is selected. At the second time step, token 0 has the highest score (0.5), so it is selected. At the third time step, token 2 has the highest score (0.6), so it is selected.

**Example 2:**
> **Input:** scores = [[0.4, 0.9, 0.9], [2.0, 2.0, 1.5], [-1.0, 0.0, 0.0], [3.5, 3.5, 3.5]]
> **Output:** [1, 0, 1, 0]

**Example 3:**
> **Input:** scores = [[-5.0, -2.0, -3.0], [-1.5, -1.2], [-9.0, -4.0, -4.5]]
> **Output:** [1, 1, 1]

## 推荐算法

**逐时间步贪心选择第一个最高分的候选编号**

题目虽然以束搜索命名，这一问只要求每一步独立选词，不比较整条序列的累计分。用本行第一个分数作初值可以处理全负分。按下标递增检查，只有严格更高才替换，就会保留平局中最小的编号。

有 t 个时间步，共 S 个分数。按列表可常数时间随机访问计，时间 O(S)，额外空间 O(1)，结果空间 O(t)。

## 伪代码

```text
准备空的编号序列，按时间顺序读取每一行分数
    先把本行下标 0 和它的分数记作当前最佳
    从下标 1 开始逐个比较本行剩余候选
        若得分严格更高，更新最佳分数和编号，相同则保持原编号
    把本行最佳编号追加到序列
返回编号序列，不返回分数本身
```

## Solution

```java
import java.util.*;

class Solution {
    public List<Integer> greedyDecode(List<List<Double>> scores) {
        List<Integer> result = new ArrayList<>();

        for (List<Double> stepScores : scores) {
            int bestToken = 0;
            double bestScore = stepScores.get(0);

            for (int token = 1; token < stepScores.size(); token++) {
                double score = stepScores.get(token);
                if (score > bestScore) {
                    bestScore = score;
                    bestToken = token;
                }
            }

            result.add(bestToken);
        }

        return result;
    }
}
```

## Signature

```java
public List<Integer> greedyDecode(List<List<Double>> scores)
```

## Test cases

**Case 1**

```
Input:    scores = [[0.1, 0.7, 0.2], [0.5, 0.4, 0.1], [0.2, 0.2, 0.6]]
Expected: [1, 0, 2]
```

**Case 2**

```
Input:    scores = [[0.4, 0.9, 0.9], [2, 2, 1.5], [-1, 0, 0], [3.5, 3.5, 3.5]]
Expected: [1, 0, 1, 0]
```

**Case 3**

```
Input:    scores = [[-5, -2, -3], [-1.5, -1.2], [-9, -4, -4.5]]
Expected: [1, 1, 1]
```

**Case 4**

```
Input:    scores = [[10]]
Expected: [0]
```

**Case 5**

```
Input:    scores = [[1, 1, 1], [0, 0], [-2, -2, -2, -2]]
Expected: [0, 0, 0]
```
