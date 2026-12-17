# Integer to English Converter

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/678882de402dc47b67a14949/practice?questionId=6788830e402dc47b67a1494a |

## Problem

*(This question is a variation of the LeetCode question [273. Integer to English Words](https://leetcode.com/problems/integer-to-english-words/description/). If you haven't completed that question yet, it is recommended that you solve it first.)*

Implement a function that converts integers into their corresponding English word representations. The function should handle various ranges with increasing complexity:

Convert a number from 0 to 9 into its English words. Ensure that your design is scalable and can be easily maintained or extended for larger ranges if needed.

**Constraints:**
- The function should handle both positive and negative numbers where applicable.

**Example 1:**
> **Input:** num = 5
**Output:** "Five"

**Example 2:**
> **Input:** num = 3
**Output:** "Three"

**Example 3:**
> **Input:** num = 9
**Output:** "Nine"

## 推荐算法

**为十个十进制数字预建英文名称表**

本题的 convertSingleDigit 只处理 0 到 9，十个拼写可以直接枚举。把合法范围和名称表分开，就能明确拒绝负数和多位数，避免把越界输入当成不存在的词。

名称表固定为 10 项，建表和单次查询时间均为 O(1)，表和查询的空间均为 O(1)。

## 伪代码

```text
初始化一张以数字为键的名称表
    0 到 4 依次对应 Zero、One、Two、Three、Four
    5 到 9 依次对应 Five、Six、Seven、Eight、Nine
收到待转换的整数时检查范围
    若小于 0 或大于 9，抛出 IllegalArgumentException
    否则以该整数为键取出并返回英文名称
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
  private static final Map<Integer, String> digitToWord = new HashMap<>();
  static {
    digitToWord.put(0, "Zero");
    digitToWord.put(1, "One");
    digitToWord.put(2, "Two");
    digitToWord.put(3, "Three");
    digitToWord.put(4, "Four");
    digitToWord.put(5, "Five");
    digitToWord.put(6, "Six");
    digitToWord.put(7, "Seven");
    digitToWord.put(8, "Eight");
    digitToWord.put(9, "Nine");
  }

  public String convertSingleDigit(int num) {
    if (num < 0 || num > 9) {
      throw new IllegalArgumentException("Number must be between 0 and 9.");
    }
    return digitToWord.get(num);
  }
}
```

## Signature

```java
public String convertSingleDigit(int num)
```

## Test cases

**Case 1**

```
Input:    num = 5
Expected: "Five"
```

**Case 2**

```
Input:    num = 3
Expected: "Three"
```

**Case 3**

```
Input:    num = 9
Expected: "Nine"
```
