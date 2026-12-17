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

## 推荐算法

**把边长统一成短边和长边，只保存两类边各自的最大值**

每个矩形可独立旋转，也不必同时装进盒子。将短边对短边、长边对长边，就得到单个矩形能放入的充要条件。所有矩形都满足时，两种边长的最大值也分别满足，哪怕它们来自不同矩形。

设共有 n 条操作，其中 q 条查询。总时间 O(n)，每次处理时间 O(1)，额外空间 O(1)，结果空间 O(q)。

## 伪代码

```text
先数出查询次数并分配答案数组，最大短边和最大长边都置零
按原顺序处理操作，把给出的两边分别记作短边和长边
    保存矩形时，用它的短边更新最大短边，用长边更新最大长边
    查询盒子时，比较最大短边是否不超过盒子短边，最大长边是否不超过盒子长边
        两项都满足才记真，尚未保存矩形时也为真
只返回各次查询的布尔结果
```

## Solution

```java
import java.util.*;

class Solution {
    public boolean[] processOperations(int[][] operations) {
        int queryCount = 0;
        for (int[] op : operations) {
            if (op[0] == 1) {
                queryCount = queryCount + 1;
            }
        }

        boolean[] results = new boolean[queryCount];
        int maxSmallSide = 0;
        int maxLargeSide = 0;
        int writeIndex = 0;

        for (int[] op : operations) {
            int small = Math.min(op[1], op[2]);
            int large = Math.max(op[1], op[2]);

            if (op[0] == 0) {
                maxSmallSide = Math.max(maxSmallSide, small);
                maxLargeSide = Math.max(maxLargeSide, large);
            } else {
                boolean fits = maxSmallSide <= small && maxLargeSide <= large;
                results[writeIndex] = fits;
                writeIndex = writeIndex + 1;
            }
        }

        return results;
    }
}
```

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
