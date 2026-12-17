# Circular Prime Number Check

| Field | Value |
| --- | --- |
| Company | Oracle |
| Difficulty | MEDIUM |
| Topics | MATH |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/oracle/coding-questions/68fd473647bea664c0bba33b/practice?questionId=68fd47ba47bea664c0bba33c |

## Problem

Given a positive integer `n`, determine if it is a **circular prime**. A circular prime is a number such that **every** cyclic rotation of its decimal digits is also prime. A rotation consists of moving the leftmost digit of `n` to the end, and repeating this operation as many times as there are digits.

A prime number is a positive integer greater than `1` that has no positive divisors other than `1` and itself. By convention, `1` is not considered a prime number.

Return `true` if `n` is a circular prime, or `false` otherwise.

**Constraints:**

* 1 ≤ `n` ≤ `$$10^9$$`
* The decimal representation of `n` contains no digit `0`.

**Example 1:**
> **Input:** n = 197
> **Output:** true
> **Explanation:** 197 is a circular prime because when you treat it like a string and rotate it, 197 → 971 → 719, every rotation is still a prime number.

**Example 2:**
> **Input:** n = 23
> **Output:** false

**Example 3:**
> **Input:** n = 2
> **Output:** true

## 推荐算法

**用整除和取余轮换首位，每次试除到平方根**

一个合数必有不超过其平方根的因子，排除偶数后只需试奇数。输入不含 0，所以每次把首位移到末尾都不会改变位数。检查与位数相同的轮数，就覆盖了包括原数在内的所有循环移位。

设十进制位数为 d，最大轮换值为 M。时间 O(d√M)，轮换与试除只用常数个变量，含获取位数的临时字符串空间 O(d)。

## 伪代码

```text
若原数小于 2，返回假；否则求位数 d，令基数为 10 的 d−1 次方
从原数开始检查 d 次
    当前数为 2 时通过素数检查；其他小于 2 的数或偶数直接返回假
    对其余数试除从 3 到平方根的所有奇数，只要整除就返回假
    用当前数除以基数，商是首位，余数是其余部分
    把余数乘 10 再加首位，得到下一轮的数
所有轮次通过就返回真
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public boolean isCircularPrime(int n) {
        if (n < 2) return false;

        int len = digits(n);
        long base = (long) Math.pow(10, len - 1);
        long cur = n;

        for (int i = 0; i < len; i++) {
            if (!isPrime(cur)) return false;

            // Move head to tail
            long first = cur / base;
            long rest = cur % base;
            cur = rest * 10 + first;
        }
        return true;
    }

    private boolean isPrime(long x) {
        if (x < 2) return false;
        if (x == 2) return true;
        if (x % 2 == 0) return false;

        long limit = (long) Math.sqrt(x);
        for (long d = 3; d <= limit; d += 2) {
            if (x % d == 0) return false;
        }
        return true;
    }

    private int digits(int x) {
        return String.valueOf(x).length();
    }
}
```

## Signature

```java
public boolean isCircularPrime(int n)
```

## Test cases

**Case 1**

```
Input:    n = 2
Expected: true
```

**Case 2**

```
Input:    n = 23
Expected: false
```

**Case 3**

```
Input:    n = 197
Expected: true
```

**Case 4**

```
Input:    n = 119
Expected: false
```

**Case 5**

```
Input:    n = 11
Expected: true
```

**Case 6**

```
Input:    n = 113
Expected: true
```

**Case 7**

```
Input:    n = 1
Expected: false
```

**Case 8**

```
Input:    n = 1999999973
Expected: false
```
