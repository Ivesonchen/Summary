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

思路：单调递减栈，栈里存的是"还在等更暖的一天"的下标。 遇到比栈顶那天更暖的温度时，就把栈顶弹出并把等待天数写成 i - 弹出的下标。 栈底到栈顶温度递减，所以一旦弹不动就可以停下。

```text
每个下标进出栈各一次 -> 均摊 O(1)。
```

Time  O(n) Space O(n)

## Solution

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
