# Next Greater Palindrome

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | STRING |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/67883de3e20f8f324213c2a1/practice?questionId=67883eb4e20f8f324213c2a2 |

## Problem

*(This question is a variation of the LeetCode question [564. Find the Closest Palindrome](https://leetcode.com/problems/find-the-closest-palindrome/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given a string `n` representing a positive integer, find the **smallest** palindrome that is greater than `n`. The result should also be returned as a string.

**Constraints:**
- 1 <= `n.length` <= 18
- `n` consists of only digits.
- `n` does not have leading zeros except for the number "0" itself.

**Example 1:**
> **Input:** n = "123"
**Output:** "131"
**Explanation:** The smallest palindrome greater than "123" is "131".

**Example 2:**
> **Input:** n = "999"
**Output:** "1001"

**Example 3:**
> **Input:** n = "4567"
**Output:** "4664"

## 推荐算法

**先镜像左半段，不够大时给左半段加一**

同位数的回文由前半段唯一决定，前半段增大时整串也增大。先保留原前半段，若镜像结果不严格大于原数，才选择下一个前半段。全是 9 时必须增加一位。

数字串长度 n，题设限制为至多 18 位。时间 O(n)，子串和结果空间 O(n)。

## 伪代码

```text
若每位都是 9，返回两个 1 中间夹 n − 1 个 0
取前 ⌈n/2⌉ 位作为左半段，奇数长度时包含中间位
构造镜像时，偶数长度反转整个左半段，奇数长度先略过中间位再反转
    将反转部分接在左半段后，得到第一个候选
若候选数值严格大于输入，直接返回候选串
否则将左半段当整数加一，按同样方式镜像并返回
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public String nextPalindrome(String n) {
        int len = n.length();

        // Corner case: For n is all 9's like "999"
        if (n.chars().allMatch(c -> c == '9')) {
            return "1" + "0".repeat(len - 1) + "1";
        }

        // Get the left half (including middle for odd length)
        String leftHalf = n.substring(0, (len + 1) / 2);

        // Generate palindrome from left half
        String palindrome = generatePalindrome(leftHalf, n);

        // If generated palindrome is greater than n, return it
        if (Long.parseLong(palindrome) > Long.parseLong(n)) {
            return palindrome;
        }

        // Otherwise, increment the left half and generate new palindrome
        leftHalf = String.valueOf(Long.parseLong(leftHalf) + 1);
        return generatePalindrome(leftHalf, n);
    }

    private String generatePalindrome(String half, String n) {
        if (n.length() % 2 == 0) {
            return half + new StringBuilder(half).reverse().toString();
        } else {
            return half + new StringBuilder(half.substring(0, half.length() - 1)).reverse().toString();
        }
    }
}
```

## Signature

```java
public String nextPalindrome(String n)
```

## Test cases

**Case 1**

```
Input:    n = "123"
Expected: "131"
```

**Case 2**

```
Input:    n = "999"
Expected: "1001"
```

**Case 3**

```
Input:    n = "4567"
Expected: "4664"
```

**Case 4**

```
Input:    n = "1221"
Expected: "1331"
```

**Case 5**

```
Input:    n = "987654321"
Expected: "987656789"
```

**Case 6**

```
Input:    n = "0"
Expected: "1"
```
