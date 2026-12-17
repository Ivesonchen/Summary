# Apply Binary Array Operations

| Field | Value |
| --- | --- |
| Company | Capital_one |
| Difficulty | EASY |
| Topics | ARRAY, STRING |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/capital_one/coding-questions/69a35ccd6e73e4abccc9bfb6/practice?questionId=69a35cd56e73e4abccc9bfb7 |

## Problem

You are given a binary array `arr` containing only `0`s and `1`s, along with an array of string operations `ops`. Each operation modifies the array in one of two ways:

- Operation type `"1"`： Find the **leftmost** `0` in the array and set it to `1`. If no `0` exists, do nothing.
- Operation type `"2 <idx>"`: Set the element at index `idx` to `0` (0-indexed).

Apply all operations in order from left to right and return the final state of the array as a string, where each element is concatenated without separators.

**Constraints:**
- 1 ≤ `arr.length` ≤ `$$10^5$$`
- 0 ≤ `ops.length` ≤ `$$10^5$$`
- Each element of `arr` is `0` or `1`
- For operation `"2 idx"`, `idx` is always a valid index

**Example 1:**
> **Input:** arr = [0, 1, 0, 0, 1], ops = ["1", "2 3", "1", "2 0"]
> **Output:** "01101"
> **Explanation:** The operations are applied step by step:
> - "1": The leftmost 0 is at index 0, set it to 1. Array becomes [1, 1, 0, 0, 1].
> - "2 3": Set index 3 to 0. It is already 0, so the array remains [1, 1, 0, 0, 1].
> - "1": The leftmost 0 is at index 2, set it to 1. Array becomes [1, 1, 1, 0, 1].
> - "2 0": Set index 0 to 0. Array becomes [0, 1, 1, 0, 1].
> The final array [0, 1, 1, 0, 1] is returned as "01101".

**Example 2:**
> **Input:** arr = [0, 0, 0], ops = ["1", "1"]
> **Output:** "110"

**Example 3:**
> **Input:** arr = [1, 1, 1], ops = ["2 1", "2 2"]
> **Output:** "100"

## 推荐算法

**按顺序就地更新，每次从头找最左的零**

第二类操作可以把任意位置改回 0，包括上一次找到的位置左边。因此不能只从上次停下的地方继续找。直接从头扫描，遇到第一个 0 就改写并停止，能保证每次第一类操作至多改一位。

数组长 n，操作数 q，其中第一类有 a 次。按操作字符串长度有界计，最坏时间 O(n + q + an)，不计输出只需 O(1) 工作空间，结果缓冲占 O(n)。

## 伪代码

```text
按原顺序读取操作类型和可选的下标
    遇到类型 1，从下标 0 开始向右找
        找到第一个 0 就改成 1 并结束本次查找，若全是 1 则不改
    遇到类型 2，把指定的零基下标直接设为 0
操作结束后，从左到右把每一位拼起来
返回不含分隔符的字符串
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public String applyBinaryArrayOperations(int[] arr, String[] ops) {
        for (String op : ops) {
            String[] parts = op.split(" ");
            int type = Integer.parseInt(parts[0]);

            if (type == 1) {
                // find leftmost 0 and set to 1
                for (int i = 0; i < arr.length; i++) {
                    if (arr[i] == 0) {
                        arr[i] = 1;
                        break;
                    }
                }
            } else if (type == 2) {
                int idx = Integer.parseInt(parts[1]);
                arr[idx] = 0;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int val : arr) {
            sb.append(val);
        }

        return sb.toString();
    }
}
```

## Signature

```java
public String applyBinaryArrayOperations(int[] arr, String[] ops)
```

## Test cases

**Case 1**

```
Input:    arr = [0, 1, 0, 0, 1]
Input:    ops = ["1", "2 3", "1", "2 0"]
Expected: "01101"
```

**Case 2**

```
Input:    arr = [0, 0, 0]
Input:    ops = ["1", "1"]
Expected: "110"
```

**Case 3**

```
Input:    arr = [1, 1, 1]
Input:    ops = ["2 1", "2 2"]
Expected: "100"
```

**Case 4**

```
Input:    arr = [1, 1, 1]
Input:    ops = ["1", "1"]
Expected: "111"
```

**Case 5**

```
Input:    arr = [1, 0, 1]
Input:    ops = ["2 0", "1", "1"]
Expected: "111"
```

**Case 6**

```
Input:    arr = [0, 1, 0]
Input:    ops = []
Expected: "010"
```

**Case 7**

```
Input:    arr = [0]
Input:    ops = ["1", "2 0", "1"]
Expected: "1"
```
