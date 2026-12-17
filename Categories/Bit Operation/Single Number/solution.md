# Single Number

| Field | Value |
| --- | --- |
| Category | Bit Operation |

## Problem

Given a non-empty array of integers where every element appears twice except for one, find that single one. Do it with linear runtime and O(1) extra space.

```text
Example: nums = [4,1,2,1,2] -> 4
```

## 推荐算法

**用异或抵消成对的数**

相同的数异或等于 0，任何数与 0 异或仍是它自己。异或可以交换顺序，所以即使两个相同的数相隔很远，它们最终也会抵消，只留下那一个单独出现的数。

时间 O(n)，空间 O(1)。

## 伪代码

```text
把累积结果设为 0
依次读取每个数 x：
    让累积结果和 x 异或，第二次遇到 x 时它的影响就会消失
全部处理后返回累积结果
```

## Solution

```java
class Solution {
    public int singleNumber(int[] nums) {
        int answer = 0;
        for (int x : nums) answer ^= x;
        return answer;
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：异或（XOR）的三条性质就够了：

```text
  x ^ x = 0        相同的数互相抵消
  x ^ 0 = x        和 0 异或保持不变
  异或满足交换律和结合律，所以顺序无关紧要
```

把整个数组异或起来，成对出现的数全部抵消为 0，剩下的就是那个孤单的数。

Time  O(n) Space O(1)

### 原始代码（仅供对照）

```java
public class Solution {
    public int singleNumber(int[] nums) {
        int accumulatedXor = 0;
        for (int num : nums) {
            accumulatedXor ^= num;
        }
        return accumulatedXor;
    }
}
```
