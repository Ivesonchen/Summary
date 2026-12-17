# Match Cyclic Shift to Descending Sequence

| Field | Value |
| --- | --- |
| Company | Ebay |
| Difficulty | EASY |
| Topics | ARRAY, SIMULATION |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/ebay/coding-questions/6a1900e3c81f779dc6a2319e/practice?questionId=6a19022ac81f779dc6a231ab |

## Problem

For an array `nums` of length `n` and a non-negative integer `t` with `0 ≤ t < n`, a **cyclic `t`-shift** of `nums` is the array obtained by taking the last `t` elements of `nums` and moving them, in order, to the front.  Concretely:

- `t = 0` leaves the array unchanged: `[nums[0], nums[1], ..., nums[n-1]]`.
- `t = 1` produces `[nums[n-1], nums[0], nums[1], ..., nums[n-2]]`.
- `t = 2` produces `[nums[n-2], nums[n-1], nums[0], nums[1], ..., nums[n-3]]`.
- `t = n-1` produces `[nums[1], nums[2], ..., nums[n-1], nums[0]]`.

You are given an array `nums` that is a permutation of the integers `1, 2, ..., n`, where `n`  is the length of `nums` array. Find the integer `t` with `0 ≤ t < n` such that the cyclic `t`-shift of `nums` equals the **descending** sequence `[n, n - 1, ..., 1]`. If no such `t` exists, return `-1`.

**Constraints:**
- 3 ≤ `nums.length` ≤ 100
- 1 ≤ `nums[i]` ≤ `nums.length`
- `nums` contains each integer in [1, `nums.length`] exactly once.

**Example 1:**
> **Input:** nums = [3, 2, 1, 5, 4]
> **Output:** 2
> **Explanation:** Moving the last 2 elements (5 and 4) to the front of [3, 2, 1, 5, 4] produces [5, 4, 3, 2, 1], which is the descending sequence of length 5. So the answer is 2.

**Example 2:**
> **Input:** nums = [1, 4, 2, 3]
> **Output:** -1

**Example 3:**
> **Input:** nums = [1, 5, 4, 3, 2]
> **Output:** 4

## 推荐算法

**枚举右移量，用原下标直接检查移位后的目标值**

右移 t 位后，原下标 i 对应的位置是 (i + t) 对 n 取余。降序排列在位置 j 上必须是 n − j，所以无须复制或真的移动数组。只要发现一个不符的位置，就能排除当前移位量。

设数组长 n。看似两重循环，但只有唯一的 t 能通过首元素检查，其余都立刻退出，所以总时间 O(n)，额外空间 O(1)。

## 伪代码

```text
依次尝试右移量 t 从 0 到 n − 1
    从原数组的第一个元素起逐个检查
        计算新位置 j = (i + t) 对 n 的余数
        若原值不等于 n − j，立即改试下一个 t
    所有位置都符合时返回 t
全部尝试都失败则返回 -1
```

## Solution

```java
class Solution {
    public int matchCyclicShift(int[] nums) {
        int n = nums.length;

        for (int t = 0; t < n; t++) {
            boolean isMatch = true;
            for (int i = 0; i < n; i++) {
                int newPosition = (i + t) % n;
                int expectedValue = n - newPosition;
                if (nums[i] != expectedValue) {
                    isMatch = false;
                    break;
                }
            }
            if (isMatch) {
                return t;
            }
        }

        return -1;
    }
}
```

## Signature

```java
public int matchCyclicShift(int[] nums)
```

## Test cases

**Case 1**

```
Input:    nums = [3, 2, 1, 5, 4]
Expected: 2
```

**Case 2**

```
Input:    nums = [1, 4, 2, 3]
Expected: -1
```

**Case 3**

```
Input:    nums = [1, 5, 4, 3, 2]
Expected: 4
```

**Case 4**

```
Input:    nums = [2, 1, 5, 4, 3]
Expected: 3
```

**Case 5**

```
Input:    nums = [4, 3, 2, 1, 6, 5]
Expected: 2
```

**Case 6**

```
Input:    nums = [1, 2, 3]
Expected: -1
```

**Case 7**

```
Input:    nums = [3, 2, 1]
Expected: 0
```
