# Make Array Bitonic

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | GREEDY |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/677de038052a260e01657067/practice?questionId=677de134052a260e01657068 |

## Problem

You are given an array `arr` of `n` integers. In a single operation, you can reduce any element of the array by 1. Find the minimum number of operations required to transform the array into a **bitonic array**.

A bitonic array satisfies the following conditions:

1. It may have a prefix and/or suffix consisting only of zeros.
2. The non-zero part of the array must strictly increase from `1` to a peak value `k` and then decrease back to `1`.

Example of a valid bitonic array: [0, 1, 2, 3, 2, 1, 0, 0].

**Constraints:**
- 1 <= `n` <= `$$10^5$$`
- 0 <= `arr[i]` <= `$$10^9$$`

**Example 1:**
> **Input:** arr = [3, 3, 3, 3, 3]
> **Output:** 6
> **Explanation:** Final Array: [1, 2, 3, 2, 1]. The minimal number of operations required is 1 + 2 + 0 + 2 + 1 = 6.

**Example 2:**
> **Input:** arr = [1, 1, 3, 1, 1]
> **Output:** 3
> **Explanation:** Final Array: [0, 1, 2, 1, 0]. The minimal number of operations required is 1 + 0 + 1 + 2 + 0 = 3

**Example 3:**
> **Input:** arr = [1, 2, 1, 3, 2]
> **Output:** 5
> **Explanation:** Final Array: [1, 2, 1, 0, 0] or [0, 0, 1, 2, 1]. The minimal number of operations required is  0 + 0 + 0 + 3 + 2 = 5 or 1 + 2 + 0 + 1 + 1 = 5

## 推荐算法

**双向限制坡高，保留面积最大的单峰**

按示例，非零部分每步恰好升降 1，峰高 k 的总和是 k²。只能减少元素，所以最少操作等于原总和减去能保留的最大平方数。从两端各限制一次高度，就能同时满足两侧的坡度和每个位置的原值上限。

数组长 n。时间 O(n)，原地记录左侧上限，辅助空间 O(1)。总和与平方用 long，答案超出 int 时抛出 ArithmeticException。

## 伪代码

```text
从左往右扫，边界高度设为 0，累加每个位置的原值
    本格高度取原值与左邻高度加 1 中较小的数，写回数组
把右边界高度和最高峰都设为 0
从右往左扫每一格
    再把高度限制在右邻高度加 1 以内，更新最高峰 k
返回原总和减去 k²，若全为 0 则费用也为 0
```

## Solution

```java
class Solution {
    public int makeArrayBitonic(int[] arr) {
        long total = 0;
        int height = 0;
        for (int i = 0; i < arr.length; i++) {
            total += arr[i];
            height = Math.min(arr[i], height + 1);
            arr[i] = height;
        }
        height = 0;
        long peak = 0;
        for (int i = arr.length - 1; i >= 0; i--) {
            height = Math.min(arr[i], height + 1);
            peak = Math.max(peak, height);
        }
        return Math.toIntExact(total - peak * peak);
    }
}
```

## Signature

```java
public int makeArrayBitonic(int[] arr)
```

## Test cases

**Case 1**

```
Input:    arr = [3, 3, 3, 3, 3]
Expected: 6
```

**Case 2**

```
Input:    arr = [1, 1, 3, 1, 1]
Expected: 3
```

**Case 3**

```
Input:    arr = [1, 2, 1, 3, 2]
Expected: 5
```

**Case 4**

```
Input:    arr = [9, 9, 0, 9, 9]
Expected: 35
```
