# Interleave Iterator with Cycle

| Field | Value |
| --- | --- |
| Company | Coinbase |
| Difficulty | MEDIUM |
| Topics | ARRAY, QUEUE |
| Interview stage | ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/coinbase/coding-questions/678d52d48c349080cddc5f5f/practice?questionId=678d6982fa7ce9616e190fb3 |

## Problem

*(This question is a variation of the LeetCode question [281. Zigzag Iterator](https://leetcode.com/problems/zigzag-iterator/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Create an interleaving iterator for a list of integer arrays, which alternates between arrays in a [round-robin](https://en.wikipedia.org/wiki/Round-robin_scheduling) manner. The behavior of the iterator depends on a boolean flag indicating whether it should cycle through the arrays:

- **Non-cycled behavior**: The iterator returns elements in an interleaved order until all elements from all arrays are exhausted.
- **Cycled behavior**: After exhausting all elements, the iterator restarts from the beginning, ensuring that `hasNext()` always returns `true`.

Implement the `InterleaveIterator` class:
- `InterleaveIterator(int[][] arr, boolean isCycled)` Initializes the iterator with a 2D integer array and a flag to determine whether the iterator cycles.
- `boolean hasNext()` Returns `true` if there are elements remaining in the non-cycled mode or always returns `true` in the cycled mode.
- `int next()` Retrieves the next element from the iterator in the interleaved order. In the cycled mode, it continues to loop through the arrays indefinitely.

**Constraints:**
- 1 <= number of sub-arrays <= `$$10^5$$`
- The sum of lengths across all sub-arrays <= `$$10^5$$`
- Each element fits within a 32-bit integer

**Example 1:**
> **Input:** arr = [[1, 2], [3], [4]], isCycled = true, next() called 10 times
> **Output:** [1, 3, 4, 2, 1, 3, 4, 2, 1, 3]
> **Explanation:** By calling `next()` 10 times repeatedly, the order of elements returned by next should be [1, 3, 4, 2, 1, 3, 4, 2, 1, 3]. Here's the breakdown of all steps:
> - `iterator.next();` // Return 1, the first element from the first array, remains: [[2], [3], [4]]
> - `iterator.next();` // Return 3, the first element from the second array, remains: [[2], [], [4]]
> - `iterator.next();` // Return 4, the first element from the third array, remains: [[2], [], []]
> - `iterator.next();` // Return 2, the only element from the first array, remains: [[], [], []]
> - `iterator.next();` // Return 1, since cycling is enabled, restarts iteration and returns the first element from the first array again, remains: [[2], [3], [4]]]
> - `iterator.next();` // Return 3.
> - `iterator.next();` // Return 4.
> - `iterator.next();` // Return 2.
> - `iterator.next();` // Return 1. Restarts the iteration again.
> - `iterator.next();` // Return 3.

**Example 2:**
> **Input:** arr = [[1, 2], [3, 4], [5, 6]], isCycled = false, next() repeatedly until hasNext() returns false
> **Output:** [1, 3, 5, 2, 4, 6]

**Example 3:**
> **Input:** arr = [[1, 2], [3], [4, 5, 6, 7]], isCycled = true, next() called 12 times
> **Output:** [1, 3, 4, 2, 5, 6, 7, 1, 3, 4, 2, 5]

## 推荐算法

**队列轮流保存每行下一个未读位置**

每个还没读完的子数组在队列中只占一个位置。读完一个值就把该行排到队尾，读完一行则让它退出。本轮所有行都读完才从头开始，短行不会单独提前重播。循环模式假设至少有一个元素。

设有 r 行，共 n 个元素。初始化与每次重启时间 O(r)，hasNext 和不重启的 next 时间 O(1)，完整一轮 O(r + n)，额外空间 O(r)。

## 伪代码

```text
按行号顺序，把每个非空行的首个位置加入队列
hasNext 在循环模式返回真，否则看队列是否非空
调用 next 时，若队列已空
    非循环模式抛出异常，循环模式则重新放入各非空行的首个位置
取出队首的行号和列号，读出该元素
若该行还有下一列，把下一列的位置加到队尾
返回刚读出的元素
```

## Solution

```java
import java.util.*;

class InterleaveIterator {

    int[][] arr;
    boolean isCycled;
    Queue<int[]> queue;

    public InterleaveIterator(int[][] arr, boolean isCycled) {
        this.arr = arr;
        this.isCycled = isCycled;
        this.queue = new LinkedList<>();
        this.reset();
    }

    public boolean hasNext() {
        return isCycled || !queue.isEmpty();
    }

    public int next() {
        if (queue.size() == 0) {
            if (isCycled) {
                this.reset();
            } else {
                throw new RuntimeException("No next element");
            }
        }

        int[] pair = queue.poll();
        int i = pair[0], j = pair[1]; // i is the list idx, j is the element idx
        if (j + 1 < arr[i].length) {
            queue.add(new int[]{i, j + 1});
        }
        return arr[i][j];
    }

    public void reset() {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length > 0) {
                queue.add(new int[]{i, 0});
            }
        }
    }
}

public class Solution {
    public static void main(String[] args) {
        System.out.print("Test case 1: ");
        int[][] arr1 = {{1, 2}, {3}, {4}};
        InterleaveIterator iterator1 = new InterleaveIterator(arr1, true);
        System.out.println(stringifyResult(iterator1, 10)); // Expected: [1, 3, 4, 2, 1, 3, 4, 2, 1, 3]

        System.out.print("Test case 2: ");
        int[][] arr2 = {{1, 2}, {3, 4}, {5, 6}};
        InterleaveIterator iterator2 = new InterleaveIterator(arr2, false);
        System.out.println(stringifyResult(iterator2)); // Expected: [true, 1, true, 3, true, 5, true, 2, true, 4, true, 6, false]

        System.out.print("Test case 3: ");
        int[][] arr3 = {{1, 2}, {3}, {4, 5, 6, 7}};
        InterleaveIterator iterator3 = new InterleaveIterator(arr3, true);
        System.out.println(stringifyResult(iterator3, 12)); // Expected: [1, 3, 4, 2, 5, 6, 7, 1, 3, 4, 2, 5]


    }

    // Helper function to print result
    private static String stringifyResult(InterleaveIterator iterator) {
        List<String> result = new ArrayList<>();
        while (iterator.hasNext()) {
            result.add(iterator.hasNext() + "");
            result.add(iterator.next() + "");
        }
        result.add(iterator.hasNext() + "");

        return result.toString();
    }

    private static String stringifyResult(InterleaveIterator iterator, int times) {
        List<Integer> result = new ArrayList<>();
        while (iterator.hasNext() && times > 0) {
            result.add(iterator.next());
            times--;
        }
        return result.toString();
    }
}
```
