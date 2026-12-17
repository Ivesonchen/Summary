# Collatz Sequence Steps

| Field | Value |
| --- | --- |
| Company | Bloomberg |
| Difficulty | MEDIUM |
| Topics | DYNAMIC_PROGRAMMING, MEMOIZATION |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/bloomberg/coding-questions/68d833adae12841706c1fc57/practice?questionId=68d833b5ae12841706c1fc58 |

## Problem

The **Collatz conjecture** defines a process for any positive integer. Given an integer `n`, perform the following operations repeatedly until `n` becomes 1:

* If `n` is **even**, replace `n` with `n / 2`.
* If `n` is **odd**, replace `n` with `3 * n + 1`.

It is conjectured that this process will always reach `1`, no matter the starting value of `n`. Your task is to determine how many steps it takes for a given `n` to reach `1`.

**Constraints:**

-   `$$1$$` ≤ `n` ≤ `$$10^{\text{6}}$$`

**Example 1:**

> **Input:** n = 6
> **Output:** 8
> **Explanation:** The sequence for n = 6 proceeds as follows:
> * Step 1: 6 is even, so the next number is 6 / 2 = 3.
> * Step 2: 3 is odd, so the next number is 3 * 3 + 1 = 10.
> * Step 3: 10 is even, so the next number is 10 / 2 = 5.
> * Step 4: 5 is odd, so the next number is 3 * 5 + 1 = 16.
> * Step 5: 16 is even, so the next number is 16 / 2 = 8.
> * Step 6: 8 is even, so the next number is 8 / 2 = 4.
> * Step 7: 4 is even, so the next number is 4 / 2 = 2.
> * Step 8: 2 is even, so the next number is 2 / 2 = 1.

**Example 2:**

> **Input:** n = 1
> **Output:** 0

**Example 3:**

> **Input:** n = 3
> **Output:** 7

## 推荐算法

**沿数列前进，碰到已知答案后倒推步数**

同一个数的后续变化完全确定，因此一条路径一旦汇入已知路径，后面的步数就可以直接复用。从终点往回走，每退一个位置只多一步。奇数变换可能让数值暂时超过 int，推荐版本用 long 保存中间值。

设本次首次经过 k 个数，平均时间 O(k + 1)，临时空间 O(k)。多次调用累计缓存空间与遇到的不同数的数量成正比。

## 伪代码

```text
把 1 到达自身的距离记作 0
从 n 开始，只要还不知道当前数的距离：
    记下当前数，偶数减半，奇数变成原数的三倍加一
读出第一个有缓存的数的剩余步数
按相反顺序取出路径上的数，每次把步数加一并记入缓存
返回 n 对应的步数
```

## Solution

```java
import java.util.*;

class Solution {
    private final Map<Long, Integer> steps = new HashMap<>();

    public Solution() {
        steps.put(1L, 0);
    }

    public int collatzSteps(int n) {
        List<Long> path = new ArrayList<>();
        long value = n;
        while (!steps.containsKey(value)) {
            path.add(value);
            value = value % 2 == 0 ? value / 2 : 3 * value + 1;
        }
        int distance = steps.get(value);
        for (int i = path.size() - 1; i >= 0; i--) {
            steps.put(path.get(i), ++distance);
        }
        return distance;
    }
}
```

## Signature

```java
public int collatzSteps(int n)
```

## Test cases

**Case 1**

```
Input:    n = 6
Expected: 8
```

**Case 2**

```
Input:    n = 1
Expected: 0
```

**Case 3**

```
Input:    n = 3
Expected: 7
```

**Case 4**

```
Input:    n = 16
Expected: 4
```

**Case 5**

```
Input:    n = 27
Expected: 111
```

**Case 6**

```
Input:    n = 10
Expected: 6
```

**Case 7**

```
Input:    n = 5
Expected: 5
```

**Case 8**

```
Input:    n = 20
Expected: 7
```

**Case 9**

```
Input:    n = 100000
Expected: 128
```

**Case 10**

```
Input:    n = 97
Expected: 118
```
