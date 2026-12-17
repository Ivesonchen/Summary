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

## 推荐算法

**贪心删掉较大的高位，用栈保存暂留数字**

保留的位数固定，越靠左的一位越能决定大小。若当前数字小于前一位，删除前一位能让较小数字前移。若数字一直不下降，就优先丢掉末尾的数字。

输入长 n。时间 O(n)，空间 O(n)。

## 伪代码

```text
用空字符串充当数字栈
依次读取每一位数字 d：
    只要还能删除且末位比 d 大，就删去末位并扣掉一次机会
    把 d 接到末尾
若仍有删除次数，就从尾部一次删掉剩余位数
跳过所有前导零，若没有数字留下则返回 "0"，否则返回剩余部分
```

## Solution

```java
class Solution {
    public String removeKdigits(String num, int k) {
        StringBuilder kept = new StringBuilder();
        for (int i = 0; i < num.length(); i++) {
            char digit = num.charAt(i);
            while (k > 0 && kept.length() > 0 && kept.charAt(kept.length() - 1) > digit) {
                kept.setLength(kept.length() - 1);
                k--;
            }
            kept.append(digit);
        }
        kept.setLength(kept.length() - k);
        int start = 0;
        while (start < kept.length() && kept.charAt(start) == '0') start++;
        return start == kept.length() ? "0" : kept.substring(start);
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：贪心 + 单调递增栈。 要让结果最小，高位越小越好。从左往右扫，如果当前数字比栈顶小， 那么删掉栈顶能让高位变小，于是弹栈（同时消耗一次删除额度）。 扫完后若还有剩余额度，就从末尾继续删（此时序列已递增，删末尾最优）。 最后去掉前导零；全被删光则返回 "0"。

Time  O(n) - each digit is pushed and popped at most once. Space O(n)

### 原始代码（仅供对照）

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
