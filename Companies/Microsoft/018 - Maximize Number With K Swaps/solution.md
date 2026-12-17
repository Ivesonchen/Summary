# Maximize Number With K Swaps

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | EASY |
| Topics | GREEDY |
| Interview stage | ONSITE, SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6854b9dcc201117d348a25d0/practice?questionId=6854bafdc201117d348a25d2 |

## Problem

Given a string `s` representing a positive integer and an integer `k`. You can perform an operation `k` times. In one operation, you can choose any digit in `s` that is not "5" and replace it with "5".

Your task is to find the largest possible number that can be obtained by performing **exactly** `k` such operations. If it's impossible to perform exactly `k` operations (for example, if `k` is greater than the number of non-"5" digits), return an empty string.

**Constraints:**
*   1 ≤ `s.length` ≤ 1000
* 0 ≤ `k`  ≤ 1000.
*   String `s` consists only of digits (`'0'` - `'9'`) and does not have leading zeros.

**Example 1:**
> **Input:** s = "165232", k = 3
**Output:** "565552"
**Explanation:** The maximum number we can achieve by replacing 3 numbers with 5 is "565552",  all other alternative plans result in smaller numbers.

**Example 2:**
> **Input:** s = "183955", k = 3
**Output:** "585555"

**Example 3:**
> **Input:** s = "5567855", k = 4
**Output:** ""

## 推荐算法

**从高位优先增大数字，剩余次数从低位开始用**

题目中的操作是把一个非 5 数字改成 5，并非交换两位。等长十进制数由第一个不同位决定大小，所以能变大的位置越靠左越值得改。必须恰好操作 k 次时，若还要改大于 5 的数字，就尽量保留高位。

数字串长 n。计数和两次定向扫描共需 O(n) 时间，可修改的字符数组和结果占 O(n) 空间。

## 伪代码

```text
数出所有不等于 5 的位置，若少于 k 个就返回空串
把原串复制到可修改的字符数组
从左往右扫描，只要还有次数，就将小于 5 的数字改成 5，每改一位扣一次
若次数仍有剩余，从右往左扫描
    只把大于 5 的数字改成 5，直到剩余次数为 0
将数组拼成字符串返回，k 原本为 0 时结果不变
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public String maximizeNumberWithKSwaps(String s, int k) {
        int nonFiveCount = 0;
        for (char c : s.toCharArray()) {
            if (c != '5') {
                nonFiveCount++;
            }
        }

        if (k > nonFiveCount) {
            return "";
        }

        char[] sChars = s.toCharArray();
        int n = sChars.length;

        // Greedily change digits less than '5' from left to right
        for (int i = 0; i < n && k > 0; i++) {
            if (sChars[i] < '5') {
                sChars[i] = '5';
                k--;
            }
        }

        // If K moves are still left, change digits greater than '5' from right to left
        if (k > 0) {
            for (int i = n - 1; i >= 0 && k > 0; i--) {
                if (sChars[i] > '5') {
                    sChars[i] = '5';
                    k--;
                }
            }
        }

        return new String(sChars);
    }
}
```

## Signature

```java
public String maximizeNumberWithKSwaps(String s, int k)
```

## Test cases

**Case 1**

```
Input:    s = "165232"
Input:    k = 3
Expected: "565552"
```

**Case 2**

```
Input:    s = "183955"
Input:    k = 3
Expected: "585555"
```

**Case 3**

```
Input:    s = "5567855"
Input:    k = 4
Expected: ""
```

**Case 4**

```
Input:    s = "987"
Input:    k = 2
Expected: "955"
```

**Case 5**

```
Input:    s = "123"
Input:    k = 0
Expected: "123"
```
