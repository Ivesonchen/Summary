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
