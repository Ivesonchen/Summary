# Minimum Operations to Sort by Rotate and Flip

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | HARD |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/6a32d62365569fa70cc7eba2/practice?questionId=6a32d62c65569fa70cc7eba3 |

## Problem

Given an integer array `arr` of `n` **distinct** integers, you have exactly two operations available, each counted as one step:

- **Rotate**: Move the first element to the end of the array. For example, `[a, b, c, d]` becomes `[b, c, d, a]`.
- **Flip**: Reverse the entire array. For example, `[a, b, c, d]` becomes `[d, c, b, a]`.

You may apply these operations in any order and any number of times. Return the **minimum** number of steps to sort `arr` in **non-decreasing** order, or `-1` if it is not possible to reach the sorted order using these operations.

**Constraints:**
- 1 ≤ `n` ≤ 8
- `$$-10^4$$` ≤ `arr[i]` ≤ `$$10^4$$`

**Example 1:**
> **Input:** arr = [3, 2, 1]
> **Output:** 1
> **Explanation:** Applying Flip once transforms [3, 2, 1] into [1, 2, 3], which is sorted.

**Example 2:**
> **Input:** arr = [2, 1, 4, 3]
> **Output:** 3

**Example 3:**
> **Input:** arr = [2, 1, 3]
> **Output:** 2

## 推荐算法

**把排列当作状态，用广度优先搜索找最少步数**

每次左旋和整体翻转的代价都是一步，按层遍历时第一次见到升序排列就能确定最短距离。两种操作只能产生原排列及其逆序的循环移位，因此状态数至多为 2n，不必考虑所有 n! 种排列。

设元素数 n，以固定宽度整数计。每种状态的复制和判重耗时 O(n)，总时间 O(n²)，队列及已访问状态空间 O(n²)。

## 伪代码

```text
复制并排序得到目标排列，若已经相同就返回 0
将原排列标记并放入队列，步数从 0 开始
每扩大一层，步数加一，只处理上一层的所有排列
    分别生成一次左旋和一次整体翻转的结果
    若结果等于目标，返回本层步数
    其余结果只把第一次出现的排列加入队列
队列用尽仍未命中，返回 −1
```

## Solution

```java
import java.util.*;

class Solution {
    public int minSteps(int[] arr) {
        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        String start = Arrays.toString(arr);
        String target = Arrays.toString(sorted);

        if (start.equals(target)) {
            return 0;
        }

        Queue<int[]> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        queue.offer(arr.clone());
        visited.add(start);
        int steps = 0;

        // BFS over array states, expanding one operation level at a time
        while (!queue.isEmpty()) {
            steps++;
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int[] cur = queue.poll();

                int[] next1 = rotate(cur);
                String key1 = Arrays.toString(next1);
                if (key1.equals(target)) {
                    return steps;
                }
                if (!visited.contains(key1)) {
                    visited.add(key1);
                    queue.offer(next1);
                }

                int[] next2 = flip(cur);
                String key2 = Arrays.toString(next2);
                if (key2.equals(target)) {
                    return steps;
                }
                if (!visited.contains(key2)) {
                    visited.add(key2);
                    queue.offer(next2);
                }
            }
        }

        return -1;
    }

    private int[] rotate(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];
        for (int i = 1; i < n; i++) {
            result[i - 1] = arr[i];
        }
        result[n - 1] = arr[0];
        return result;
    }

    private int[] flip(int[] arr) {
        int[] result = arr.clone();
        int left = 0;
        int right = result.length - 1;
        while (left < right) {
            int temp = result[left];
            result[left] = result[right];
            result[right] = temp;
            left = left + 1;
            right = right - 1;
        }
        return result;
    }
}
```

## Signature

```java
public int minSteps(int[] arr)
```

## Test cases

**Case 1**

```
Input:    arr = [3, 2, 1]
Expected: 1
```

**Case 2**

```
Input:    arr = [2, 1, 4, 3]
Expected: 3
```

**Case 3**

```
Input:    arr = [2, 1, 3]
Expected: 2
```

**Case 4**

```
Input:    arr = [2, 1, 3, 4]
Expected: -1
```

**Case 5**

```
Input:    arr = [3, 4, 1, 2]
Expected: 2
```

**Case 6**

```
Input:    arr = [1]
Expected: 0
```

**Case 7**

```
Input:    arr = [1, -2, -5]
Expected: 1
```

**Case 8**

```
Input:    arr = [1, 2, 3]
Expected: 0
```
