# Bitwise AND of Numbers Range

| Field | Value |
| --- | --- |
| Category | Bit Operation |
| Group | 2 - Medium |
| Source | <https://leetcode.com/problems/bitwise-and-of-numbers-range/discuss/56729/Bit-operation-solution(JAVA> |

## Problem

```text
Given a range [m, n] where 0 <= m <= n <= 2147483647, return the bitwise AND of all numbers in this range, inclusive.

For example, given the range [5, 7], you should return 4.
```

https://leetcode.com/problems/bitwise-and-of-numbers-range/discuss/56729/Bit-operation-solution(JAVA)

In one word, this problem is asking us to find the common prefix of m and n 's binary code.

## 推荐算法

**保留两个端点的公共二进制前缀**

在最高的不同位上，区间跨过了从 0 进到 1 的边界。边界前一个数的这一位为 0，边界后一个数的更低位全为 0，所以这些位在整个区间按位与之后都不能保留。只有相同的高位前缀不变。

时间 O(w)，w 是二进制位宽，非负 int 至多右移 31 次。空间 O(1)。

## 伪代码

```text
记录移除的低位数，初始为 0
当区间左右端点还不相等时：
    将两个端点各自右移一位，位数加一
最后相等的数就是公共前缀
把公共前缀左移刚才的位数，低位补零后返回
```

## Solution

```java
class Solution {
    public int rangeBitwiseAnd(int m, int n) {
        int shifts = 0;
        while (m != n) {
            m >>>= 1;
            n >>>= 1;
            shifts++;
        }
        return m << shifts;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int rangeBitwiseAnd(int m, int n) {
      // Write your solution here
      int res = m;
      for(int i = m + 1; i <= n; i++){
        res &= i;
      }
  
      return res;
    }
  }

  public class Solution {
    public int rangeBitwiseAnd(int m, int n) {
      // Write your solution here
      int res = 0;
  
      while(m != n){
        m >>= 1;
        n >>= 1;
        res ++;
      }
  
      return m << res;
    }
  }
```
