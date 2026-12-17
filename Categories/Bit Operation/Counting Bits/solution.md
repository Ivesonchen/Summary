# Counting Bits

| Field | Value |
| --- | --- |
| Category | Bit Operation |
| Group | 2 - Medium |
| Source | <https://leetcode.com/problems/counting-bits/solution/> |

## Problem

Given a non negative integer number num. For every numbers i in the range 0 ≤ i ≤ num calculate the number of 1's in their binary representation and return them as an array.

**Example**

```text
For num = 5 you should return [0,1,1,2,1,2].
```

**Follow up**

- It is very easy to come up with a solution with run time O(n*sizeof(integer)).
- But can you do it in linear time O(n) /possibly in a single pass?
- Space complexity should be O(n).
- Can you do it like a boss? Do it without using any builtin function like __builtin_popcount in c++ or in any other language.

- https://leetcode.com/problems/counting-bits/solution/

## 推荐算法

**从较小整数的答案推导当前位数**

把 i 的二进制最右一位去掉，剩下的数就是 i 除以 2 的整数部分。它比 i 小，已经计算过。只需再补上被去掉的那一位，不必从头数每个数。

时间 O(num + 1)，结果数组占 O(num + 1) 空间，除此之外只用 O(1) 空间。

## 伪代码

```text
准备下标从 0 到 num 的答案数组，0 的答案为 0
按递增顺序遍历 i 从 1 到 num：
    前缀 ← 删除 i 的最低一位
    答案[i] ← 答案[前缀] + i 的最低位
返回整个数组
```

## Solution

```java
class Solution {
    public int[] countBits(int num) {
        int[] bits = new int[num + 1];
        for (int i = 1; i <= num; i++) {
            bits[i] = bits[i >>> 1] + (i & 1);
        }
        return bits;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] countBits(int num) {
      // Write your solution here
      int[] res = new int[num + 1];
  
      for(int i = 1; i <= num; i++){
        res[i] = res[i >> 1] + (i & 1);
      }
  
      return res;
    }
  }
  
  public int[] countBits(int num) {
    // Write your solution here
    int[] res = new int[num + 1];

    for(int i = 1; i <= num; i++){
      res[i] = res[i & i - 1] + 1;
    }

    return res;
  }
```
