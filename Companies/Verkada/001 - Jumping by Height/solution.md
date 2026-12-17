# Jumping by Height

| Field | Value |
| --- | --- |
| Company | Verkada |
| Difficulty | HARD |
| Topics | SIMULATION, HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/verkada/coding-questions/6a14d6957b0582b352787fa7/practice?questionId=6a14d69a7b0582b352787fa8 |

## Problem

You are standing on a one-dimensional array `nums` at a starting position `index`. You also have an internal value called `currentHeight`, which is initialized to `nums[index]`. From there, you attempt to traverse the array by jumping between indices.

For each jump:

- The first jump goes to the **left**. After every successful jump, the direction flips between **left** and **right**.
- In the current direction, you must land on the **nearest** index `i` such that `nums[i] == currentHeight + 1`.
- The current index itself is never a valid landing target.
- After a successful jump, update `currentHeight = currentHeight + x`. This update is based on the previous `currentHeight`, not on `nums[i]` at the landing position.
- If no valid landing index exists in the current direction, the traversal stops.

Return the final index where the traversal stops. This may be the starting `index` if the first jump is not possible.

**Constraints:**
- 1 ≤ `nums.length` ≤ 10<sup>5</sup>
- 0 ≤ `nums[i]` ≤ 10<sup>4</sup>
- 0 ≤ `index` < `nums.length`
- 1 ≤ `x` ≤ 10<sup>4</sup>

**Example 1:**
> **Input:** nums = [3, 5, 1, 4, 2, 5, 6], index = 4, x = 1
> **Output:** 6
> **Explanation:** Starting at index 4 with currentHeight = 2 and direction = left, the traversal jumps along the sequence 4 → 0 → 3 → 1 → 6, with currentHeight growing 2 → 3 → 4 → 5 → 6. After landing at index 6, the next required target is 7, which no index holds, so the traversal stops at index 6.

**Example 2:**
> **Input:** nums = [3, 5, 1, 4, 2, 6], index = 4, x = 2
> **Output:** 1

**Example 3:**
> **Input:** nums = [5], index = 0, x = 1
> **Output:** 0

## 推荐算法

**按高度建立有序下标集合，交替查找前驱和后继**

每步先由内部高度决定目标值，再在这个值的下标集合中找最近的左邻或右邻。落点的数组值只用于匹配，下一轮内部高度必须从旧高度加 x 得到。x 为正，所以不会反复寻找同一高度。

数组长度 n，成功跳跃 j 次。建表和跳跃总时间 O((n + j) log(n + 1))，空间 O(n)，其中 j 不超过不同高度数。

## 伪代码

```text
把每个数组值对应的全部下标放进有序集合
当前位置取给定起点，内部高度取起点值，初始方向向左
反复查找内部高度加一对应的下标集合
    若集合不存在，停止
    向左就找严格小于当前位置的最大下标，向右就找严格大于它的最小下标
    若该方向没有候选，停止
    移到选中的下标，内部高度加 x，再翻转方向
返回最后停留的下标
```

## Solution

```java
import java.util.*;

class Solution {
    public int finalIndex(int[] nums, int index, int x) {
        // Store all indices for each value in sorted order.
        Map<Integer, TreeSet<Integer>> valueToIndices = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            TreeSet<Integer> bucket = valueToIndices.get(nums[i]);
            if (bucket == null) {
                bucket = new TreeSet<>();
                valueToIndices.put(nums[i], bucket);
            }
            bucket.add(i);
        }

        int currentIndex = index;
        int currentHeight = nums[index];
        boolean goingLeft = true;

        while (true) {
            int target = currentHeight + 1;
            TreeSet<Integer> candidates = valueToIndices.get(target);
            if (candidates == null) {
                break;
            }

            // Pick the closest valid index in the current direction.
            Integer nextIndex;
            if (goingLeft) {
                nextIndex = candidates.lower(currentIndex);
            } else {
                nextIndex = candidates.higher(currentIndex);
            }

            if (nextIndex == null) {
                break;
            }

            currentIndex = nextIndex;

            // Update from the previous currentHeight
            currentHeight = currentHeight + x;
            goingLeft = !goingLeft;
        }

        return currentIndex;
    }
}
```

## Signature

```java
public int finalIndex(int[] nums, int index, int x)
```

## Test cases

**Case 1**

```
Input:    nums = [3, 5, 1, 4, 2, 5, 6]
Input:    index = 4
Input:    x = 1
Expected: 6
```

**Case 2**

```
Input:    nums = [3, 5, 1, 4, 2, 6]
Input:    index = 4
Input:    x = 2
Expected: 1
```

**Case 3**

```
Input:    nums = [5]
Input:    index = 0
Input:    x = 1
Expected: 0
```

**Case 4**

```
Input:    nums = [3, 4, 5]
Input:    index = 0
Input:    x = 1
Expected: 0
```

**Case 5**

```
Input:    nums = [5, 3, 4]
Input:    index = 1
Input:    x = 1
Expected: 1
```

**Case 6**

```
Input:    nums = [3, 2, 3, 1, 3]
Input:    index = 3
Input:    x = 1
Expected: 2
```

**Case 7**

```
Input:    nums = [2, 4, 2, 1, 3]
Input:    index = 3
Input:    x = 1
Expected: 1
```

**Case 8**

```
Input:    nums = [3, 5, 2, 1, 4]
Input:    index = 3
Input:    x = 2
Expected: 4
```
