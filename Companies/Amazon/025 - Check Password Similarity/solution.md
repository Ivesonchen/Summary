# Check Password Similarity

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | TWO_POINTER |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67ccfab13363b83a81fc999e/practice?questionId=67cd24763363b83a81fc99af |

## Problem

A company wants to ensure that a user's new password is not too similar to their old password. Two passwords are considered **similar** if the old password is a **subsequence** of the new password after applying certain transformations: Change any number of characters in the new password to its **next cyclic character** (e.g., 'a' → 'b', 'b' → 'c' and 'z' → 'a').

Given two lists of password pairs, determine for each pair whether the new password can be transformed so that the old password becomes its subsequence. Return `"YES"` if it is possible or `"NO"` if it is not.

> A **subsequence** is a sequence that can be derived by deleting zero or more elements from the original string without changing the order of the remaining elements.

**Constraints:**
- Each password consists of lowercase English letters only.
- The length of the new password and the old password can vary.

**Example 1:**
> **Input:** newPasswords = ["baacbab", "accdb", "baacba"], oldPasswords = ["abdbc", "ach", "abb"]
> **Output:** ["YES", "NO", "YES"]
> **Explanation:**
> - To transform "baacbab" so that "abbdc" becomes a subsequence, the following operations can be applied:
>   - Change "ac" to "bd" at index 2 and index 3 ⇒ "ba**bd**bab"
>   - Change "b" to "c" at the last index ⇒ "babdba**c**"
>   - Since "abdbc" is now a subsequence of "b**abdb**a**c**", the result is "YES" for the first pair.
>
> - For the second pair, there is no valid transformation that makes the old password a subsequence of the new password.
>
> - For the last pair, starting from the new password "baacba", change the "a" at index 2 to "b" ⇒ "ba**b**cba". Then the old password "abb" is a subsequence of "b**ab**c**b**a".

**Example 2:**
> **Input:** newPasswords = ["aaccbbe", "aab"], oldPasswords = ["bdbf", "aee"]
> **Output:** ["YES", "NO"]

**Example 3:**
> **Input:** newPasswords = ["abcd", "bcd"], oldPasswords = ["bcde", "abc"]
> **Output:** ["YES", "NO"]

## 推荐算法

**用两个游标判断可变换的子序列**

只需按顺序找到旧串的每个字符，不要求它们在新串中相邻。新串的一个字符可以原样使用，也可以沿字母表前进一步。能匹配时选最早的位置，就能给后面的字符留下尽可能长的后缀。

所有字符串总长为 L、共有 m 对。时间 O(L + m)，除返回的 m 个判断结果外，额外空间 O(1)。

## 伪代码

```text
对每一对字符串，令目标游标指向旧串的开头
从左向右取新串的字符，直到新串耗尽或旧串已匹配完
    比较当前字符和它的循环后继，z 的后继为 a
    若任一等于正在等待的字符，就把目标游标推进一位
    无论匹配与否，新串都只向前走
旧串全部匹配则记 YES，否则记 NO，按原顺序返回结果
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<String> checkSimilarity(List<String> newPasswords, List<String> oldPasswords) {
        List<String> res = new ArrayList<>();

        for (int i = 0; i < newPasswords.size(); i++) {
            String newPwd = newPasswords.get(i);
            String oldPwd = oldPasswords.get(i);

            if (isTransformable(newPwd, oldPwd)) {
                res.add("YES");
            } else {
                res.add("NO");
            }
        }

        return res;
    }

    private boolean isTransformable(String newPwd, String oldPwd) {
        int idxNew = 0, idxOld = 0;

        while (idxNew < newPwd.length() && idxOld < oldPwd.length()) {
            if (newPwd.charAt(idxNew) == oldPwd.charAt(idxOld) || cyclicNext(newPwd.charAt(idxNew)) == oldPwd.charAt(idxOld)) {
                idxOld++;
            }
            idxNew++;
        }

        return idxOld == oldPwd.length();
    }


    // Get the next character in a cyclic manner
    private char cyclicNext(char ch) {
        return (char) (((ch - 'a' + 1) % 26) + 'a');
    }
}
```

## Signature

```java
public List<String> checkSimilarity(List<String> newPasswords, List<String> oldPasswords)
```

## Test cases

**Case 1**

```
Input:    newPasswords = ["baacbab", "accdb", "baacba"]
Input:    oldPasswords = ["abdbc", "ach", "abb"]
Expected: ["YES", "NO", "YES"]
```

**Case 2**

```
Input:    newPasswords = ["aaccbbe", "aab"]
Input:    oldPasswords = ["bdbf", "aee"]
Expected: ["YES", "NO"]
```

**Case 3**

```
Input:    newPasswords = ["abcd", "bcd"]
Input:    oldPasswords = ["bcde", "abc"]
Expected: ["YES", "NO"]
```
