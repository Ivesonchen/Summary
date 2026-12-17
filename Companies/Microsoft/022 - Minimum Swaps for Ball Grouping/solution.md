# Minimum Swaps for Ball Grouping

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67fc0b06216af53465a721d9/practice?questionId=67fc0d33216af53465a721dd |

## Problem

Given a string where each character represents a colored ball — `'R'` for red and `'W'` for white — determine the minimum number of adjacent swaps required to group all the **red balls** into one contiguous segment. In one move, you can only swap two adjacent balls. Return `0` if no swap is required.

**Constraints:**
- The input is a non-empty string consisting only of characters `'R'` and `'W'`.

**Example 1:**
> **Input:** balls = "WRRWWR"
> **Output:** 2
> **Explanation:** The third red ball moves from index 5 to 3, which requires 2 swaps.

**Example 2:**
> **Input:** balls = "RW"
> **Output:** 0

**Example 3:**
> **Input:** balls = "WWW"
> **Output:** 0

## 推荐算法

**让中间的红球不动，按原次序向两边排紧**

红球互换没有收益。若连续段从 x 开始，第 i 个红球要移到 x+i，下标从 0 起算。总步数就是各个「原位置减 i」到 x 的距离之和。这些数仍有序，取其中位数作起点能使总距离最小。

设球数为 n，红球有 r 个。时间 O(n)，记录位置的空间 O(r+1)。按返回类型假设步数能用 int 表示。

## 伪代码

```text
从左到右记录每个红球的下标
红球不足两个就返回 0
令 m 为红球数除以 2 的整数部分，起点取第 m 个红球的下标减 m
按原顺序枚举编号 i 从 0 开始的红球
    把原下标与目标下标「起点加 i」之差的绝对值累加到步数
返回总步数
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int minSwapsToGroupR(String balls) {
        List<Integer> redIndices = new ArrayList<>();

        for (int i = 0; i < balls.length(); i++) {
            if (balls.charAt(i) == 'R') {
                redIndices.add(i);
            }
        }

        int countR = redIndices.size();
        // If there are no red balls, no swap is needed.
        if (countR == 0) {
            return 0;
        }
        // A single red ball is not valid for grouping.
        if (countR == 1) {
            return 0;
        }

        // Find the median of red ball positions.
        int m = countR / 2;
        int median = redIndices.get(m);
        int swaps = 0;

        // For each red ball, calculate the distance from the target position in a contiguous block.
        // The target for the i-th red ball is (median - m + i)
        for (int i = 0; i < countR; i++) {
            int target = median - m + i;
            swaps += Math.abs(redIndices.get(i) - target);
        }

        return swaps;
    }
}
```

## Signature

```java
public int minSwapsToGroupR(String balls)
```

## Test cases

**Case 1**

```
Input:    balls = "WRRWWR"
Expected: 2
```

**Case 2**

```
Input:    balls = "RW"
Expected: 0
```

**Case 3**

```
Input:    balls = "WWW"
Expected: 0
```

**Case 4**

```
Input:    balls = "WWRRW"
Expected: 0
```

**Case 5**

```
Input:    balls = "RWRWRWR"
Expected: 4
```

**Case 6**

```
Input:    balls = "RRWWWWRR"
Expected: 8
```

**Case 7**

```
Input:    balls = "WRRRRRWRW"
Expected: 1
```
