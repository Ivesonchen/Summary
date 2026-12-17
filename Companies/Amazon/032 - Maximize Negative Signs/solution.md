# Maximize Negative Signs

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | EASY |
| Topics | HEAP |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67a4d3262a9ed767fa215432/practice?questionId=67a4d4ca2a9ed767fa215433 |

## Problem

Given a sequence of *n* natural numbers `$$a_1, a_2, ..., a_n$$`, you are to assign a sign ("+" or "-") to each `$$a_i$$` such that the cumulative sum of the signed `$$a_1 + a_2 + ... + a_i$$` remains positive for each `$$i$$` in `$$1 ≤ i ≤ n$$`. Your task is to maximize the number of assigned negative signs, while still satisfying the above condition.

**Constraints:**

- `$$1 ≤ n ≤ 100000$$`
- `$$1 ≤ a_i ≤ 10^9$$`

**Example 1:**
> **Input:** arr = [3, 2, 1, 1, 1, 1]
> **Output:** 4
> **Explanation:** In the given example, an optimal way to assign the signs could be: "+3", "+2", "-1", "-1", "-1", "-1". This assignment keeps all prefix sums positive, while still maximizing the number of negative signs.

**Example 2:**
> **Input:** arr = [5, 4, 3, 2, 1]
> **Output:** 3

**Example 3:**
> **Input:** arr = [10, 1, 1, 1, 1]
> **Output:** 4

## 推荐算法

**优先尝试负号，当前缀不再为正时撤销代价最大的负号**

把一个数从负号改成正号能增加它的两倍。若必须少用一个负号，改动最大的一个能给后面留下最多余量，而且只会让之前的前缀更大。按题面严格大于 0 判断，原用例 5 的四个负号会让总和为 0，因此应为 3 个。

时间 O(n log n)，最大堆空间 O(n)。前缀和用 long，避免大数累加溢出。

## 伪代码

```text
总和从 0 开始，最大堆保存目前用负号的数值
每读到一个正数 x，先给它负号，从总和中减去 x 并入堆
    若总和仍为正，保留这次选择
    否则从堆中取出最大值，把它改用正号，给总和加回该值的两倍
结束时堆中的元素数就是最多能使用的负号数
```

## Solution

```java
import java.util.*;

class Solution {
    public int maximizeNegativeSigns(int[] arr) {
        PriorityQueue<Integer> negative = new PriorityQueue<>(Comparator.reverseOrder());
        long sum = 0;
        for (int x : arr) {
            sum -= x;
            negative.add(x);
            if (sum <= 0) sum += 2L * negative.remove();
        }
        return negative.size();
    }
}
```

## Signature

```java
public int maximizeNegativeSigns(int[] arr)
```

## Test cases

**Case 1**

```
Input:    arr = [3, 2, 1, 1, 1, 1]
Expected: 4
```

**Case 2**

```
Input:    arr = [5, 4, 3, 2, 1]
Expected: 3
```

**Case 3**

```
Input:    arr = [10, 1, 1, 1, 1]
Expected: 4
```

**Case 4**

```
Input:    arr = [1, 1, 1, 1, 1]
Expected: 2
```

**Case 5**

```
Input:    arr = [7, 2, 3, 1, 1]
Expected: 4
```

**Case 6**

```
Input:    arr = [1, 1000000000, 1, 1, 1]
Expected: 3
```

**Case 7**

```
Input:    arr = [100, 50, 30, 20, 10]
Expected: 3
```
