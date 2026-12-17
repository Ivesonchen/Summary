# Find Optimal Moves

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | EASY |
| Topics | GREEDY |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/678e7198fa7ce9616e190fbb/practice?questionId=678e72f4fa7ce9616e190fbc |

## Problem

You are given an array `arr`, initially represented by an array of the same length filled with zeros.  In each move, you can select a continuous subarray and increase every element in that subarray by `1`.

Find the **minimum** number of moves required to transform the initial zero-filled array into the target array `arr`.

**Constraints:**
- 1 ≤ N ≤ 100,000
- Elements of `arr` range from 0 to 1,000,000,000
- The required number of moves is guaranteed not to exceed 1,000,000,000

**Example 1:**
> **Input:** arr = [2, 1, 3]
**Output:** 4
**Explanation:** A possible sequence of moves is: [0, 0, 0] → [1, 1, 1] → [2, 1, 1] → [2, 1, 2] → [2, 1, 3].

**Example 2:**
> **Input:** arr = [2, 2, 0, 0, 1]
**Output:** 3

**Example 3:**
> **Input:** arr = [5, 4, 2, 4, 1]
**Output:** 7

## 推荐算法

**把最少操作数化成首项与所有正向增量之和**

把每次区间加一看成从某个位置开始、在某个位置结束的一次操作。当前位置比左邻高出的部分必须在这里新开操作。若高度下降，只需让多余的操作在前一格结束。因此所有正增量之和既是下界，也确实能做到。

数组长 n。扫描时间 O(n)，只维护操作总数，额外空间 O(1)。

## 伪代码

```text
第一个位置需要的操作数就是目标数组的首项
从第二个位置开始，依次比较当前值和左邻
    若当前值更大，就把两者的差加入操作数
    若当前值更小或相等，沿用已有操作即可，不增加次数
返回累计的操作数
```

## Solution

```java
class Solution {
  public int calculateMoves(int[] arr) {
    int n = arr.length;

    int moves = arr[0]; // We need at least arr[0] moves to reach the first element's value
    for (int i = 1; i < n; ++i) {
      // If current element is greater than the previous one,
      // we need extra moves to reach it
      if (arr[i] > arr[i - 1]) {
        moves += (arr[i] - arr[i - 1]);
      }
    }

    return moves;
  }
}
```

## Signature

```java
public int calculateMoves(int[] arr)
```

## Test cases

**Case 1**

```
Input:    arr = [2, 1, 3]
Expected: 4
```

**Case 2**

```
Input:    arr = [2, 2, 0, 0, 1]
Expected: 3
```

**Case 3**

```
Input:    arr = [5, 4, 2, 4, 1]
Expected: 7
```
