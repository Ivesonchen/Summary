# Minimum Operations to Reduce to Zero

| Field | Value |
| --- | --- |
| Company | Twosigma |
| Difficulty | MEDIUM |
| Topics | MATH |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/twosigma/coding-questions/6982c645d92d0020410a9911/practice?questionId=698793abfedd959e9aa444b7 |

## Problem

*(This question is a variation of the LeetCode question [397. Integer Replacement
](https://leetcode.com/problems/integer-replacement/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a positive integer `n`. Your task is to reduce this number to zero using as few steps as possible.

In one move, you can add or subtract any power of two (E.g. 1, 2, 4, 8, 16, …). You may make the number negative during the process.

Return the **minimum** number of moves required to make `n` become `0`.

**Constraints:**
- 1 ≤ `n` < `$$2^{31} -1$$`


**Example 1:**
> **Input:** n = 5
> **Output:** 2
> **Explanation:** One way to reach zero in two steps:
> -  `$$5 - 2^2 = 1$$`
> -  `$$1 - 2^0 = 0$$`

**Example 2:**
> **Input:** n = 21
> **Output:** 3

**Example 3:**
> **Input:** n = 1
> **Output:** 1

## 推荐算法

**按最低两位贪心选择加一进位或减一消位**

偶数的最低位本来就是零，右移只是把后续幂次统一缩小，不算一次操作。奇数必须用到当前最低位。末两位是 01 时减一，11 时加一，把相邻的 1 通过进位合并，使下一位也能跳过。

初始正整数为 n。每次加减后至少能右移一位，时间 O(log(n + 1))，额外空间 O(1)。

## 伪代码

```text
操作次数置零，从最低位开始考察当前数
当前数还大于 0 时重复
    若是偶数，直接除以 2 并继续，不计操作
    若只剩 1，返回已有次数加一
    若除以 4 余 1，就减一，否则加一
    将本次加减计为一次操作
若当前数已归零，返回累计次数
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int getMinOperations(int n) {
        int moves = 0;

        while (n > 0) {
            if (n % 2 == 0) {
                n /= 2;
            } else {
                if (n == 1) {
                    return moves + 1;
                }
                if (n % 4 == 1) {
                    n -= 1;
                } else {
                    n += 1;
                }
                moves += 1;
            }
        }

        return moves;
    }
}
```

## Signature

```java
public int getMinOperations(int n)
```

## Test cases

**Case 1**

```
Input:    n = 5
Expected: 2
```

**Case 2**

```
Input:    n = 21
Expected: 3
```

**Case 3**

```
Input:    n = 1
Expected: 1
```

**Case 4**

```
Input:    n = 3
Expected: 2
```

**Case 5**

```
Input:    n = 15
Expected: 2
```

**Case 6**

```
Input:    n = 100
Expected: 3
```

**Case 7**

```
Input:    n = 1023
Expected: 2
```

**Case 8**

```
Input:    n = 1048575
Expected: 2
```
