# Chunk a List of Lists

| Field | Value |
| --- | --- |
| Company | Squarepoint |
| Difficulty | EASY |
| Topics | ARRAY |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/squarepoint/coding-questions/69bf10aa21f6ab4226963d67/practice?questionId=69bf10b121f6ab4226963d68 |

## Problem

A data stream is delivered as several integer chunks stored in `data`.

Treat all inner lists in `data` as one **continuous** stream while preserving their original order. Read the first inner list from left to right, then the second, and continue until all values have been processed.

Return the stream as consecutive buffers of size `k`. Each buffer should contain **exactly** `k` elements whenever possible. If the stream ends with fewer than `k` values, return one final buffer containing all **remaining** elements.

**Constraints:**
- 1 ≤ `data.length` ≤ `$$10^5$$`
- 0 ≤ `data[i].length` ≤ `$$10^5$$`
- 1 ≤ `k` ≤ `$$10^5$$`

**Example 1:**
> **Input:** data = [[1, 2, 3, 4, 5, 6], [7, 8], [9]], k = 3
> **Output:** [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
> **Explanation:** Reading the chunks in order gives the stream [1, 2, 3, 4, 5, 6, 7, 8, 9]. Grouping that stream into consecutive buffers of size 3 produces three full buffers.

**Example 2:**
> **Input:** data = [[1, 2]], k = 3
> **Output:** [[1, 2]]

**Example 3:**
> **Input:** data = [[1, 2], [], [3, 4, 5], [6]], k = 4
> **Output:** [[1, 2, 3, 4], [5, 6]]

## 推荐算法

**跨输入块保留未满缓冲区，每攒够 k 个数就输出**

内层列表只描述数据是怎样送来的，不能决定输出块的边界。只要记住上次尚未凑齐的部分，下一批就能接着填。满块交给结果后换一个新缓冲区，避免接下来的写入改动已输出的块。

设有 m 个内层列表、共 n 个数。空列表也要访问，时间 O(m + n)，当前缓冲区占 O(k) 空间，结果共占 O(n) 空间。

## 伪代码

```text
准备空的结果列表和一个空缓冲区
依次读取各个输入块，空块直接跳过
    从左到右把每个数追加到当前缓冲区
    每当凑满 k 个数，就把整块交给结果，换成新的空缓冲区
    块读完时不输出尚未填满的部分，让下一块接着填
所有输入结束后，若缓冲区非空，再把它作为最后一块加入结果
返回按原顺序分好的数据块
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<List<Integer>> bufferStream(List<List<Integer>> data, int k) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> buffer = new ArrayList<>();

        for (List<Integer> chunk : data) {
            for (Integer value : chunk) {
                buffer.add(value);

                if (buffer.size() == k) {
                    result.add(buffer);
                    buffer = new ArrayList<>();
                }
            }
        }

        if (!buffer.isEmpty()) {
            result.add(buffer);
        }

        return result;
    }
}
```

## Signature

```java
public List<List<Integer>> bufferStream(List<List<Integer>> data, int k)
```

## Test cases

**Case 1**

```
Input:    data = [[1, 2, 3, 4, 5, 6], [7, 8], [9]]
Input:    k = 3
Expected: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
```

**Case 2**

```
Input:    data = [[1, 2]]
Input:    k = 3
Expected: [[1, 2]]
```

**Case 3**

```
Input:    data = [[1, 2], [], [3, 4, 5], [6]]
Input:    k = 4
Expected: [[1, 2, 3, 4], [5, 6]]
```

**Case 4**

```
Input:    data = [[1], [2, 3], [4], [5, 6]]
Input:    k = 2
Expected: [[1, 2], [3, 4], [5, 6]]
```

**Case 5**

```
Input:    data = [[], [], []]
Input:    k = 5
Expected: []
```

**Case 6**

```
Input:    data = [[4], [], [5, 6]]
Input:    k = 1
Expected: [[4], [5], [6]]
```

**Case 7**

```
Input:    data = [[10, 11, 12, 13, 14]]
Input:    k = 2
Expected: [[10, 11], [12, 13], [14]]
```
