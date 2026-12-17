# Split Array with Equal Sum

| Field | Value |
| --- | --- |
| Company | Meta |
| Difficulty | EASY |
| Topics | ARRAY |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/meta/coding-questions/67db901200e020b60078a44b/practice?questionId=67db949600e020b60078a44d |

## Problem

Given an array of **positive** integers, find an index where the array can be split into two contiguous subarrays with equal sums. The element at the split index belongs to the left subarray, while the element immediately after starts the right subarray. If no valid split exists, return `-1`.

**Example 1:**
> **Input:** array = [1,2,1,1,3]
> **Output:** 2
> **Explanation:** The array's total sum is 8. By splitting the array at index 2, the left subarray [1,2,1] has a sum of 4, and the right subarray [1,3] also sums to 4.

**Example 2:**
> **Input:** array = [1,1,1,1,1,5]
> **Output:** 4

**Example 3:**
> **Input:** array = [1,2,3,4,6]
> **Output:** -1

## 推荐算法

**用长整数求总和，再找等于一半的前缀**

切分点本身归左边，所以要先加上当前位置再判断。总和必须是偶数，两边才可能相等。数组全为正数，前缀和严格增加，超过一半之后不会再降回来，没必要继续扫描。

数组长 n。最多扫描两遍，时间 O(n)，额外空间 O(1)。

## 伪代码

```text
用长整数累加所有元素，避免总和超出 int
总和为奇数就返回 -1，否则目标为总和的一半
左侧和从 0 开始，只扫描到倒数第二项，保证右侧非空
    先把当前值加入左侧和
    若已等于目标，返回当前下标，若已超过目标，停止扫描
没有找到合法切分点就返回 -1
```

## Solution

```java
public class Solution {
    public int findSplitIndex(int[] array) {
        long total = 0;
        for (int value : array) total += value;
        if (total % 2 != 0) return -1;
        long left = 0;
        for (int i = 0; i + 1 < array.length; i++) {
            left += array[i];
            if (left == total / 2) return i;
            if (left > total / 2) break;
        }
        return -1;
    }
}
```

## Signature

```java
public int findSplitIndex(int[] array)
```

## Test cases

**Case 1**

```
Input:    array = [1, 2, 1, 1, 3]
Expected: 2
```

**Case 2**

```
Input:    array = [1, 1, 1, 1, 1, 5]
Expected: 4
```

**Case 3**

```
Input:    array = [1, 2, 3, 4, 6]
Expected: -1
```

**Case 4**

```
Input:    array = [5, 2, 3]
Expected: 0
```

**Case 5**

```
Input:    array = [1, 1, 1, 1, 1]
Expected: -1
```
