# Reverse Count and Say

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | MEDIUM |
| Topics | BACKTRACKING |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/6834c930071112104d71e173/practice?questionId=6834d05d071112104d71e177 |

## Problem

*(This question is a variation of the LeetCode question [38. Count and Say](https://leetcode.com/problems/count-and-say/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

The classic **count-and-say** sequence encode an input string of digits by reading consecutive identical digits and outputting the count (which may be one or two digits) followed by the digit itself. For example, the string "3322251" can be encoded to "23321511" by converting "33" to "23" (meaning two consecutive "3"), "222" to "32", "5" to "15", and "1" to "11".

Given a string `encoded` that was produced by exactly one count-and-say transformation, find all possible original digit strings that could result in such a given encoding. Note that each count in the given string is **at most** two digits long (i.e., between 1 and 99) and must **not** start with a zero. You may return the results in any order.

**Constraints:**

* 1 <= `encoded.length` <= 20
* `encoded` consists only of digits '0'-'9'.
* No count has a leading zero.
* Each count is between 1 and 99 (inclusive).

**Example 1:**

> **Input:** encoded = "12114"
> **Output:** ["244444444444", "1111111111114"]
> **Explanation:** Parsing "12" as one occurrence of "2", and "114" as eleven occurrences of "4" produces "244444444444". Alternatively, parsing "121" as twelve occurrences of "1", and "14" as one occurrence of "4" produces "1111111111114". However, interpretations like parsing "12114" as 1,211 occurrences of "4" are invalid.

**Example 2:**

> **Input:** encoded = "111213"
> **Output:** ["123", "11111111111333333333333333333333"]

**Example 3:**

> **Input:** encoded = "1213"
> **Output:** ["23"]

## 推荐算法

**回溯尝试一位或两位计数，拒绝把同一段拆成相邻两段**

每一组都由非零开头的计数和紧跟的一位数字组成。计数有两种长度，不能只选最短或最长。相邻两组若描述相同数字，重新编码时必定合成一组，因此这样的还原即使读完输入也无效。

设编码长 n，所有输出合计 S 个字符。每步至少消耗两位、最多追加 99 个字符，时间上界 O(2^(n/2)+S)，回溯栈和缓冲空间 O(n)，输出空间 O(S)。

## 伪代码

```text
若编码不足两位，返回空列表；否则从首位和空缓冲开始
若恰好用完编码，保存当前还原串并返回；若计数以 0 开头，放弃这条分支
依次试读一位和两位计数，必须还留有一位作被描述的数字
    若该数字与缓冲末位相同，跳过这个拆法
    记下缓冲原长，按计数追加该数字
    从这一组之后继续还原，返回时把缓冲截回原长
返回所有完整的还原结果
```

## Solution

```java
import java.util.*;

class Solution {
    public List<String> findOriginals(String encoded) {
        List<String> results = new ArrayList<>();
        if (encoded != null && encoded.length() >= 2) {
            decode(encoded, 0, new StringBuilder(), results);
        }
        return results;
    }

    private void decode(String s, int start, StringBuilder current, List<String> results) {
        if (start == s.length()) {
            results.add(current.toString());
            return;
        }
        if (s.charAt(start) == '0') return;
        int old = current.length();
        for (int length = 1; length <= 2 && start + length < s.length(); length++) {
            int count = Integer.parseInt(s.substring(start, start + length));
            char digit = s.charAt(start + length);
            if (old > 0 && current.charAt(old - 1) == digit) continue;
            current.append(String.valueOf(digit).repeat(count));
            decode(s, start + length + 1, current, results);
            current.setLength(old);
        }
    }
}
```

## Signature

```java
public List<String> findOriginals(String encoded)
```

## Test cases

**Case 1**

```
Input:    encoded = "12114"
Expected: ["244444444444", "1111111111114"]
```

**Case 2**

```
Input:    encoded = "111213"
Expected: ["123", "11111111111333333333333333333333"]
```

**Case 3**

```
Input:    encoded = "1213"
Expected: ["23"]
```

**Case 4**

```
Input:    encoded = "11"
Expected: ["1"]
```

**Case 5**

```
Input:    encoded = "3001"
Expected: []
```

**Case 6**

```
Input:    encoded = "2122"
Expected: ["1122"]
```

**Case 7**

```
Input:    encoded = "101234"
Expected: ["02444", "111111111144444444444444444444444"]
```
