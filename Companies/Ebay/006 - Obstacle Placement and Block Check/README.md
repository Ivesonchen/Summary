# Obstacle Placement and Block Check

| Field | Value |
| --- | --- |
| Company | Ebay |
| Difficulty | MEDIUM |
| Topics | DESIGN, SORTING |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/ebay/coding-questions/6a1e2de18b879849ebc10899/practice?questionId=6a1e2e688b879849ebc1089e |

## Problem

*(This question is a variation of the LeetCode question [3161. Block Placement Queries](https://leetcode.com/problems/block-placement-queries/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a list of operations on an infinite number line of non-negative integer positions. Each operation is one of two types:

- `[1, x]`: Place an obstacle at position `x`.
- `[2, x, size]`: Block check.  Checks whether any obstacle exists in the range `[x - size, x - 1]` (exactly `size` consecutive positions). Appends `"1"` to the result if the range is clear, or `"0"` if at least one obstacle is present. Position `x` itself is **not** included in the checked range. Block checks are read-only and do not modify the obstacle state.

Process all operations in order and return the concatenated results of all block check operations as a binary string. If there are no block check operations, return an empty string. Duplicate obstacle placements at the same position are idempotent.

**Constraints:**
- 1 ≤ `operations.size()` ≤ 10<sup>4</sup>
- For type `1`: 0 ≤ `x` ≤ 10<sup>9</sup>
- For type `2`: 1 ≤ `size` ≤ `x` ≤ 10<sup>9</sup>

**Example 1:**
> **Input:** operations = [[1, 2], [1, 5], [2, 5, 2], [2, 6, 3], [2, 2, 1], [2, 3, 2]]
> **Output:** "1010"
> **Explanation:** After placing obstacles at positions 2 and 5:
> - [2, 5, 2] checks positions [3, 4]. There is no obstacle in this range, so append "1".
> - [2, 6, 3] checks positions [3, 5]. Position 5 contains an obstacle, so append "0".
> - [2, 2, 1] checks positions [1, 1]. There is no obstacle in this range, so append "1".
> - [2, 3, 2] checks positions [1, 2]. Position 2 contains an obstacle, so append "0".
> The final result is "1010".

**Example 2:**
> **Input:** operations = [[1, 3], [1, 7], [1, 10], [2, 3, 2], [2, 7, 4], [2, 10, 3], [2, 11, 1]]
> **Output:** "1000"

**Example 3:**
> **Input:** operations = [[1, 5], [2, 6, 2], [1, 3], [2, 4, 2], [2, 6, 3], [2, 6, 1], [2, 10, 4]]
> **Output:** "00001"

## Signature

```java
public String processOperations(List<List<Integer>> operations)
```

## Test cases

**Case 1**

```
Input:    operations = [[1, 2], [1, 5], [2, 5, 2], [2, 6, 3], [2, 2, 1], [2, 3, 2]]
Expected: "1010"
```

**Case 2**

```
Input:    operations = [[1, 3], [1, 7], [1, 10], [2, 3, 2], [2, 7, 4], [2, 10, 3], [2, 11, 1]]
Expected: "1000"
```

**Case 3**

```
Input:    operations = [[1, 5], [2, 6, 2], [1, 3], [2, 4, 2], [2, 6, 3], [2, 6, 1], [2, 10, 4]]
Expected: "00001"
```

**Case 4**

```
Input:    operations = [[1, 5], [2, 5, 3], [2, 5, 2], [2, 6, 2]]
Expected: "110"
```

**Case 5**

```
Input:    operations = [[1, 3], [1, 3], [1, 3], [2, 4, 2], [2, 4, 1]]
Expected: "00"
```

**Case 6**

```
Input:    operations = [[1, 5], [1, 10]]
Expected: ""
```

**Case 7**

```
Input:    operations = [[1, 5], [2, 1, 1], [2, 3, 3], [2, 6, 1]]
Expected: "110"
```
