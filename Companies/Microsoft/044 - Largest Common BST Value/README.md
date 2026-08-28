# Largest Common BST Value

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH_TREE |
| Interview stage | ONSITE, SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67708803366afdc1233e4ffa/practice?questionId=67709b6d366afdc1233e4ffc |

## Problem

Given the roots of two Binary Search Trees (BSTs) containing integer values, find the greatest common integer present in both trees. If there is no common integer, return -1.

**Constraints:**
- The number of nodes in both trees is in the range `$$[1, 10^5]$$`.
- `$$-10^9 \leq \text{Node.val} \leq 10^9$$`
- Both trees are valid BSTs.

**Example 1:**
> **Input:** root1 = [5, 3, 7], root2 = [9, 5, 12, null, 7]
**Output:** 7
**Explanation:**  The common integers are 5 and 7. The greatest common integer is 7.
>- **Tree 1:**
>
> ![image](https://res.cloudinary.com/algro/image/upload/v1735428360/preprod/post/67708803366afdc1233e4ffa/uysm0xt77hhvk92oezzr.jpg)
> - **Tree 2:**
> 
> ![image](https://res.cloudinary.com/algro/image/upload/v1735428504/preprod/post/67708803366afdc1233e4ffa/ykdtndrdnkxj16y1s5nu.jpg)

**Example 2:**
> **Input:** root1 = [10, 5, 15, 3, 7, 12, 18], root2 = [20, 15, 25, 10, 18]
**Output:** 18  

**Example 3:**
> **Input:** root1 = [9, 5, 12, 3, 7, 10], root2 = [7, 3, 10, null, 5, null, 13]
**Output:** 10

## Signature

```java
public int findLargestNumber(TreeNode root1, TreeNode root2)
```

## Test cases

**Case 1**

```
Input:    root1 = [5, 3, 7]
Input:    root2 = [9, 5, 12, null, 7]
Expected: 7
```

**Case 2**

```
Input:    root1 = [10, 5, 15, 3, 7, 12, 18]
Input:    root2 = [20, 15, 25, 10, 18]
Expected: 18
```

**Case 3**

```
Input:    root1 = [9, 5, 12, 3, 7, 10]
Input:    root2 = [7, 3, 10, null, 5, null, 13]
Expected: 10
```
