# Next Consonant Transformation

| Field | Value |
| --- | --- |
| Company | Capital_one |
| Difficulty | EASY |
| Topics | ARRAY, STRING |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/capital_one/coding-questions/69a367836e73e4abccc9bfe0/practice?questionId=69a367fe6e73e4abccc9bfe1 |

## Problem

You are given a string `s` consisting of lowercase English letters. Transform each character according to the following rules:

- If the character is a **vowel** (`'a'`, `'e'`, `'i'`, `'o'`, `'u'`), it remains **unchanged**.
- If the character is a **consonant**, replace it with the **next consonant** in alphabetical order. The consonants wrap around cyclically, so after `'z'` the next consonant is `'b'`.

The consonants in order are: `['b', 'c', 'd', 'f', 'g', 'h', 'j', 'k', 'l', 'm', 'n', 'p', 'q', 'r', 's', 't', 'v', 'w', 'x', 'y', 'z']`. Return the transformed string.

**Constraints:**
- 1 ≤ `s.length` ≤ `$$10^5$$`
- `s` consists of only lowercase English letters (`'a'`–`'z'`)

**Example 1:**
> **Input:** s = "abcz"
> **Output:** "acdb"
> **Explanation:** 'a' is a vowel and stays unchanged. 'b' is a consonant whose next consonant is 'c'. 'c' is a consonant whose next consonant is 'd'. 'z' is a consonant that wraps around to 'b'. The result is "acdb".

**Example 2:**
> **Input:** s = "aeiou"
> **Output:** "aeiou"

**Example 3:**
> **Input:** s = "bcdfg"
> **Output:** "cdfgh"

## 推荐算法

**预先把辅音排成环，逐字符查后继**

下一项指的是下一个辅音，不一定是字母表里的下一个字母。比如 d 要跳过 e 变成 f。先从有序辅音表建立后继关系，并把最后的 z 接回 b，扫描时就不需要逐个跳过元音。

字符串长 n。时间 O(n + 26)，映射和元音集合占 O(26)，构造结果占空间 O(n)。

## 伪代码

```text
准备五个元音的集合，以及按字母顺序排列的 21 个辅音
给每个辅音登记下一项，最后的 z 登记为 b
从左到右读入字符串
    元音原样追加到结果
    辅音查后继表，把查到的字母追加到结果
返回拼好的字符串
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public String transformString(String s) {
        String consonants = "bcdfghjklmnpqrstvwxyz";
        Set<Character> vowels = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u'));

        // Build consonant -> next consonant map
        Map<Character, Character> nextCon = new HashMap<>();
        for (int i = 0; i < consonants.length(); i++) {
            char cur = consonants.charAt(i);
            char next = consonants.charAt((i + 1) % consonants.length());
            nextCon.put(cur, next);
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (vowels.contains(ch)) {
                sb.append(ch);
            } else {
                sb.append(nextCon.get(ch));
            }
        }

        return sb.toString();
    }
}
```

## Signature

```java
public String transformString(String s)
```

## Test cases

**Case 1**

```
Input:    s = "abcz"
Expected: "acdb"
```

**Case 2**

```
Input:    s = "aeiou"
Expected: "aeiou"
```

**Case 3**

```
Input:    s = "bcdfg"
Expected: "cdfgh"
```

**Case 4**

```
Input:    s = "helloworld"
Expected: "jemmoxosmf"
```

**Case 5**

```
Input:    s = "programming"
Expected: "qsohsanniph"
```

**Case 6**

```
Input:    s = "a"
Expected: "a"
```

**Case 7**

```
Input:    s = "z"
Expected: "b"
```
