# Binary Search Variation

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6795546b010c9ed2f849b1f6/practice?questionId=67955715010c9ed2f849b1f7 |

## Problem

Given a sorted array of integers (which may include duplicates) and a target value, implement a function to perform a binary search. If the target is present, return the index of its first occurrence. If the target is absent, return the index of the closest element that does not exceed the target.

**Constraints:**
- The array is sorted in ascending order.
- The array contains at least one element.
- The target is an integer within the range of the array's elements.

**Example 1:**
> **Input:** array = [1,3,5,6,7,8,13,58,69,74,89,105], target = 13
**Output:** 6
**Explanation:** The target 13 exists at index 6.

**Example 2:**
> **Input:** array = [1,3,5,6,7,8,13,58,69,74,89,105], target = 14
**Output:** 6
**Explanation:** 13 is the closest to 14 and does not exceed the target.

**Example 3:**
> **Input:** array = [1,2,2,2,3,4,5], target = 2
**Output:** 1
**Explanation:** The target 2 exists at indices 1, 2, and 3. The function returns the first occurrence at index 1.

## 推荐算法

**二分定位第一个不小于目标的元素，未命中就取前一项**

找到相等值也继续向左查，才能保留第一次出现的位置。搜索结束后左指针指向第一个不小于目标的位置，右指针指向最后一个小于目标的位置。两者正好覆盖命中和缺失两种情况。

设有序数组长 n。搜索区间每次至少缩小一半，时间 O(log(n+1))，空间 O(1)。

## 伪代码

```text
用左右指针圈定整个数组，包含两个端点
只要左端不超过右端，就检查区间中点
    中点值小于目标时，把左端移到中点之后
    否则把右端移到中点之前，即使相等也不停止
若左端仍在数组内且值等于目标，返回左端下标
否则返回右端下标，没有更小的数时返回 −1
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int binarySearch(int[] array, int target) {
        int left = 0;
        int right = array.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (array[mid] == target) {
                right = mid - 1;
            } else if (array[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        // 1) If `left` is in range and is exactly the target:
        if (left < array.length && array[left] == target) {
            return left;
        }

        // 2) Otherwise, `right` is our candidate for the largest <= target
        if (right >= 0) {
            return right;
        }

        // 3) If `right` is < 0, then every element in nums is > target => no valid "closest under"
        return -1;
    }
}
```

## Signature

```java
public int binarySearch(int[] array, int target)
```

## Test cases

**Case 1**

```
Input:    array = [1, 3, 5, 6, 7, 8, 13, 58, 69, 74, 89, 105]
Input:    target = 13
Expected: 6
```

**Case 2**

```
Input:    array = [1, 3, 5, 6, 7, 8, 13, 58, 69, 74, 89, 105]
Input:    target = 14
Expected: 6
```

**Case 3**

```
Input:    array = [1, 2, 2, 2, 3, 4, 5]
Input:    target = 2
Expected: 1
```

**Case 4**

```
Input:    array = [1, 3, 3, 5, 6, 7, 7, 8, 13, 58, 69, 74, 89, 105]
Input:    target = 3
Expected: 1
```

**Case 5**

```
Input:    array = [1, 3, 5, 6, 7, 8, 13, 58, 69, 74, 89, 105]
Input:    target = 9
Expected: 5
```

**Case 6**

```
Input:    array = [1, 3, 5, 6, 7, 8, 13, 58, 69, 74, 89, 105]
Input:    target = 12
Expected: 5
```

**Case 7**

```
Input:    array = [1, 2, 2, 2, 4, 5]
Input:    target = 3
Expected: 3
```
