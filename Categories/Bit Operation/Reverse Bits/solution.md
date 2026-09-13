# Reverse Bits

| Field | Value |
| --- | --- |
| Category | Bit Operation |

## Problem

Reverse the bits of a given 32-bit unsigned integer.

```text
Example: 0000...1010 (43261596) -> 0011...0000 (964176192)
```

思路：逐位搬运。从输入的最低位开始取，依次放到结果的最低位， 每轮把结果整体左移一位给下一个比特腾地方，输入右移一位取下一位。 Java 没有无符号整型，所以必须用 >>> （无符号右移）， 否则负数会因为符号位扩展而死循环或出错。

Time  O(32) = O(1) Space O(1)

## Solution

```java
public class Solution {
    public int reverseBits(int n) {
        int reversed = 0;

        for (int i = 0; i < 32; i++) {
            reversed <<= 1;
            reversed |= (n & 1);
            n >>>= 1;
        }

        return reversed;
    }
}
```
