# Build Smallest Number

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | HARD |
| Topics | STRING, HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68dd8357fb98b196fa54054a/practice?questionId=68dd8441fb98b196fa54054b |

## Problem

Given an array of single-digit integers `digits`, your task is to use all elements of `digits` exactly once to form the **smallest possible non-negative integer** by concatenating the digits in any order.

* The result must be returned as a string and should not contain any leading zeros unless the result itself is `"0"`.
* You must use every digit from `digits` exactly once.

**Constraints:**

* `$$1$$` ≤ `digits.length` ≤ `$$100$$`
* `$$0$$` ≤ `digits[i]` ≤ `$$9$$`

**Example 1:**

> **Input:** digits = [8, 7, 1]
> **Output:** "178"
> **Explanation:** Concatenating the digits in ascending order gives "178", which is the smallest possible positive number.

**Example 2:**

> **Input:** digits = [0, 4, 0]
> **Output:** "4"

**Example 3:**

> **Input:** digits = [9, 1, 3, 9, 0, 0, 5]
> **Output:** "13599"

## 推荐算法

**按数字频次从小到大拼接，再规范化前导零**

位数相同时，越靠左的数字越小，结果就越小。这里允许先把零放在最前面，再按示例去掉前导零，例如 0、4、0 先拼成 004，最后返回 4。只需十个计数器，不必比较排序。

设数字数为 n。时间 O(n)，计数空间 O(1)，拼接和返回字符串占 O(n) 空间。

## 伪代码

```text
按 0 至 9 分别统计每种数字出现多少次
按数字从小到大的顺序，把每种数字按出现次数写入结果
从结果开头跳过所有的 0
若没有非零数字，返回字符串 "0"
否则从第一个非零数字起返回剩余字符串
```

## Solution

```java
import java.util.*;
import java.math.*;

public class Solution {
    public String smallestNumber(int[] digits) {
        int[] freq = new int[10];
        for (int digit : digits) {
            freq[digit] = freq[digit] + 1;
        }

        StringBuilder result = new StringBuilder();
        for (int digit = 0; digit <= 9; digit++) {
            while (freq[digit] > 0) {
                freq[digit] = freq[digit] - 1;
                result.append(digit); // append digits in ascending order
            }
        }

        int index = 0;
        while (index < result.length() && result.charAt(index) == '0') {
            index = index + 1; // skip leading zeros
        }
        return (index == result.length()) ? "0" : result.substring(index);
    }
}
```

## Signature

```java
public String smallestNumber(int[] digits)
```

## Test cases

**Case 1**

```
Input:    digits = [8, 7, 1]
Expected: "178"
```

**Case 2**

```
Input:    digits = [0, 4, 0]
Expected: "4"
```

**Case 3**

```
Input:    digits = [9, 1, 3, 9, 0, 0, 5]
Expected: "13599"
```

**Case 4**

```
Input:    digits = [4, 7, 4, 0, 3, 4, 0, 9, 1]
Expected: "1344479"
```

**Case 5**

```
Input:    digits = [0, 0, 0]
Expected: "0"
```

**Case 6**

```
Input:    digits = [1, 2, 3, 4, 5]
Expected: "12345"
```

**Case 7**

```
Input:    digits = [0, 1, 0, 0]
Expected: "1"
```
