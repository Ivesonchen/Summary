# Add Signed Arrays

| Field | Value |
| --- | --- |
| Company | Tiktok |
| Difficulty | EASY |
| Topics | STRING, MATH |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/tiktok/coding-questions/6862ec86eb0810914237aaef/practice?questionId=6862ed30eb0810914237aaf3 |

## Problem

Given two character arrays, each representing a signed base-10 integer (with an optional leading `'-'` for negative values), write a function that parses each array into its corresponding integer and returns the sum of these two integers.

**Constraints:**

* Each input array length is between 1 and 4.
* Parsed values are within \[-100, 100].
* Valid characters are `'0'` - `'9'` and an optional leading `'-'`.

**Example 1:**
> **Input:** num1 = \["1","2"], num2 = \["5"]
> **Output:** 17
> **Explanation:** 12 + 5 = 17.

**Example 2:**
> **Input:** num1 = \["-","1","0"], num2 = \["4"]
> **Output:** -6

**Example 3:**
> **Input:** num1 = \["0"], num2 = \["0"]
> **Output:** 0

## 推荐算法

**逐位累积十进制绝对值，最后恢复符号**

每多读一位，已经读出的数就左移一个十进制位，再加上新数字。负号不占数位，单独记下它，就可以用同一套规则解析正数和负数。

两个数组的长度为 m、n。时间 O(m + n)，额外空间 O(1)。

## 伪代码

```text
分别解析两个字符数组
    检查首字符是否为负号，若是则记为负数并跳过它
    从数值 0 开始依次读剩余字符
        将已有数值乘 10，加上当前字符与字符 0 的编码差
    若先前记为负数，对累积值取相反数
返回两个解析结果的和
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int addSignedArrays(char[] num1, char[] num2) {
        return parseArray(num1) + parseArray(num2);
    }

    private int parseArray(char[] num) {
        int result = 0;
        int startIndex = 0;
        boolean isNegative = false;

        // Check for negative sign
        if (num[0] == '-') {
            isNegative = true;
            startIndex = 1;
        }

        // Parse digits from left to right
        for (int i = startIndex; i < num.length; i++) {
            result = result * 10 + (num[i] - '0');
        }

        if (isNegative) {
            return -result;
        } else {
            return result;
        }
    }

}
```

## Signature

```java
public int addSignedArrays(char[] num1, char[] num2)
```

## Test cases

**Case 1**

```
Input:    num1 = ["1", "2"]
Input:    num2 = ["5"]
Expected: 17
```

**Case 2**

```
Input:    num1 = ["-", "1", "0"]
Input:    num2 = ["4"]
Expected: -6
```

**Case 3**

```
Input:    num1 = ["0"]
Input:    num2 = ["0"]
Expected: 0
```

**Case 4**

```
Input:    num1 = ["-", "2", "5"]
Input:    num2 = ["-", "3", "0"]
Expected: -55
```

**Case 5**

```
Input:    num1 = ["9", "9"]
Input:    num2 = ["-", "1", "0", "0"]
Expected: -1
```
