# Kth Smallest With Only 2, 3 As Factors

| Field | Value |
| --- | --- |
| Category | Breadth and Best First Search |
| Group | 2 - Medium |

## Problem

Find the Kth smallest number s such that s = 2 ^ x * 3 ^ y, x >= 0 and y >= 0, x and y are all integers.

**Assumptions**

- K >= 1

**Examples**

- the smallest is 1 the 2nd smallest is 2 the 3rd smallest is 3 the 4th smallest is 2 ^ 2 = 4 the 5th smallest is 2 * 3 = 6 the 6th smallest is 2 ^ 3 * 3 ^ 0 = 8

## 推荐算法

**用双指针合并 2 倍序列和 3 倍序列**

两个指数都能取 0，所以第一个数是 1。后面的数一定是某个更早的数乘 2 或乘 3。两个指针分别指向还没用过的最小倍数的来源，碰到 6 这样的公共倍数就同时前进。题目没限制结果大小，kthExact 保留精确值，原接口 kth 在结果超出 int 时会报溢出。

设第 k 项有 B 个二进制位。共做 O(k) 次大整数运算，按位计时间 O(kB)，存储序列的空间 O(kB) 位。

## 伪代码

```text
序列[0] ← 1，i ← 0，j ← 0
依次生成下标 1 到 k−1 的项：
    a ← 2 × 序列[i]，b ← 3 × 序列[j]
    把 min(a,b) 写入当前项
    如果当前项等于 a，令 i 加 1
    如果当前项等于 b，令 j 加 1
返回序列[k−1]，调用 int 接口时检查它能否精确转换
```

## Solution

```java
import java.math.BigInteger;

class Solution {
    public int kth(int k) {
        return kthExact(k).intValueExact();
    }

    public BigInteger kthExact(int k) {
        BigInteger[] values = new BigInteger[k];
        values[0] = BigInteger.ONE;
        int i = 0, j = 0;
        for (int pos = 1; pos < k; pos++) {
            BigInteger a = values[i].multiply(BigInteger.TWO);
            BigInteger b = values[j].multiply(BigInteger.valueOf(3));
            values[pos] = a.min(b);
            if (a.equals(values[pos])) i++;
            if (b.equals(values[pos])) j++;
        }
        return values[k - 1];
    }
}
```

## 原有笔记与解法

### 原始笔记

pq 时刻保持 某一个状态的 最小结果

```text
    注意 long 的用法    结尾加 L or l  转化为int 用 .intValue()
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int kth(int k) {
      // Write your solution here
      PriorityQueue<Long> pq = new PriorityQueue<>();
      HashSet<Long> set = new HashSet<>();
      pq.offer(1L);
      set.add(1L);
      for(int i = 1; i < k; i++){
        Long val = pq.poll();
        Long a = val * 2;
        Long b = val * 3;
        if(!set.contains(a)){
          pq.offer(a);
          set.add(a);
        }
        if(!set.contains(b)){
          pq.offer(b);
          set.add(b);
        }
      }
      return pq.peek().intValue();
    }
}
```
