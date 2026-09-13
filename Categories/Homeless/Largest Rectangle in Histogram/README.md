# Largest Rectangle in Histogram

| Field | Value |
| --- | --- |
| Category | Homeless |

## Problem

Given an array of integers heights representing the histogram's bar heights where the width of each bar is 1, return the area of the largest rectangle.

```text
Example: heights = [2,1,5,6,2,3] -> 10  (bars of height 5 and 6)
```

思路：单调递增栈存下标。 对每根柱子，我们想知道"以它的高度为高，最多能向左右延伸多宽"。 当遇到一个比栈顶矮的柱子时，栈顶那根柱子的右边界就确定了（就是当前下标）， 左边界则是弹出后新的栈顶（严格更矮的第一根）， 于是宽度 = 当前下标 - 新栈顶下标 - 1。 末尾补一根高度 0 的哨兵柱，可以强制把栈清空，省掉收尾的特殊处理。

Time  O(n) - each index is pushed and popped once. Space O(n)

## Solution

```java
public class Solution {
    public int largestRectangleArea(int[] heights) {
        Deque<Integer> increasingIndexStack = new ArrayDeque<>();
        int largestArea = 0;

        for (int i = 0; i <= heights.length; i++) {
            int currentHeight = (i == heights.length) ? 0 : heights[i];

            while (!increasingIndexStack.isEmpty()
                    && heights[increasingIndexStack.peek()] >= currentHeight) {
                int barHeight = heights[increasingIndexStack.pop()];
                int leftBoundary = increasingIndexStack.isEmpty() ? -1 : increasingIndexStack.peek();
                int width = i - leftBoundary - 1;
                largestArea = Math.max(largestArea, barHeight * width);
            }

            increasingIndexStack.push(i);
        }

        return largestArea;
    }
}
```
