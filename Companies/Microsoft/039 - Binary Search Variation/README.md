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
