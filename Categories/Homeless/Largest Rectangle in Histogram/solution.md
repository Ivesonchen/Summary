# Largest Rectangle in Histogram

| Field | Value |
| --- | --- |
| Category | Homeless |

## Problem

Given an array of integers heights representing the histogram's bar heights where the width of each bar is 1, return the area of the largest rectangle.

```text
Example: heights = [2,1,5,6,2,3] -> 10  (bars of height 5 and 6)
```

## 推荐算法

**用单调栈确定每种最小高度可以覆盖的宽度**

把每根柱子当作矩形的最低柱。遇到更矮的柱子时，就知道先前高柱不能再向右延伸。弹出它后，栈顶是左侧保留的边界。相同高度中最早的柱子最终会算到整段宽度。

每根柱子最多进出栈一次，时间 O(n)，空间 O(n)。

## 伪代码

```text
准备一栈高度不下降的下标，最大面积从 0 开始
从左到右扫描，末尾再处理一根虚拟的零高度柱
    当栈顶比当前柱更高：
        取出栈顶的高度 h；左界取新的栈顶，空栈取 −1
        宽度 ← 当前位置 − 左界 − 1
        用 h × 宽度更新最大面积
    若是真实柱子，就把下标压栈
返回最大面积
```

## Solution

```java
import java.util.*;

class Solution {
    public int largestRectangleArea(int[] heights) {
        Deque<Integer> stack = new ArrayDeque<>();
        int best = 0;
        for (int i = 0; i <= heights.length; i++) {
            int current = i == heights.length ? 0 : heights[i];
            while (!stack.isEmpty() && heights[stack.peek()] > current) {
                int height = heights[stack.pop()];
                int left = stack.isEmpty() ? -1 : stack.peek();
                best = Math.max(best, height * (i - left - 1));
            }
            if (i < heights.length) stack.push(i);
        }
        return best;
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：单调递增栈存下标。 对每根柱子，我们想知道"以它的高度为高，最多能向左右延伸多宽"。 当遇到一个比栈顶矮的柱子时，栈顶那根柱子的右边界就确定了（就是当前下标）， 左边界则是弹出后新的栈顶（严格更矮的第一根）， 于是宽度 = 当前下标 - 新栈顶下标 - 1。 末尾补一根高度 0 的哨兵柱，可以强制把栈清空，省掉收尾的特殊处理。

Time  O(n) - each index is pushed and popped once. Space O(n)

### 原始代码（仅供对照）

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
