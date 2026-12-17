# Super Ugly Number

| Field | Value |
| --- | --- |
| Category | Breadth and Best First Search |
| Group | 2 - Medium |
| Source | <https://leetcode.com/problems/super-ugly-number/> |

## Problem

Write a program to find the nth super ugly number.

```text
Super ugly numbers are positive numbers whose all prime factors are in the given prime list primes of size k. For example, [1, 2, 4, 7, 8, 13, 14, 16, 19, 26, 28, 32] is the sequence of the first 12 super ugly numbers given primes = [2, 7, 13, 19] of size 4.
```

**Note**

- (1) 1 is a super ugly number for any given primes.
- (2) The given numbers in primes are in ascending order.

```text
(3) 0 < k ≤ 100, 0 < n ≤ 106, 0 < primes[i] < 1000.
```

- (4) The nth super ugly number is guaranteed to fit in a 32-bit signed integer.

- https://leetcode.com/problems/super-ugly-number/

## 推荐算法

**为每个质因子维护一个倍数指针**

除 1 外，每个超级丑数都能除掉一个给定质因子，得到更小的超级丑数。把已生成序列分别乘以各质因子，就得到多条有序序列。每轮只取最小的候选值，所有产生它的指针一起前进，这样 2×7 和 7×2 只算一次。候选乘积用 long，即使暂时超过答案也能比较。

设质因子有 k 个。时间 O(nk)，额外空间 O(n+k)。

## 伪代码

```text
令序列的第 0 项为 1，每个质因子的指针都指向第 0 项
依次填第 1 到 n−1 项：
    对每个质因子 p，计算候选值 p × 序列[它的指针]
    把最小候选值写入当前项
    遍历所有候选值：
        如果等于当前项，把对应指针前移一格
返回序列的第 n−1 项
```

## Solution

```java
class Solution {
    public int nthSuperUglyNumber(int n, int[] primes) {
        int[] ugly = new int[n];
        int[] index = new int[primes.length];
        long[] candidate = new long[primes.length];
        ugly[0] = 1;
        for (int i = 1; i < n; i++) {
            long next = Long.MAX_VALUE;
            for (int j = 0; j < primes.length; j++) {
                candidate[j] = (long) primes[j] * ugly[index[j]];
                next = Math.min(next, candidate[j]);
            }
            ugly[i] = Math.toIntExact(next);
            for (int j = 0; j < primes.length; j++) {
                if (candidate[j] == next) index[j]++;
            }
        }
        return ugly[n - 1];
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
same idea with 2,3 factor     terrible running time and space usage
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int nthSuperUglyNumber(int n, int[] primes) {
      // Write your solution here
      PriorityQueue<Long> queue = new PriorityQueue<>();
      Set<Long> set = new HashSet<>();
  
      queue.offer(1L);
  
      for(int i = 1; i < n; i++){
        long val = queue.poll();
  
        for(int j = 0; j < primes.length; j++){
          long temp = val * primes[j];
          if(!set.contains(temp))
              queue.offer(temp);
              set.add(temp);
        }
      }
  
      return queue.peek().intValue();
    }
  }
```
