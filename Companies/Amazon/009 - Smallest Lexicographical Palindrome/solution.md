# Smallest Lexicographical Palindrome

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | GREEDY |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/6760edb72f1ff3d3c88bf914/practice?questionId=6760ef452f1ff3d3c88bf915 |

## Problem

Given a symmetric string `s`, rearrange the characters and find the smallest lexicographical palindrome possible.

A palindrome is a string that reads the same backward as forward. The smallest lexicographical palindrome is the one that appears first in dictionary order among all possible palindromic arrangements of the characters in the string.

**Constraints:**
- 1 <= s.length <= `$$10^5$$`
- `s` consists of lowercase English letters.

**Example 1:**

> **Input:** s = "cbcacbc"
> **Output:** "bccaccb"
> **Explanation:** The input string has the characters 'c', 'b', and 'a' with counts 4, 2, and 1 respectively. To form the smallest lexicographical palindrome:
> - Arrange 'a' in the middle since it has an odd count.
> - Place 'b's and 'c's symmetrically around 'a'.
> - The resulting palindrome is "bccaccb".

**Example 2:**
> **Input:** s = "babab"
> **Output:** "abbba"

**Example 3:**
> **Input:** s = "yxxy"
> **Output:** "xyyx"

## 推荐算法

**按字母计数，构造最小的左半边再镜像**

回文的左右两侧必须成对出现，每个字母能给左侧贡献的份数已经确定。只要让较小的字母尽量靠左，就得到了字典序最小的回文。奇数次字母多出的一份只能占据正中间。

设串长为 n。时间 O(n)，频次数组空间 O(26)，构造结果需要 O(n) 空间。

## 伪代码

```text
统计每种小写字母的出现次数
从 a 到 z 依次处理每个字母：
    在左半串末尾追加「次数整除 2」份该字母
    若次数为奇数，记下这一个中心字符
右半串取左半串的逆序
按左半串、可选的中心字符、右半串拼成答案
```

## Solution

```java
class Solution {
    public String findEncryptedPassword(String s) {
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) count[s.charAt(i) - 'a']++;
        StringBuilder left = new StringBuilder();
        String middle = "";
        for (int i = 0; i < count.length; i++) {
            char c = (char) ('a' + i);
            for (int pairs = count[i] / 2; pairs > 0; pairs--) left.append(c);
            if (count[i] % 2 == 1) middle = String.valueOf(c);
        }
        String right = new StringBuilder(left).reverse().toString();
        return left.toString() + middle + right;
    }
}
```

## Signature

```java
public String findEncryptedPassword(String s)
```

## Test cases

**Case 1**

```
Input:    s = "cbcacbc"
Expected: "bccaccb"
```

**Case 2**

```
Input:    s = "babab"
Expected: "abbba"
```

**Case 3**

```
Input:    s = "yxxy"
Expected: "xyyx"
```

**Case 4**

```
Input:    s = "ded"
Expected: "ded"
```
