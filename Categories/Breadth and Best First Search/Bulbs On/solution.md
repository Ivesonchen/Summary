# Bulbs On

| Field | Value |
| --- | --- |
| Category | Breadth and Best First Search |
| Group | 1 - Basic |

## Problem

There are n bulbs that are initially off. You first turn on all the bulbs, then you turn off every second bulb.

On the third round, you toggle every third bulb (turning on if it's off or turning off if it's on). For the ith round, you toggle every i bulb. For the nth round, you only toggle the last bulb.

Return the number of bulbs that are on after n rounds.

## 推荐算法

**按约数配对，二分求不超过 n 的完全平方数个数**

编号为 x 的灯只在轮次整除 x 时翻转。约数 d 和 x÷d 通常成对，两次翻转正好抵消。只有完全平方数的平方根会与自己配对，少翻转一次，最后亮着。于是答案是最大的整数 r，使 r² 不超过 n。

时间 O(log(n+1))，额外空间 O(1)。用 long 计算平方，避免 int 溢出。

## 伪代码

```text
把可能的平方根范围设为闭区间 [0,n]
当左端点小于右端点：
    取偏右的中点 r
    若 r² ≤ n，把左端点移到 r
    否则把右端点移到 r−1
返回左端点
```

## Solution

```java
class Solution {
    public int bulbSwitch(int n) {
        long low = 0, high = n;
        while (low < high) {
            long mid = low + (high - low + 1) / 2;
            if (mid * mid <= n) {
                low = mid;
            } else {
                high = mid - 1;
            }
        }
        return (int) low;
    }
}
```

## 原有笔记与解法

### 原始笔记

Before we take a jump to the solution, let's first try to clear out what exactly the problem is talking about:

every i-th distance you switch the bulb to the opposite state (from on to off, or from off to on); actually suppose the bulbs are labelled from 1 to n then the every second bulb will mean that 2, 4, 6, 8, ... all even numbers less than n; while every third bulb will be 3, 6, 9, 12, ... all multiples of 3 that is less than n and so on; since the bulb will only have two different states - on or off, the result will be quite clear now; odd switching operations will result in bulb-on state (since original state is bulb-off) while even switching operations will give us bulb-off state; Now the purpose here is clear searching for the odd-operation numbers:

as for primes, they only have 1 and itself as their factors, even-operation numbers; as for non-primes, normally they will have different pairs of factors like 12 whose factors are (1, 12), (3, 4), (2, 6) - 6 different factors, also even-operation numbers; but among non-primes, there are some special numbers, perfect square numbers like 9 whose factors are (1, 9) and (3, 3) - odd-operation numbers, which means there will be only three different numbers that will affect the current bulb and result in bulb-on state! So that's all we need to know to hack this problem now. But how to get the amount of squares that are less than n, quite simple. Sqrt(n) is the answer, since all square numbers that is less than n will be 1, 4, 9 ... n and their corresponding square roots will be 1, 2, 3,... sqrt(n).

Space cost O(1) Time cost O(1)

### 原始代码（仅供对照）

```java
public class Solution {
    public int bulbSwitch(int n) {
      // Write your solution here
      return (int)Math.sqrt(n);
    }
  }
```
