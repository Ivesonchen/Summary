# Phone Number Word Matching

| Field | Value |
| --- | --- |
| Company | Linkedin |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/linkedin/coding-questions/688bc39c3867670cfb89417b/practice?questionId=688bc3a43867670cfb89417c |

## Problem

*(This question is a variation of the LeetCode question [17. Letter Combinations of a Phone Number](https://leetcode.com/problems/letter-combinations-of-a-phone-number/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

On traditional mobile keypads, each digit maps to a small set of letters. For example, '2' → "abc", '3' → "def", …, '9' → "wxyz"; '0' → space; '1' → no letters. You are given:

* A list of lowercase English words, `knownWords`.
* A digit string, `phoneNumber`, containing characters '0' - '9'.

A word **matches** if you can translate **every digit** of `phoneNumber` into one of its letters in order, so that the mapped letters spell the word exactly, with no extra or missing digits. Return all matching words from `knownWords` in any order.

<img src="https://res.cloudinary.com/algro/image/upload/v1755022881/production/post/688bc39c3867670cfb89417b/sjxznrjjsc7vpsyzbzhx.png" alt="" height="200" width="200" />

**Constraints:**

* `$$1$$` ≤ `knownWords.length` ≤ `$$10^5$$`
* Each `knownWords[i]` consists of lowercase English letters and spaces.
* `phoneNumber` consists of digits '0' - '9'.

**Example 1:**

> **Input:** knownWords = \["aa", "ab", "ba", "qq", "hello", "b"], phoneNumber = "1221"
> **Output:** \["aa", "ab", "ba"]
> **Explanation:** The number 1221 becomes 22 after removing both '1's. Digit '2' maps to a, b, or c, so the only two-letter words composed of those letters are aa, ab, and ba.

**Example 2:**

> **Input:** knownWords = \["aa", "ab", "ba", "qq", "hello", "b"], phoneNumber = "22"
> **Output:** \["aa", "ab", "ba"]

**Example 3:**

> **Input:** knownWords = \["a b","abc","a c","ab "], phoneNumber = "202"
> **Output:** ["a b","a c"]

## 推荐算法

**把词典反向编码为按键数字串，查找完整号码**

一个数字可能对应多种字母，但每个字母只有一个按键。把词转为号码就不用枚举号码的所有拼法。题干说逐位匹配，示例一明确忽略数字 1，这里遵循示例，数字 0 则必须对应词中的一个空格。

词典有 n 项，共 L 个字符，号码长 m。建索引和查询的平均总时间 O(n + L + m)，包括编码和词引用的空间 O(n + L + m)。

## 伪代码

```text
建立字母到按键的映射，按传统键盘把 a 到 z 分到 2 到 9，空格对应 0
逐个读取词典中的词，保留词中空格及字符顺序
    每个字符换成相应数字，将原词放到完整数字串对应的列表
从待查号码中去掉所有 1，其余数字原样保留
按处理后的完整号码查表，返回这一组词，没有对应项就返回空列表
```

## Solution

```java
import java.util.*;
import java.math.*;

public class Solution {

        public List<String> t9WordMatching(String[] words, String phone) {
        // Create character to digit mapping (inverted from digit to letters)
        Map<Character, Character> charMap = new HashMap<>();
        charMap.put('a', '2');
        charMap.put('b', '2');
        charMap.put('c', '2');
        charMap.put('d', '3');
        charMap.put('e', '3');
        charMap.put('f', '3');
        charMap.put('g', '4');
        charMap.put('h', '4');
        charMap.put('i', '4');
        charMap.put('j', '5');
        charMap.put('k', '5');
        charMap.put('l', '5');
        charMap.put('m', '6');
        charMap.put('n', '6');
        charMap.put('o', '6');
        charMap.put('p', '7');
        charMap.put('q', '7');
        charMap.put('r', '7');
        charMap.put('s', '7');
        charMap.put('t', '8');
        charMap.put('u', '8');
        charMap.put('v', '8');
        charMap.put('w', '9');
        charMap.put('x', '9');
        charMap.put('y', '9');
        charMap.put('z', '9');
        charMap.put(' ', '0');

        // Create inverted index: digit sequence -> list of words
        Map<String, List<String>> idxMap = new HashMap<>();

        for (String word : words) {
            String digits = toDigits(word, charMap);
            if (!idxMap.containsKey(digits)) {
                idxMap.put(digits, new ArrayList<>());
            }
            idxMap.get(digits).add(word);
        }

        String phoneStr = skipOnes(phone);

        return idxMap.getOrDefault(phoneStr, new ArrayList<>());
    }

    // Convert a word to its T9 digit sequence
    private String toDigits(String word, Map<Character, Character> charMap) {
        StringBuilder result = new StringBuilder();
        for (char c : word.toCharArray()) {
            Character digitChar = charMap.get(c);
            if (digitChar != null) {
                result.append(digitChar);
            }
        }
        return result.toString();
    }

    // Remove all '1' digits from phone number since they don't map to any letters
    private String skipOnes(String phone) {
        StringBuilder result = new StringBuilder();
        for (char c : phone.toCharArray()) {
            if (c != '1') {
                result.append(c);
            }
        }
        return result.toString();
    }
}
```

## Signature

```java
public List<String> t9WordMatching(String[] knownWords, String phoneNumber)
```

## Test cases

**Case 1**

```
Input:    knownWords = ["aa", "ab", "ba", "qq", "hello", "b"]
Input:    phoneNumber = "1221"
Expected: ["aa", "ab", "ba"]
```

**Case 2**

```
Input:    knownWords = ["aa", "ab", "ba", "qq", "hello", "b"]
Input:    phoneNumber = "22"
Expected: ["aa", "ab", "ba"]
```

**Case 3**

```
Input:    knownWords = ["a b", "abc", "a c", "ab "]
Input:    phoneNumber = "202"
Expected: ["a b", "a c"]
```

**Case 4**

```
Input:    knownWords = ["a", "b", "c", "d", "e", "f"]
Input:    phoneNumber = "2"
Expected: ["a", "b", "c"]
```

**Case 5**

```
Input:    knownWords = ["hello", "world", "help", "hell", "jello"]
Input:    phoneNumber = "143556"
Expected: ["hello"]
```

**Case 6**

```
Input:    knownWords = ["xyz", "tuv", "def"]
Input:    phoneNumber = "222"
Expected: []
```

**Case 7**

```
Input:    knownWords = []
Input:    phoneNumber = "23"
Expected: []
```

**Case 8**

```
Input:    knownWords = ["hello", "jello", "mello", "bello"]
Input:    phoneNumber = "153556"
Expected: ["jello"]
```
