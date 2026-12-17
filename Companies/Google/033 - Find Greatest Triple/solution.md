# Find Greatest Triple

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | EASY |
| Topics | GREEDY |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/6789743211318cc872dd83eb/practice?questionId=6789754f11318cc872dd83ec |

## Problem

You are given an array `digits` consisting of *N* single-digit integers. You can select up to three digits (keeping their original order) to form a new integer.

Your goal is to create the largest possible number from these up to three chosen digits. If you pick fewer than three digits (for example, only 2 digits), that result must still be as large as possible under the given constraints.

**Constraints:**
- 3 ≤ *N* ≤ 50
- Each element of `digits` is between 0 and 9 (inclusive).

**Example 1:**
> **Input:** digits = [7, 2, 3, 3, 4, 9]
**Output:** 749
**Explanation:**
We can select (7, 4, 9) to form 749, which is the largest 3-digit number possible while respecting the order.

**Example 2:**
> **Input:** digits = [0, 0, 5, 7]
**Output:** 57

**Example 3:**
> **Input:** digits = [3, 1, 9, 1, 5, 9]
**Output:** 959

## 推荐算法

**按已选位数倒序更新最大子序列数值**

相同位数的两个前缀接上同一个数字，原来较大的仍然更大，所以每种位数只保留一个最大值。处理新数字时从三位往一位更新，较短的前缀还没用过这个数字，就不会在一次选择里重复使用同一位置。

输入有 n 个数字。每个数字至多更新三项，时间 O(n)，额外空间 O(1)。

## 伪代码

```text
为选取 0 到 3 位分别准备一个最大值，空前缀的值为 0
按原顺序逐个读入数字 d
    本轮最多可取的位数为已读个数和 3 的较小者
    从这个位数倒数到 1，设正在更新的位数为 t
        把前 t − 1 位的最佳值乘十再加 d，与原来的 t 位最佳值取较大者
返回一位、两位和三位的最大值，前导零不增加数值
```

## Solution

```java
class Solution {
    public int findMaxNumber(int[] digits) {
        int[] best = new int[4];
        int available = 0;
        for (int digit : digits) {
            available = Math.min(3, available + 1);
            for (int length = available; length > 0; length--) {
                best[length] = Math.max(best[length], 10 * best[length - 1] + digit);
            }
        }
        return Math.max(best[1], Math.max(best[2], best[3]));
    }
}
```

## Signature

```java
public int findMaxNumber(int[] digits)
```

## Test cases

**Case 1**

```
Input:    digits = [7, 2, 3, 3, 4, 9]
Expected: 749
```

**Case 2**

```
Input:    digits = [0, 0, 5, 7]
Expected: 57
```

**Case 3**

```
Input:    digits = [3, 1, 9, 1, 5, 9]
Expected: 959
```

**Case 4**

```
Input:    digits = [1, 9, 2, 9, 4]
Expected: 994
```

**Case 5**

```
Input:    digits = [8, 8, 9, 6, 5]
Expected: 965
```
