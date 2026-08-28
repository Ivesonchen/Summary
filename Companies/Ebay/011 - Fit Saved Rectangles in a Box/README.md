# Fit Saved Rectangles in a Box

| Field | Value |
| --- | --- |
| Company | Ebay |
| Difficulty | MEDIUM |
| Topics | ARRAY, SIMULATION |
| Interview stage | OA |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/ebay/coding-questions/6a18e1ebc81f779dc6a230e2/practice?questionId=6a18e226c81f779dc6a230e4 |

## Problem

You are processing a stream of operations on rectangles. Each operation either saves a new rectangle into a collection or asks whether every previously saved rectangle would fit inside a given box. Operations are processed from left to right.

You are given `operations`, an array where each entry has the form `[type, a, b]`:

- `[0, a, b]` saves a new rectangle of size `a × b` into the collection. 
- `[1, a, b]` asks whether **every** rectangle saved **before** this operation can fit **independently** inside a box of size `a × b`, where each rectangle may be **rotated** by 90 degrees before placement.

A rectangle of size `w × h` fits inside a box of size `A × B` when both rectangle sides are at most the matching box sides, either as-is (`w ≤ A` and `h ≤ B`) or after a 90-degree rotation (`h ≤ A` and `w ≤ B`). Edges touching the box still count as fitting. Return a boolean array whose `k`-th entry is the answer to the `k`-th query, in order. A query made before any save evaluates to `true`.

**Constraints:**
- 1 ≤ `operations.length` ≤ 10<sup>5</sup>
- `operations[i].length` = 3
- `operations[i][0]` ∈ {0, 1}
- 1 ≤ `operations[i][1]`, `operations[i][2]` ≤ 10<sup>5</sup>

**Example 1:**
> **Input:** operations = [[0, 1, 3], [0, 4, 2], [1, 3, 4], [1, 3, 2]]
> **Output:** [true, false]
> **Explanation:** After the first two operations, the saved rectangles are 1×3 and 4×2.
> - For query [1, 3, 4], the 1×3 rectangle fits as-is, and the 4×2 rectangle fits after rotating to 2×4. The answer is true.
> - For query [1, 3, 2], the 1×3 rectangle fits after rotating to 3×1, but the 4×2 rectangle cannot fit in either orientation. The answer is false.
>
> <img src="https://assets.hack2hire.com/post/6a18e1ebc81f779dc6a230e2/9c71171e-cfe3-48b9-b987-f3317e4a8def_20260611.webp" alt="" height="280"/>

**Example 2:**
> **Input:** operations = [[1, 5, 5], [0, 5, 5], [1, 5, 5], [0, 4, 6], [1, 5, 5], [1, 5, 6], [0, 1, 8], [1, 5, 6], [1, 8, 5]]
> **Output:** [true, true, false, true, false, true]

**Example 3:**
> **Input:** operations = [[0, 3, 4], [0, 3, 4], [0, 2, 3], [0, 1, 1], [1, 3, 4], [0, 5, 5], [1, 3, 4], [1, 5, 5], [1, 4, 6]]
> **Output:** [true, false, true, false]

## Signature

```java
public boolean[] processOperations(int[][] operations)
```

## Test cases

**Case 1**

```
Input:    operations = [[0, 1, 3], [0, 4, 2], [1, 3, 4], [1, 3, 2]]
Expected: [true, false]
```

**Case 2**

```
Input:    operations = [[1, 5, 5], [0, 5, 5], [1, 5, 5], [0, 4, 6], [1, 5, 5], [1, 5, 6], [0, 1, 8], [1, 5, 6], [1, 8, 5]]
Expected: [true, true, false, true, false, true]
```

**Case 3**

```
Input:    operations = [[0, 3, 4], [0, 3, 4], [0, 2, 3], [0, 1, 1], [1, 3, 4], [0, 5, 5], [1, 3, 4], [1, 5, 5], [1, 4, 6]]
Expected: [true, false, true, false]
```

**Case 4**

```
Input:    operations = [[0, 8, 2], [0, 3, 7], [1, 8, 4], [1, 2, 8]]
Expected: [true, false]
```

**Case 5**

```
Input:    operations = [[0, 4, 4], [0, 2, 6], [1, 4, 6], [1, 5, 5], [1, 6, 6], [1, 3, 8]]
Expected: [true, false, true, false]
```

**Case 6**

```
Input:    operations = [[0, 1, 1], [0, 2, 2], [0, 3, 3]]
Expected: []
```

**Case 7**

```
Input:    operations = [[1, 1, 1]]
Expected: [true]
```
