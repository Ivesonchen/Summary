# Implement itoa()

| Field | Value |
| --- | --- |
| Company | Hrt |
| Difficulty | EASY |
| Topics | STRING |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/hrt/coding-questions/69c87a3021f6ab4226966de0/practice?questionId=69c87bbe21f6ab4226966de6 |

## Problem

*(This question is a variation of the LeetCode question [8. String to Integer (atoi)K](https://leetcode.com/problems/string-to-integer-atoi/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are implementing a utility function `itoa()` that converts an integer into its decimal string form with the requirements below:

- The input `value` is a 32-bit signed integer.
- Return the exact decimal representation of `value`.
- If `value` is negative, the returned string should start with `-`.
- If `value` is `0`, return `"0"`.
- You must do the conversion **manually** and **must not** use any built-in number-to-string helpers.

Implement `itoa()` function to return the decimal string representation of `value`.

**Constraints:**
- `$$-2^{31}$$` ≤ `value` ≤ `$$2^{31} - 1$$`

**Example 1:**
> **Input:** value = 12345
> **Output:** "12345"
> **Explanation:** The number 12345 already has decimal digits 1, 2, 3, 4, and 5 in order, so its string form is "12345".

**Example 2:**
> **Input:** value = -908
> **Output:** "-908"

**Example 3:**
> **Input:** value = 0
> **Output:** "0"

## 推荐算法

**先扩为长整数，再用除十取余拆出十进制位**

最低位能直接从除以十的余数得到，所以取出的数字与书写顺序相反。负号不参与反转。最小的 32 位整数取相反数会超出 int，先转成 long 再取正值就能保留全部数字。

十进制位数为 d。取位、反转和拼接共需 O(d) 时间，辅助空间 O(d)。对 32 位输入，d 至多为 10。

## 伪代码

```text
若输入为 0，直接返回字符串「0」
将数值放进长整数，若为负就先记下负号，再取相反数
只要剩下的数大于 0
    将除以 10 的余数加到字符 0 的编码上，记下这一位
    用整除 10 后的商继续取位
只反转数字部分，接到之前的符号后，拼成字符串返回
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public String itoa(int value) {
        if (value == 0) {
            return "0";
        }

        List<Character> chars = new ArrayList<>();
        long number = value;

        if (number < 0) {
            chars.add('-');
            number = -number;
        }

        List<Character> digits = new ArrayList<>();
        while (number > 0) {
            digits.add((char)('0' + (number % 10)));
            number /= 10;
        }

        int left = 0;
        int right = digits.size() - 1;
        while (left < right) {
            char temp = digits.get(left);
            digits.set(left, digits.get(right));
            digits.set(right, temp);
            left++;
            right--;
        }

        chars.addAll(digits);

        StringBuilder result = new StringBuilder();
        for (char c : chars) {
            result.append(c);
        }
        return result.toString();
    }
}
```

## Signature

```java
public String itoa(int value)
```

## Test cases

**Case 1**

```
Input:    value = 12345
Expected: "12345"
```

**Case 2**

```
Input:    value = -908
Expected: "-908"
```

**Case 3**

```
Input:    value = 0
Expected: "0"
```

**Case 4**

```
Input:    value = 7
Expected: "7"
```

**Case 5**

```
Input:    value = 1000
Expected: "1000"
```

**Case 6**

```
Input:    value = 2147483647
Expected: "2147483647"
```

**Case 7**

```
Input:    value = -2147483647
Expected: "-2147483647"
```
