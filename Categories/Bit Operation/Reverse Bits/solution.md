# Reverse Bits

| Field | Value |
| --- | --- |
| Category | Bit Operation |

## Problem

Reverse the bits of a given 32-bit unsigned integer.

```text
Example: 0000...1010 (43261596) -> 0011...0000 (964176192)
```

## 推荐算法

**固定搬运 32 位，从输入的低位构造结果的高位**

最先取出的位应该到最左边。每接收一位，先把之前的结果整体左移，让出新的最低位。即使输入已经变成 0，剩下的零也必须搬完，否则会丢掉开头的零位。

固定执行 32 轮，时间 O(1)，空间 O(1)。

## 伪代码

```text
结果从 0 开始
重复 32 次：
    取出输入的最低一位
    将结果左移一位，再把取出的位填到最右端
    输入无符号右移一位，空出来的最高位补 0
返回结果的 32 位位模式
```

## Solution

```java
class Solution {
    public int reverseBits(int n) {
        int reversed = 0;
        for (int i = 0; i < 32; i++) {
            reversed = (reversed << 1) | (n & 1);
            n >>>= 1;
        }
        return reversed;
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：逐位搬运。从输入的最低位开始取，依次放到结果的最低位， 每轮把结果整体左移一位给下一个比特腾地方，输入右移一位取下一位。 Java 没有无符号整型，所以必须用 >>> （无符号右移）， 否则负数会因为符号位扩展而死循环或出错。

Time  O(32) = O(1) Space O(1)

### 原始代码（仅供对照）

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
