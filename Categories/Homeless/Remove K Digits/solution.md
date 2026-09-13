# Remove K Digits

| Field | Value |
| --- | --- |
| Category | Homeless |

## Problem

Given a string num representing a non-negative integer and an integer k, return the smallest possible integer after removing k digits from num.

```text
Example: num = "1432219", k = 3 -> "1219"
         num = "10200",   k = 1 -> "200"
```

思路：贪心 + 单调递增栈。 要让结果最小，高位越小越好。从左往右扫，如果当前数字比栈顶小， 那么删掉栈顶能让高位变小，于是弹栈（同时消耗一次删除额度）。 扫完后若还有剩余额度，就从末尾继续删（此时序列已递增，删末尾最优）。 最后去掉前导零；全被删光则返回 "0"。

Time  O(n) - each digit is pushed and popped at most once. Space O(n)

## Solution

```java
public class Solution {
    public String removeKdigits(String num, int k) {
        Deque<Character> increasingStack = new ArrayDeque<>();
        int remainingRemovals = k;

        for (int i = 0; i < num.length(); i++) {
            char digit = num.charAt(i);
            while (remainingRemovals > 0 && !increasingStack.isEmpty()
                    && increasingStack.peekLast() > digit) {
                increasingStack.pollLast();
                remainingRemovals--;
            }
            increasingStack.offerLast(digit);
        }

        while (remainingRemovals > 0 && !increasingStack.isEmpty()) {
            increasingStack.pollLast();
            remainingRemovals--;
        }

        StringBuilder resultBuilder = new StringBuilder();
        boolean leadingZero = true;
        for (char digit : increasingStack) {
            if (leadingZero && digit == '0') {
                continue;
            }
            leadingZero = false;
            resultBuilder.append(digit);
        }

        return resultBuilder.length() == 0 ? "0" : resultBuilder.toString();
    }
}
```
