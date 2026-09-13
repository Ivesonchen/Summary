# Single Number

| Field | Value |
| --- | --- |
| Category | Bit Operation |

## Problem

Given a non-empty array of integers where every element appears twice except for one, find that single one. Do it with linear runtime and O(1) extra space.

```text
Example: nums = [4,1,2,1,2] -> 4
```

思路：异或（XOR）的三条性质就够了：

```text
  x ^ x = 0        相同的数互相抵消
  x ^ 0 = x        和 0 异或保持不变
  异或满足交换律和结合律，所以顺序无关紧要
```

把整个数组异或起来，成对出现的数全部抵消为 0，剩下的就是那个孤单的数。

Time  O(n) Space O(1)

## Solution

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
