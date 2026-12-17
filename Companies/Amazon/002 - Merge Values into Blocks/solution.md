# Merge Values into Blocks

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | HARD |
| Topics | UNION_FIND |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/6a31cf0a5117d1b543567dc9/practice?questionId=6a31cf175117d1b543567dcc |

## Problem

You are given an array `arr` of `n` integers. In one operation, you choose any two **distinct** values `x` and `y` that appear in `arr` and replace **every** occurrence of `x` with `y`.
Return the **minimum** number of operations needed to make the array valid.

An array is valid if every distinct value forms exactly one **contiguous block**. This means that for any value `v`, all occurrences of `v` must appear next to each other in a single continuous segment. Values do **not** all need to be the same. For example,
- `[1, 1, 2, 2, 3]` is valid because each distinct value appears in one contiguous block.
- `[1, 2, 1, 3]` is not valid because value `1` appears in two separated blocks, with value `2` between them.

If `arr` is already valid, return `0`.

**Constraints:**
- 1 ≤ `n` ≤ 1000
- 1 ≤ `arr[i]` ≤ 1000

**Example 1:**
> **Input:** arr = [1, 2, 1]
> **Output:** 1
> **Explanation:** Value 1 appears at two positions with value 2 between them. Replacing every occurrence of 2 with 1 yields [1, 1, 1], where 1 forms a single contiguous block. One operation is sufficient.

**Example 2:**
> **Input:** arr = [1, 2, 3, 1, 2, 3]
> **Output:** 2
> **Explanation:** One way to make the array valid is:
> - Replace every occurrence of 2 with 1, giving [1, 1, 3, 1, 1, 3].
> - Replace every occurrence of 3 with 1, giving [1, 1, 1, 1, 1, 1].
>
> Now the only remaining distinct value is 1, so it forms a single contiguous block

**Example 3:**
> **Input:** arr = [1, 2, 1, 2]
> **Output:** 1

## 推荐算法

**按最后出现位置切出无法再拆的最小区间**

全局替换不会把两个原来相等的值变成不同的值。如果一个值跨过某个切分点，它的两次出现之间最终就只能有同一种值。把当前区间内所有值的最远位置都纳入，便找到了能独立处理的最小块。

设数组长 n、不同值有 d 种。平均时间 O(n)，额外空间 O(d)。

## 伪代码

```text
先扫描一遍，记录每种值的最后出现位置
从左到右扫描，当前区间的右边界先设为起点
    看到一个值，就把右边界延长到能覆盖它最后出现的位置
    扫到右边界时，说明这段里的值都不会再出现，完成块数加一
每块内的不同值合成一种，需要的次数是种类数减一
返回全局不同值的种类数减去完成块数
```

## Solution

```java
import java.util.*;

class Solution {
    public int minOperations(int[] arr) {
        Map<Integer, Integer> last = new HashMap<>();
        for (int i = 0; i < arr.length; i++) last.put(arr[i], i);
        int end = 0, blocks = 0;
        for (int i = 0; i < arr.length; i++) {
            end = Math.max(end, last.get(arr[i]));
            if (i == end) blocks++;
        }
        return last.size() - blocks;
    }
}
```

## Signature

```java
public int minOperations(int[] arr)
```

## Test cases

**Case 1**

```
Input:    arr = [1, 2, 1]
Expected: 1
```

**Case 2**

```
Input:    arr = [1, 2, 3, 1, 2, 3]
Expected: 2
```

**Case 3**

```
Input:    arr = [1, 2, 1, 2]
Expected: 1
```

**Case 4**

```
Input:    arr = [1, 2, 1, 3, 4, 3]
Expected: 2
```

**Case 5**

```
Input:    arr = [1, 2, 3, 4, 1, 2, 3, 4]
Expected: 3
```

**Case 6**

```
Input:    arr = [5]
Expected: 0
```

**Case 7**

```
Input:    arr = [1, 1, 2, 2, 3, 3]
Expected: 0
```

**Case 8**

```
Input:    arr = [1, 2, 3, 1]
Expected: 2
```
