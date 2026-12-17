# Minimum Steps to Reorder Layers

| Field | Value |
| --- | --- |
| Company | Expedia |
| Difficulty | EASY |
| Topics | ARRAY, GREEDY |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/expedia/coding-questions/69fff422574d87bc4900732e/practice?questionId=69fff432574d87bc4900732f |

## Problem

You are given two integer arrays `current` and `desired`, both of length `n`, representing two orderings of the same `n` neural network layers.

Starting from the arrangement `current`, you may repeatedly perform the following operation: Remove the last layer of the array and insert it at any position in the remaining array, including the beginning or the end.

Return the **minimum** number of operations required to transform `current` into `desired`. It is guaranteed that `desired` is always reachable.

**Constraints:**
- 1 ≤ `n` ≤ 2 × 10<sup>5</sup>
- `current` and `desired` contain the same `n` distinct integers.

**Example 1:**
> **Input:** current = [2, 1, 3, 5, 4], desired = [2, 4, 1, 5, 3]
> **Output:** 2
> **Explanation:** Remove 4 (the last layer) and insert it before 1 to get [2, 4, 1, 3, 5]. Then remove 5 and insert it after 1 to get [2, 4, 1, 5, 3].

**Example 2:**
> **Input:** current = [1, 2, 3], desired = [1, 2, 3]
> **Output:** 0

**Example 3:**
> **Input:** current = [1, 5, 2, 3, 4], desired = [1, 2, 3, 4, 5]
> **Output:** 3

## 推荐算法

**在目标下标中找原序列最长的严格递增前缀**

每次只能取走末层，没动过的层必然是原序列的一个前缀，它们在目标中的相对顺序不能变。反过来，保留这样的前缀后，可以从末尾逐层取出剩下的层，按目标次序插进已安排的部分，每层只需移动一次。

设共有 n 层。建立目标下标表并扫描原顺序的平均时间 O(n)，空间 O(n)。

## 伪代码

```text
按目标数组建立「层编号 → 目标下标」的表
上次匹配的下标设为 -1，保留长度置零
从原数组开头逐层查目标下标
    若本次下标不大于上次，立即停止，不能跳过中间层再继续保留
    否则记下本次下标，并给保留长度加一
返回总层数减去保留长度
```

## Solution

```java
import java.util.*;

class Solution {
    public int getMinSteps(int[] current, int[] desired) {
        int n = current.length;

        Map<Integer, Integer> targetIndex = new HashMap<>();
        for (int i = 0; i < n; i++) {
            targetIndex.put(desired[i], i);
        }

        // Count the longest prefix of current whose positions in desired are strictly increasing.
        int matched = 0;
        int lastPos = -1;
        for (int i = 0; i < n; i++) {
            int pos = targetIndex.get(current[i]);
            if (pos > lastPos) {
                lastPos = pos;
                matched = matched + 1;
            } else {
                break;
            }
        }

        return n - matched;
    }
}
```

## Signature

```java
public int getMinSteps(int[] current, int[] desired)
```

## Test cases

**Case 1**

```
Input:    current = [2, 1, 3, 5, 4]
Input:    desired = [2, 4, 1, 5, 3]
Expected: 2
```

**Case 2**

```
Input:    current = [1, 2, 3]
Input:    desired = [1, 2, 3]
Expected: 0
```

**Case 3**

```
Input:    current = [1, 5, 2, 3, 4]
Input:    desired = [1, 2, 3, 4, 5]
Expected: 3
```

**Case 4**

```
Input:    current = [1, 2, 3, 4]
Input:    desired = [4, 3, 2, 1]
Expected: 3
```

**Case 5**

```
Input:    current = [1, 2, 100, 3, 4, 5, 6, 7, 8, 9]
Input:    desired = [1, 2, 3, 4, 5, 6, 7, 8, 9, 100]
Expected: 7
```

**Case 6**

```
Input:    current = [7, 14, 21, 28, 35, 42, 49]
Input:    desired = [7, 14, 21, 28, 49, 35, 42]
Expected: 1
```

**Case 7**

```
Input:    current = [5]
Input:    desired = [5]
Expected: 0
```

**Case 8**

```
Input:    current = [1, 2, 3, 4, 5]
Input:    desired = [1, 2, 3, 5, 4]
Expected: 1
```
