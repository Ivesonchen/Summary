# One-Hot Encoding of An Array

| Field | Value |
| --- | --- |
| Company | Netflix |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/netflix/coding-questions/68f599cda269f53ea0eff88f/practice?questionId=68f599dba269f53ea0eff890 |

## Problem

Given an integer array `arr`, return its **one-hot encoded** matrix as a 2D array.

In a one-hot encoding:
- Each **row** represents one element from `arr`.
- Each **column** corresponds to one of the unique values that appear in `arr`, arranged in **ascending order**.
- For each element `arr[i]`, the cell at row `i` and the column matching `arr[i]` is set to `1`, and all other cells in that row are `0`.

In other words, the number of columns equals the number of distinct values in `arr`, and the order of the columns follows the sorted order of these distinct values.

**Constraints:**
- 1 ≤ `arr.length` ≤ `$$10^5$$`
- `$$-10^8$$` ≤ `arr[i]` ≤ `$$10^8$$`
- All elements of arr are integers.

**Example 1:**
> **Input:** arr = [3, 1, 0, 2, 2, 3, 0, 1]
> **Output:** [[0, 0, 0, 1],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 1, 0, 0],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[1, 0, 0, 0],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 0, 1, 0],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 0, 1, 0],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 0, 0, 1],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[1, 0, 0, 0],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 1, 0, 0]]
> **Explanation:** The distinct values are [0, 1, 2, 3] after sorting in ascending order
> - 1st number is **3**: Place a 1 in Column 3 → [0, 0, 0, 1]
> - 2nd number is **1**: Place a 1 in Column 1 → [0, 1, 0, 0]
> - 3rd number is **0**: Place a 1 in Column 0 → [1, 0, 0, 0]
> - 4th number is **2**: Place a 1 in Column 2 → [0, 0, 1, 0]
> - 5th number is **2**: Place a 1 in Column 2 → [0, 0, 1, 0]
> - 6th number is **3**: Place a 1 in Column 3 → [0, 0, 0, 1]
> - 7th number is **0**: Place a 1 in Column 0 → [1, 0, 0, 0]
> - 8th number is **1**: Place a 1 in Column 1 → [0, 1, 0, 0]

**Example 2:**
> **Input:** arr = [5, 5, 5, 5]
> **Output:** [[1], [1], [1], [1]]
> **Explanation:** The distinct values are [5] after sorting in ascending order
> - 1st number is **5**: Place a 1 in Column 0 → [1]
> - The same applies to the rest

**Example 3:**
> **Input:** arr = [-1, 2, -1, 2, 0]
> **Output:** [[1, 0, 0],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 0, 1],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[1, 0, 0],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 0, 1],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 1, 0]]
> **Explanation:** The distinct values are [-1, 0, 2] after sorting in ascending order
> - 1st number is **-1**: Place a 1 in Column 0 → [1, 0, 0]
> - 2nd number is **2**: Place a 1 in Column 2 → [0, 0, 1]
> - 3rd number is **-1**: Place a 1 in Column 0 → [1, 0, 0]
> - 4th number is **2**: Place a 1 in Column 2 → [0, 0, 1]
> - 5th number is **0**: Place a 1 in Column 1 → [0, 1, 0]

## 推荐算法

**将不同值升序编号，每行只在对应列写入 1**

列表示值的大小次序，行则必须保留输入顺序。先去重再排序，不管原值有多大或是否为负数，都只占一个连续列号。重复值会在各自的行中标记同一列。

设原数组长 n，不同值数 d。含矩阵初始化的平均时间 O(n+d log(d+1)+nd)，辅助空间 O(d)，输出空间 O(nd)，不同值很多时矩阵本身可能很大。

## 伪代码

```text
把数组元素加入集合去重
将不同值升序排列，按顺序建立从值到列号 0 至 d−1 的映射
分配 n 行 d 列的全零矩阵
按输入次序逐行处理
    查出当前元素对应的列，只将这一格设为 1
返回矩阵
```

## Solution

```java
import java.util.*;

public class Solution {
    public int[][] oneHotEncode(int[] arr) {
        // Collect unique elements and sort them
        Set<Integer> set = new HashSet<>();
        for (int num : arr) {
            set.add(num);
        }
        List<Integer> uniqueList = new ArrayList<>(set);
        Collections.sort(uniqueList);

        // Map unique values to their column indices
        Map<Integer, Integer> valToIdx = new HashMap<>();
        int idx = 0;
        for (int val : uniqueList) {
            valToIdx.put(val, idx);
            idx = idx + 1;
        }
        int colCount = uniqueList.size();
        int rowCount = arr.length;

        // Fill one-hot matrix
        int[][] res = new int[rowCount][colCount];
        for (int i = 0; i < rowCount; i = i + 1) {
            int col = valToIdx.get(arr[i]);
            res[i][col] = 1;
        }
        return res;
    }
}
```

## Signature

```java
public int[][] oneHotEncode(int[] arr)
```

## Test cases

**Case 1**

```
Input:    arr = [3, 1, 0, 2, 2, 3, 0, 1]
Expected: [[0, 0, 0, 1], [0, 1, 0, 0], [1, 0, 0, 0], [0, 0, 1, 0], [0, 0, 1, 0], [0, 0, 0, 1], [1, 0, 0, 0], [0, 1, 0, 0]]
```

**Case 2**

```
Input:    arr = [5, 5, 5, 5]
Expected: [[1], [1], [1], [1]]
```

**Case 3**

```
Input:    arr = [-1, 2, -1, 2, 0]
Expected: [[1, 0, 0], [0, 0, 1], [1, 0, 0], [0, 0, 1], [0, 1, 0]]
```

**Case 4**

```
Input:    arr = [1000000000, -1000000000, 0]
Expected: [[0, 0, 1], [1, 0, 0], [0, 1, 0]]
```

**Case 5**

```
Input:    arr = [7]
Expected: [[1]]
```

**Case 6**

```
Input:    arr = [1, 2, 3, 4]
Expected: [[1, 0, 0, 0], [0, 1, 0, 0], [0, 0, 1, 0], [0, 0, 0, 1]]
```

**Case 7**

```
Input:    arr = [4, 2, 4, 6, 2]
Expected: [[0, 1, 0], [1, 0, 0], [0, 1, 0], [0, 0, 1], [1, 0, 0]]
```
