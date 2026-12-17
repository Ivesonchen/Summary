# Daily Temperatures

| Field | Value |
| --- | --- |
| Category | Homeless |

## Problem

Given an array of integers temperatures representing daily temperatures,

```text
return an array answer such that answer[i] is the number of days you have to
```

wait after day i to get a warmer temperature. If there is no future day for

```text
which this is possible, answer[i] == 0.

Example: [73,74,75,71,69,72,76,73] -> [1,1,4,2,1,1,0,0]
```

## 推荐算法

**单调栈保存还在等升温的日期**

问题问的是等待天数，所以栈里保存日期下标而不是温度。只要今天严格更热，就可以一次回答连续多个尚未解决的日期。温度相同的两天要分别等待。

每个日期最多入栈和出栈各一次，时间 O(n)，额外空间 O(n)。

## 伪代码

```text
把每天的等待天数先设为 0，准备空栈
按日期依次查看今天的温度：
    当栈非空且今天比栈顶那天更热：
        弹出过去的日期，把今天与那天的下标差写入答案
    把今天的下标压入栈中
留在栈中的日期没有更暖的一天，保留 0，返回答案
```

## Solution

```java
import java.util.*;

class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] wait = new int[temperatures.length];
        Deque<Integer> days = new ArrayDeque<>();
        for (int today = 0; today < temperatures.length; today++) {
            while (!days.isEmpty() && temperatures[today] > temperatures[days.peek()]) {
                int past = days.pop();
                wait[past] = today - past;
            }
            days.push(today);
        }
        return wait;
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：单调递减栈，栈里存的是"还在等更暖的一天"的下标。 遇到比栈顶那天更暖的温度时，就把栈顶弹出并把等待天数写成 i - 弹出的下标。 栈底到栈顶温度递减，所以一旦弹不动就可以停下。

```text
每个下标进出栈各一次 -> 均摊 O(1)。
```

Time  O(n) Space O(n)

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] waitDays = new int[temperatures.length];
        Deque<Integer> decreasingIndexStack = new ArrayDeque<>();

        for (int today = 0; today < temperatures.length; today++) {
            while (!decreasingIndexStack.isEmpty()
                    && temperatures[decreasingIndexStack.peek()] < temperatures[today]) {
                int coolerDay = decreasingIndexStack.pop();
                waitDays[coolerDay] = today - coolerDay;
            }
            decreasingIndexStack.push(today);
        }

        return waitDays;
    }
}
```
