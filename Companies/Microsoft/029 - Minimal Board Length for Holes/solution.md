# Minimal Board Length for Holes

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH, GREEDY |
| Interview stage | OA, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67d33c395e44a1b0c201ee93/practice?questionId=67d33f6a488516fd8ad5a064 |

## Problem

You have `$$n$$` holes on the surface of an old table, each hole's position given in an integer array `arr`. You want to cover all these holes using exactly **two** boards of the same positive integer length. If a board of length `$$L$$` is placed at position `$$X$$`, it will cover any hole whose position is in the range `$$[X, X + L]$$` inclusively.

Return the **minimum** possible board length `$$L$$` such that two boards cover all holes. You may assume that the position of every hole is unique.

 **Constraints:**
- 1 ≤ `$$n$$` ≤ 10<sup>5</sup>
- 1 ≤ `arr[i]` ≤ 10<sup>9</sup>
- The minimum possible board length must be a positive integer.
- It is guaranteed that it is always possible to cover all the holes with exactly two boards.

**Example 1:**
> **Input:** arr = [11, 20, 15]
> **Output:** 4
> **Explanation:** One board (with length 4) can cover holes at 11 and 15, and another board covers the hole at 20.
> <img src="https://res.cloudinary.com/algro/image/upload/v1742436616/production/post/67d33c395e44a1b0c201ee93/rh2nmut5lrpwxako5qe4.jpg" alt="" height="150" width="600" />

**Example 2:**
> **Input:** arr = [15, 20, 9, 11]
> **Output:** 5

**Example 3:**
> **Input:** arr = [1, 5, 10, 15, 20]
> **Output:** 9

## 推荐算法

**二分正整数板长，每次从最左未覆盖的孔开始铺板**

给定板长后，要盖住最左的孔，把板的左端正好放在该孔上就能向右覆盖得最远。对下一个未覆盖的孔重复同样的选择即可。板长越大越容易覆盖，若一块就够，第二块也可以重叠放置。即使只有一个孔，长度也至少为 1。

有 n 个孔，最远两孔的距离为 D。排序和二分检查共需 O(n log(n + 1) + n log(D + 2)) 时间，检查额外空间 O(1)，Java 排序最坏可用 O(n) 辅助空间。

## 伪代码

```text
将孔的位置升序排列，板长下界取 1，上界取 1 和首尾距离的较大者
只要上下界不同，就试两者的下中点 L
    从第一个孔开始，最多使用两块板
        把板左端放在最左未覆盖孔 x 上，跳过所有位置不大于 x + L 的孔
    若所有孔都已覆盖，就把上界降到 L
    否则把下界升到 L + 1
返回两界相遇时的最小正整数板长
```

## Solution

```java
import java.util.Arrays;

class Solution {
    public int minimumBoardLength(int[] arr) {
        Arrays.sort(arr);
        int lo = 1, hi = Math.max(1, arr[arr.length - 1] - arr[0]);
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (canCoverWithTwoBoards(arr, mid)) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }

    private boolean canCoverWithTwoBoards(int[] arr, int length) {
        int first = 0;
        for (int used = 0; used < 2 && first < arr.length; used++) {
            int end = arr[first] + length;
            while (first < arr.length && arr[first] <= end) first++;
        }
        return first == arr.length;
    }
}
```

## Signature

```java
public int minimumBoardLength(int[] arr)
```

## Test cases

**Case 1**

```
Input:    arr = [11, 20, 15]
Expected: 4
```

**Case 2**

```
Input:    arr = [15, 20, 9, 11]
Expected: 5
```

**Case 3**

```
Input:    arr = [1, 5, 10, 15, 20]
Expected: 9
```

**Case 4**

```
Input:    arr = [3, 8, 12, 18]
Expected: 6
```

**Case 5**

```
Input:    arr = [5, 10, 15, 25, 30]
Expected: 10
```
