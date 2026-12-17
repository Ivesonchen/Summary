# Array Generation Service

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | EASY |
| Topics | GREEDY |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67887337402dc47b67a14941/practice?questionId=678876fe402dc47b67a14944 |

## Problem

Your project team needs an array generator service to support software testing. The service must generate an integer array, `S`, based on specific rules and input parameters:

- `arr[n]` is an array of `n` positive integers.
- `state` is a string of length `n` containing characters '0' or '1'.
  - If `state[i] = '1'`: `arr[i]` is available.
  - If `state[i] = '0'`: `arr[i]` is blocked.

The process of generating `S` is performed exactly `m` times:
1. Choose any available `arr[i]` (where `state[i] = '1'`) and append it to `S`. The same element can be chosen multiple times.
2. For all indices where `state[i] = '0'` and `state[i-1] = '1'`, change `state[i]` to '1'.

Create the **lexicographically largest** sequence `S` after `m` operations.
**Constraints:**
- 1 ≤ n ≤ 1000
- 1 ≤ m ≤ 1000
- 1 ≤ arr[i] ≤ `$$10^5$$`
- `state` consists of '0' and '1' only.

**Example 1:**

> **Input:** arr = [5, 3, 4, 6], state = "1100", m = 5
> **Output:** [5, 5, 6, 6, 6]
> **Explanation:**
> | Operation | Available Elements (state) | Largest Element Chosen | Updated State | S (Result)      |
> |-----------|-----------------------------|-------------------------|---------------|-----------------|
> | 1         | 5, 3 ("1100")               | 5                       | "1110"        | [5]             |
> | 2         | 5, 3, 4 ("1110")            | 5                       | "1111"        | [5, 5]          |
> | 3         | 5, 3, 4, 6 ("1111")         | 6                       | "1111"        | [5, 5, 6]       |
> | 4         | 5, 3, 4, 6 ("1111")         | 6                       | "1111"        | [5, 5, 6, 6]    |
> | 5         | 5, 3, 4, 6 ("1111")         | 6                       | "1111"        | [5, 5, 6, 6, 6] |

**Example 2:**

> **Input:** arr = [9, 1, 7, 5], state = "1010", m = 6
> **Output:** [9, 9, 9, 9, 9, 9]

**Example 3:**

> **Input:** arr = [2, 4, 3, 1], state = "1001", m = 4
> **Output:** [2, 4, 4, 4]

## 推荐算法

**每轮取当前最大值，再同步开放右邻**

一次选择不会用掉元素，也不影响下一轮开放哪些位置。因此在第一个有不同选择的轮次，选较大的值一定能得到字典序更大的序列。假设初始至少有一个位置可用，否则无法做出第一次选择。

数组长 n，生成 m 项。每轮扫描两遍，时间 O(mn)，状态和待开放位置占 O(n)，连同结果列表共占空间 O(n + m)。

## 伪代码

```text
复制可用状态，准备空序列
重复 m 轮
    只在标为 1 的位置中找最大值，把它追加到序列
    扫描下标 1 到 n−1，记下本轮状态为 0 且左邻为 1 的所有位置
    扫描结束后再把这些位置一起改为 1，避免同一轮连续开放多格
返回生成的序列
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int[] arrayGeneratorService(int[] arr, String state, int m) {
        List<Integer> result = new ArrayList<>();
        char[] stateArray = state.toCharArray();
        int n = arr.length;

        for (int operation = 0; operation < m; operation++) {
            // Find the largest available element
            int maxAvailable = Integer.MIN_VALUE;
            for (int i = 0; i < n; i++) {
                if (stateArray[i] == '1') {
                    maxAvailable = Math.max(maxAvailable, arr[i]);
                }
            }

            // Append the largest available element to result
            result.add(maxAvailable);

            // Update the state array
            List<Integer> list_idx = new ArrayList<>();
            for (int i = 1; i < n; i++) {
                if (stateArray[i] == '0' && stateArray[i - 1] == '1') {
                    list_idx.add(i);
                }
            }
            for(int idx:list_idx) stateArray[idx]='1';
        }
        return result.stream().mapToInt(Integer::intValue).toArray();
     }
}
```

## Signature

```java
public int[] arrayGeneratorService(int[] arr, String state, int m)
```

## Test cases

**Case 1**

```
Input:    arr = [5, 3, 4, 6]
Input:    state = "1100"
Input:    m = 5
Expected: [5, 5, 6, 6, 6]
```

**Case 2**

```
Input:    arr = [9, 1, 7, 5]
Input:    state = "1010"
Input:    m = 6
Expected: [9, 9, 9, 9, 9, 9]
```

**Case 3**

```
Input:    arr = [2, 4, 3, 1]
Input:    state = "1001"
Input:    m = 4
Expected: [2, 4, 4, 4]
```

**Case 4**

```
Input:    arr = [8, 6, 5, 7]
Input:    state = "0110"
Input:    m = 7
Expected: [6, 7, 7, 7, 7, 7, 7]
```

**Case 5**

```
Input:    arr = [10, 2, 6, 8]
Input:    state = "1011"
Input:    m = 8
Expected: [10, 10, 10, 10, 10, 10, 10, 10]
```
