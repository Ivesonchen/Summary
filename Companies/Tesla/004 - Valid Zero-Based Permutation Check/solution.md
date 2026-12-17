# Valid Zero-Based Permutation Check

| Field | Value |
| --- | --- |
| Company | Tesla |
| Difficulty | EASY |
| Topics | ARRAY |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/tesla/coding-questions/69cb1cc0ff3ebde766cedbbc/practice?questionId=69cb2283ff3ebde766cedbdd |

## Problem

You are given an integer array `nums` of length `n`. Determine whether `nums` is a permutation of `[0, 1, 2, ..., n-1]`. A valid permutation contains every integer from `0` to `n-1` **exactly once**. Array values may include integers outside this range. You may modify `nums` in-place, and your solution must use ***O(1)* extra space**.

**Constraints:**
- 1 ≤ `nums.length` ≤ 10<sup>5</sup>
- -10<sup>4</sup> ≤ `nums[i]` ≤ 10<sup>4</sup>

**Example 1:**
> **Input:** nums = [0, 1, 2, 3]
> **Output:** true
> **Explanation:** The array contains every value from 0 to 3 exactly once, forming a valid permutation of [0, 1, 2, 3].

**Example 2:**
> **Input:** nums = [2, 0, 1]
> **Output:** true

**Example 3:**
> **Input:** nums = [0, 1, 1, 3]
> **Output:** false

## 推荐算法

**原地把每个值换到同号下标**

合法排列中的值 x 只有一个目标位置 x。当前位置不对时，若目标位置已经放着 x，就找到了重复值。否则一次交换至少能固定一个新位置，重查原位置也不会导致平方级遍历。

数组长度为 n。时间 O(n)，额外空间 O(1)，会改动输入数组。

## 伪代码

```text
令待检查下标 i 从 0 开始
只要 i 还在数组内，就读出该处的值 x
    若 x 等于 i，前进一格，继续检查
    若 x 小于 0 或不小于 n，立即返回假
    若下标 x 已存放 x，说明重复，返回假
    交换下标 i 和 x 的值，留在 i 检查换来的数
所有位置都归位后返回真
```

## Solution

```java
class Solution {
    public boolean isPermutation(int[] nums) {
        int n = nums.length;
        int i = 0;

        while (i < n) {
            int x = nums[i];

            if (x == i) {
                i++;
            } else if (x < 0 || x >= n) {
                return false;
            } else if (nums[x] == x) {
                return false;
            } else {
                int temp = nums[i];
                nums[i] = nums[x];
                nums[x] = temp;
            }
        }

        return true;
    }
}
```

## Signature

```java
public boolean isPermutation(int[] nums)
```

## Test cases

**Case 1**

```
Input:    nums = [0, 1, 2, 3]
Expected: true
```

**Case 2**

```
Input:    nums = [2, 0, 1]
Expected: true
```

**Case 3**

```
Input:    nums = [0, 1, 1, 3]
Expected: false
```

**Case 4**

```
Input:    nums = [1, 2, 3, 4]
Expected: false
```

**Case 5**

```
Input:    nums = [0]
Expected: true
```

**Case 6**

```
Input:    nums = [-1, 0, 1]
Expected: false
```

**Case 7**

```
Input:    nums = [3, 2, 1, 0]
Expected: true
```

**Case 8**

```
Input:    nums = [0, 0, 0, 0]
Expected: false
```
