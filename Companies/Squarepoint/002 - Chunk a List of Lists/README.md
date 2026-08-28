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
