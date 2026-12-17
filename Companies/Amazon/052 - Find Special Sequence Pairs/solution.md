# Find Special Sequence Pairs

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67707582366afdc1233e4ff6/practice?questionId=67707837366afdc1233e4ff7 |

## Problem

Deep beneath the Antarctic ice, a secret research expedition has uncovered mysterious strands of ancient DNA. Unlike anything seen on Earth. To decipher their secrets, the team's top bioinformatics engineers are designing a high-stakes genome-matching tool.

The team is developing a utility for genome sequencing algorithms. The utility identifies anagram patterns in pairs of DNA sequences. A pair of DNA sequences is considered **special** if they become anagrams after removing any number of occurrences of at most one character from each sequence.

Given `n` pairs of DNA sequences, determine for each pair whether it is special. Return a list of boolean values, where `true` indicates that the pair is special, and `false` otherwise.

> An **anagram** is a word or phrase formed by rearranging the letters of a different word or phrase, using all the original letters exactly once. For example, "cba" is an anagram of "abc", but "aabc" and "abd" are not anagrams.

**Constraints:**
- 1 <= *n* <= 10
- 1 `$$\leq$$`  length of strings in `dna` `$$\leq10^4$$`
- The strings in `dna` consist of lowercase English letters only.

**Example 1:**
> **Input:** dna = [["abcd", "abce"], ["xyz", "xxyyzz"], ["abc", "def"]]
> **Output:** [true, false, false]
> **Explanation:**
> - **Pair 1:** ["abcd", "abce"]: Remove 'd' from the first string or 'e' from the second string. Resulting strings: "abc" & "abc".
>
> | Substring Pair  | Removed Characters                | Resulting Strings | Are Anagrams? |
> | --------------- | --------------------------------- | ----------------- | ------------- |
> | "abcd" & "abce" | 'd' from first OR 'e' from second | "abc" & "abc"     | Yes           |
> - **Pair 2:** \["xyz", "xxyyzz"]: No matter which character you remove from either string, you cannot make the counts match to form anagrams (since "xxyyzz" has at least two of each character, while "xyz" has only one each).
> - **Pair 3:** \["abc", "def"]: There is no overlap in characters between the two strings. No single-character removal from either side will create matching sets.

**Example 2:**
> **Input:** dna = [["abc", "cba"], ["abcd", "abdcccc"], ["aabbcc", "baccab"]]
**Output:** [true, true, true]

**Example 3:**
> **Input:** dna = [["safddadfs", "famafmss"], ["safddadfs", "sljsje"]]
> **Output:** [true, false]

## 推荐算法

**按字母比较频次差的种数和符号**

两串成为字母异位词时，每种字母的数量都必须相等。正差只能从第一串删掉，负差只能从第二串删掉。每串最多删一种字母，因而正差、负差各自至多出现一种，差的绝对值不限。

共有 q 对字符串，总长度为 N，最长单串长 L。时间 O(N + 26q)，频次数组占 O(26)，计入字符数组副本和输出的空间为 O(L + q + 26)。

## 伪代码

```text
对每一对字符串，分别统计 26 个小写字母的出现次数
    逐个计算第一串次数减第二串次数，统计非零项
    若非零项不超过 1 个，该对记为真
    若恰有 2 个，只有一正一负时才记为真
    若超过 2 个，该对记为假
按输入顺序返回布尔数组
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
public boolean[] getSequence(String[][] dnaPairs) {
        boolean[] results = new boolean[dnaPairs.length];

        for (int index = 0; index < dnaPairs.length; index++) {
            String s = dnaPairs[index][0];
            String t = dnaPairs[index][1];

            // Frequency arrays for 'a' to 'z'
            int[] freqS = new int[26];
            int[] freqT = new int[26];

            for (char c : s.toCharArray()) {
                freqS[c - 'a']++;
            }
            for (char c : t.toCharArray()) {
                freqT[c - 'a']++;
            }

            // Compute differences
            int[] diff = new int[26];
            int mismatchCount = 0;
            for (int i = 0; i < 26; i++) {
                diff[i] = freqS[i] - freqT[i];
                if (diff[i] != 0) mismatchCount++;
            }

            // Decide based on number of mismatched characters
            if (mismatchCount == 0) {
                // Already anagrams
                results[index] = true;
            } else if (mismatchCount == 1) {
                // One mismatch character - always fixable
                results[index] = true;
            } else if (mismatchCount == 2) {
                // Identify the two mismatched chars
                int[] mismatches = new int[2];
                int k = 0;
                for (int i = 0; i < 26; i++) {
                    if (diff[i] != 0) {
                        mismatches[k++] = diff[i];
                        if (k == 2) break;
                    }
                }
                // They must have opposite signs to be fixable
                results[index] = (mismatches[0] > 0 && mismatches[1] < 0)
                        || (mismatches[0] < 0 && mismatches[1] > 0);
            } else {
                // More than 2 mismatches => not fixable
                results[index] = false;
            }
        }

        return results;
    }
}
```

## Signature

```java
public boolean[] getSequence(String[][] dna)
```

## Test cases

**Case 1**

```
Input:    dna = [["abcd", "abce"], ["xyz", "xxyyzz"], ["abc", "def"]]
Expected: [true, false, false]
```

**Case 2**

```
Input:    dna = [["abc", "cba"], ["abcd", "abdcccc"], ["aabbcc", "baccab"]]
Expected: [true, true, true]
```

**Case 3**

```
Input:    dna = [["safddadfs", "famafmss"], ["sljffsajej", "sljsje"]]
Expected: [true, false]
```

**Case 4**

```
Input:    dna = [["ab", "aabb"], ["aab", "ba"]]
Expected: [false, true]
```
