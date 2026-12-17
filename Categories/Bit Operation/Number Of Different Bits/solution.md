# Number Of Different Bits

| Field | Value |
| --- | --- |
| Category | Bit Operation |
| Group | 1 - Basic |

## Problem

Determine the number of bits that are different for two given integers.

**Examples**

```text
  5(“0101”) and 8(“1000”) has 3 different bits
```

## 推荐算法

**先异或标记差异，再逐个消去差异位**

两个数的同一位不同时，异或结果的那一位才是 1。因此答案等于异或结果中 1 的数量。每次消掉最低的一个 1 就计数一次，符号位也会被计算。

设 k 为不同的位数，循环恰好 k 次。时间 O(k + 1)，对 int 最多处理 32 位，空间 O(1)。

## 伪代码

```text
差异 ← a 与 b 的异或，计数置零
只要差异不为 0：
    把差异与差异减一做按位与，去掉最低的一个 1
    计数加一
返回计数
```

## Solution

```java
class Solution {
    public int diffBits(int a, int b) {
        int different = a ^ b;
        int count = 0;
        while (different != 0) {
            different &= different - 1;
            count++;
        }
        return count;
    }
}
```

## 原有笔记与解法

### 原始笔记

XOR to find the difference between two numbers (by count of 1)

```text
    Then count the number of 1     by & 00000...001 to determine if the last digit is 1 then move right

    检测某位是否为1 用 & 1 的方法
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int diffBits(int a, int b) {
      // Write your solution here
      int res = a ^ b;
  
      int count = 0;
  
      for(int i = 0; i < 32; i++){
        if((res >> i & 1) == 1) {
          count ++;
        }
      }
  
      return count;
    }
  }
```
