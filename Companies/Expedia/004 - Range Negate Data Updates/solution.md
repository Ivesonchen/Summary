# Range Negate Data Updates

| Field | Value |
| --- | --- |
| Company | Expedia |
| Difficulty | EASY |
| Topics | ARRAY |
| Interview stage | OA |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/expedia/coding-questions/6a04eaf43141bbc31efdd670/practice?questionId=6a04eafa3141bbc31efdd672 |

## Problem

A data analyst is given an array `data` of integers representing daily data values. Elements may be positive, negative, or zero.

An array of range-negate updates is then applied in sequence. Each update `updates[i] = [l, r]` negates every element from index `l` to index `r` inclusively, using **1-based indexing**. Negating an element means multiplying it by `−1`.

Return the final state of the array after all updates have been applied.

**Constraints:**
- 1 ≤ `data.length` ≤ 10<sup>5</sup>
- 0 ≤ `updates.length` ≤ 10<sup>5</sup>
- -10<sup>9</sup> ≤ `data[i]` ≤ 10<sup>9</sup>
- 1 ≤ `updates[i][0]` ≤ `updates[i][1]` ≤ `data.length`

**Example 1:**
> **Input:** data = [1, -4, -5, 2], updates = [[2, 4], [1, 2]]
> **Output:** [-1, -4, 5, -2]
> **Explanation:**
> - Apply [2, 4]: negate indices 2–4, giving [1, 4, 5, -2].
> - Apply [1, 2]: negate indices 1–2, giving [-1, -4, 5, -2]. Index 2 was negated twice and returns to its original value; index 3 was negated once, changing -5 to 5.

**Example 2:**
> **Input:** data = [3, -1, 0, 7], updates = []
> **Output:** [3, -1, 0, 7]

**Example 3:**
> **Input:** data = [1, 2, 3, 4, 5], updates = [[1, 5]]
> **Output:** [-1, -2, -3, -4, -5]

## 推荐算法

**用差分数组统计每个位置被取反的次数**

一个数取反两次会还原，所以只需知道覆盖它的区间数是奇数还是偶数。把每个闭区间记成一次开始和一次结束，再累加差分，就能一次扫描得到所有位置的符号。

设数组长 n、更新 q 次。总时间 O(n + q)，差分数组和结果数组共占 O(n) 空间。

## 伪代码

```text
建立长度 n + 1 的全零差分数组
逐个读取从 1 开始计数的闭区间 [l,r]
    在下标 l − 1 加一，在下标 r 减一，后者是区间外的第一个位置
覆盖次数从零开始，按下标 0 到 n − 1 扫描
    累加当前差分，若次数为奇数则写入原值的相反数，否则照抄原值
返回新数组
```

## Solution

```java
class Solution {

    public int[] getFinalData(int[] data, int[][] updates) {
        int n = data.length;

        int[] diff = new int[n + 1];

        for (int[] update : updates) {
            int left = update[0] - 1;
            int right = update[1];

            diff[left] = diff[left] + 1;
            diff[right] = diff[right] - 1;
        }

        int[] result = new int[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            count = count + diff[i];

            if (count % 2 == 0) {
                result[i] = data[i];
            } else {
                result[i] = -data[i];
            }
        }

        return result;
    }
}
```

## Signature

```java
public int[] getFinalData(int[] data, int[][] updates)
```

## Test cases

**Case 1**

```
Input:    data = [1, -4, -5, 2]
Input:    updates = [[2, 4], [1, 2]]
Expected: [-1, -4, 5, -2]
```

**Case 2**

```
Input:    data = [3, -1, 0, 7]
Input:    updates = []
Expected: [3, -1, 0, 7]
```

**Case 3**

```
Input:    data = [1, 2, 3, 4, 5]
Input:    updates = [[1, 5]]
Expected: [-1, -2, -3, -4, -5]
```

**Case 4**

```
Input:    data = [10, 20, 30, 40, 50, 60]
Input:    updates = [[1, 3], [4, 6], [2, 5]]
Expected: [-10, 20, 30, 40, 50, -60]
```

**Case 5**

```
Input:    data = [1, 2, 3, 4, 5]
Input:    updates = [[1, 5], [2, 4], [3, 3]]
Expected: [-1, 2, -3, 4, -5]
```

**Case 6**

```
Input:    data = [-7]
Input:    updates = [[1, 1], [1, 1], [1, 1]]
Expected: [7]
```

**Case 7**

```
Input:    data = [0, -1000000000, 7, 1000000000, 0]
Input:    updates = [[1, 3], [2, 5], [3, 3], [4, 4]]
Expected: [0, -1000000000, -7, 1000000000, 0]
```

**Case 8**

```
Input:    data = [5, 6, 7, 8]
Input:    updates = [[1, 1], [4, 4]]
Expected: [-5, 6, 7, -8]
```
