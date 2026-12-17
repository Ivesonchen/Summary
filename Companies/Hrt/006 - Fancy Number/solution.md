# Fancy Number

| Field | Value |
| --- | --- |
| Company | Hrt |
| Difficulty | MEDIUM |
| Topics | MATH, BIT_MANIPULATION |
| Interview stage | OA |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/hrt/coding-questions/69c0a13221f6ab42269647a5/practice?questionId=69c0a3ed21f6ab42269647c2 |

## Problem

A number is fancy if every digit in its base-4 representation is either `0` or `1`. For example, `17` is fancy because its base-4 representation is `101`, while `18` is not because its base-4 representation is `102`.

Given a positive integer `n`, return the number of fancy positive integers that are **strictly less than** `n`.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^9$$`

**Example 1:**
> **Input:** n = 18
> **Output:** 5
> **Explanation:** Numbers below are all the fancy positive integers smaller than 18, so the answer is 5.
> - 1 in base 4 is 1.
> - 4 in base 4 is 10.
> - 5 in base 4 is 11.
> - 16 in base 4 is 100.
> - 17 in base 4 is 101.

**Example 2:**
> **Input:** n = 6
> **Output:** 3

**Example 3:**
> **Input:** n = 1
> **Output:** 0

## 推荐算法

**按四进制位数分组，再统计第一个比上界小的位置**

合法正整数的四进制首位只能是 1，其余每位可以是 0 或 1。与 n 等长时，先保持前缀相同，直到某一位选得更小，余下各位就能自由选择。始终相同的那一个就是 n 本身，不能计入。

n 的四进制表示有 d 位。转换和逐位计数时间 O(d)，保存各位需要 O(d) 空间，d = O(log(n + 1))。

## 伪代码

```text
n 不超过 1 时返回 0，否则取出它从高到低的四进制数字
对于每种短于 n 的位数 t，先计入 2 的 t − 1 次方个数
若 n 的首位大于 1，所有同长度合法数都更小，加上 2 的 d − 1 次方后返回
否则从第二位起沿着相同前缀往后看，设当前位后面还有 r 位
    遇到 0 只能跟着选 0
    遇到 1，计入选 0 的 2 的 r 次方种后缀，再沿选 1 的分支继续
    遇到 2 或 3，两种选择都更小，加上 2 的 r + 1 次方后立即返回
走完所有位直接返回累计值，不把 n 本身算进去
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> toBaseFour(int n) {
        if (n == 0) {
            return Arrays.asList(0);
        }

        List<Integer> digits = new ArrayList<>();
        int value = n;
        while (value > 0) {
            digits.add(value % 4);
            value /= 4;
        }

        Collections.reverse(digits);
        return digits;
    }

    public int countFancy(int n) {
        if (n <= 1) {
            return 0;
        }

        List<Integer> digits = toBaseFour(n);
        int size = digits.size();
        int total = 0;

        int length = 1;
        while (length < size) {
            total += 1 << (length - 1);
            length++;
        }

        if (digits.get(0) == 0) {
            return total;
        }
        if (digits.get(0) > 1) {
            return total + (1 << (size - 1));
        }

        int index = 1;
        while (index < size) {
            int digit = digits.get(index);
            int remain = size - index - 1;

            // Count choices that make the current prefix smaller than n.
            if (digit == 1) {
                total += 1 << remain;
            } else if (digit > 1) {
                total += 1 << (remain + 1);
                return total;
            }

            index++;
        }

        return total;
    }
}
```

## Signature

```java
public int countFancy(int n)
```

## Test cases

**Case 1**

```
Input:    n = 18
Expected: 5
```

**Case 2**

```
Input:    n = 6
Expected: 3
```

**Case 3**

```
Input:    n = 1
Expected: 0
```

**Case 4**

```
Input:    n = 2
Expected: 1
```

**Case 5**

```
Input:    n = 64
Expected: 7
```

**Case 6**

```
Input:    n = 100
Expected: 15
```

**Case 7**

```
Input:    n = 1000000000
Expected: 32767
```
