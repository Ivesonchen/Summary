# Non-Consecutive Process Scheduling

| Field | Value |
| --- | --- |
| Company | Citadel |
| Difficulty | EASY |
| Topics | MATH |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/citadel/coding-questions/68f562c3577eec16d6b9c92b/practice?questionId=68fd382047bea664c0bba31e |

## Problem

*(This question is a variation of the LeetCode question [276. Paint Fence](https://leetcode.com/problems/paint-fence/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are a scheduler for a computing cluster. You need to assign `nProcesses` distinct processes to `nIntervals` available time slots.

A valid schedule must follow one critical rule: no single process can be assigned to two consecutive time slots.

Your task is to calculate the total number of valid scheduling arrangements. Since the answer can be very large, you must return the result **modulo** 10<sup>9</sup> + 7.

**Constraints:**
- 1 ≤ `nIntervals` ≤ 10<sup>9</sup>
- 1 ≤ `nProcesses` ≤ 10<sup>9</sup>

**Example 1:**
> **Input:** nProcesses = 2, nIntervals = 3
> **Output:** 2
> **Explanation:** Let the two processes be P1 and P2, the valid schedules are (P1, P2, P1) and (P2, P1, P2).

**Example 2:**
> **Input:** nProcesses = 3, nIntervals = 2
> **Output:** 6

**Example 3:**
> **Input:** nProcesses = 1, nIntervals = 2
> **Output:** 0

## 推荐算法

**用乘法原理计数，再用快速幂取模**

首个时段可选任意进程。之后每个时段只需排除上一个进程，不管前面怎么安排都恰好有 p−1 种选择。因此 p 个进程和 t 个时段共有 p 乘以 (p−1) 的 t−1 次方种排法。

时段数为 t。每轮把指数减半，时间 O(log(t + 1))，辅助空间 O(1)。

## 伪代码

```text
取模数 M = 1000000007，底数设为 p−1，指数设为 t−1，幂值先设为 1
当指数大于 0 时
    若指数为奇数，把当前底数乘入幂值并对 M 取余
    将底数平方后对 M 取余，指数整除 2
把首个时段的 p 种选择乘以幂值，对 M 取余后返回
```

## Solution

```java
class Solution {
    private static final long MOD = 1_000_000_007L;

    public int countValidSchedules(int nProcesses, int nIntervals) {
        long exponent = nIntervals - 1;

        long powerTerm = modPow(nProcesses - 1, exponent, MOD);

        long result = (nProcesses * powerTerm) % MOD;
        return (int) result;
    }

    private long modPow(long base, long exp, long mod) {
        long result = 1L;
        base %= mod;

        while (exp > 0) {
            if ((exp & 1) == 1) {
                result = (result * base) % mod;
            }
            base = (base * base) % mod;
            exp >>= 1;
        }
        return result;
    }
}
```

## Signature

```java
public int countValidSchedules(int nProcesses, int nIntervals)
```

## Test cases

**Case 1**

```
Input:    nProcesses = 2
Input:    nIntervals = 3
Expected: 2
```

**Case 2**

```
Input:    nProcesses = 3
Input:    nIntervals = 2
Expected: 6
```

**Case 3**

```
Input:    nProcesses = 1
Input:    nIntervals = 2
Expected: 0
```

**Case 4**

```
Input:    nProcesses = 1
Input:    nIntervals = 1
Expected: 1
```

**Case 5**

```
Input:    nProcesses = 5
Input:    nIntervals = 1
Expected: 5
```

**Case 6**

```
Input:    nProcesses = 1000
Input:    nIntervals = 1000
Expected: 74695680
```

**Case 7**

```
Input:    nProcesses = 1000000000
Input:    nIntervals = 1000000000
Expected: 137450696
```

**Case 8**

```
Input:    nProcesses = 1000000007
Input:    nIntervals = 2
Expected: 0
```
