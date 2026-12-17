# Merge Unique Arrays

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | EASY |
| Topics | ARRAY |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6a4816493588ba8acc693046/practice?questionId=6a48164d3588ba8acc693047 |

## Problem

*(This question is a variation of the LeetCode question [88. Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/description//). If you haven't completed that question yet, it is recommended to solve it first.)*

Given two sorted integer arrays `nums1` and `nums2`, merge them into one sorted array with every **distinct** value appearing exactly once, in ascending order.

Both `nums1` and `nums2` are guaranteed to be already sorted in non-decreasing order.

**Constraints:**
- 0 ≤ `nums1.length`, `nums2.length` ≤ `$$10^5$$`
- `$$-10^9$$` ≤ `nums1[i]`, `nums2[i]` ≤ `$$10^9$$`

**Example 1:**
> **Input:** nums1 = [1, 2, 2, 4, 7], nums2 = [2, 3, 4, 4, 5]
> **Output:** [1, 2, 3, 4, 5, 7]
> **Explanation:** Combining both arrays gives the values [1, 2, 2, 2, 3, 4, 4, 4, 5, 7]. Keeping only one copy of each distinct value in ascending order produces [1, 2, 3, 4, 5, 7].

**Example 2:**
> **Input:** nums1 = [1, 1, 2, 2, 3, 5, 5], nums2 = [1, 2, 2, 4, 5, 5, 6]
> **Output:** [1, 2, 3, 4, 5, 6]

**Example 3:**
> **Input:** nums1 = [1, 3, 5], nums2 = [2, 4, 6]
> **Output:** [1, 2, 3, 4, 5, 6]

## 推荐算法

**按大小归并两个有序数组，只追加与末项不同的值**

两个数组各自有序，较小的表头一定是尚未处理的最小值。归并后同一个整数的所有副本会连续出现，所以只需和最后一次输出比较，就能同时去掉数组内部和跨数组的重复值。

两个数组长 m、n，合并后有 d 个不同值。时间 O(m + n)，暂存列表和结果数组都占 O(d) 空间。

## 伪代码

```text
两个指针分别指向各自数组的开头，准备空结果列表
只要还有任一数组未耗尽
    若第二个耗尽，或第一个还有元素且当前值不大于第二个，就从第一个取值
    否则从第二个取值，只推进取值一侧的指针
    若结果为空或新值不同于最后一项，才把新值追加进去
将结果转成整数数组返回，两个输入都空时得到空数组
```

## Solution

```java
import java.util.*;

class Solution {
    public int[] mergeUniqueArrays(int[] nums1, int[] nums2) {
        List<Integer> values = new ArrayList<>();
        int first = 0;
        int second = 0;

        // Merge both sorted arrays while skipping repeated output values
        while (first < nums1.length || second < nums2.length) {
            int next;

            if (second == nums2.length || (first < nums1.length && nums1[first] <= nums2[second])) {
                next = nums1[first];
                first = first + 1;
            } else {
                next = nums2[second];
                second = second + 1;
            }

            if (values.isEmpty() || values.get(values.size() - 1) != next) {
                values.add(next);
            }
        }

        int[] result = new int[values.size()];
        for (int i = 0; i < values.size(); i = i + 1) {
            result[i] = values.get(i);
        }

        return result;
    }

}
```

## Signature

```java
public int[] mergeUniqueArrays(int[] nums1, int[] nums2)
```

## Test cases

**Case 1**

```
Input:    nums1 = [1, 2, 2, 4, 7]
Input:    nums2 = [2, 3, 4, 4, 5]
Expected: [1, 2, 3, 4, 5, 7]
```

**Case 2**

```
Input:    nums1 = [1, 1, 2, 2, 3, 5, 5]
Input:    nums2 = [1, 2, 2, 4, 5, 5, 6]
Expected: [1, 2, 3, 4, 5, 6]
```

**Case 3**

```
Input:    nums1 = [1, 3, 5]
Input:    nums2 = [2, 4, 6]
Expected: [1, 2, 3, 4, 5, 6]
```

**Case 4**

```
Input:    nums1 = [-5, -3, -3, 0, 2, 2]
Input:    nums2 = [-4, -3, 0, 0, 1, 2]
Expected: [-5, -4, -3, 0, 1, 2]
```

**Case 5**

```
Input:    nums1 = [1, 1, 1, 2, 8, 9, 9]
Input:    nums2 = [3, 4, 4, 5, 8, 10]
Expected: [1, 2, 3, 4, 5, 8, 9, 10]
```

**Case 6**

```
Input:    nums1 = []
Input:    nums2 = []
Expected: []
```
