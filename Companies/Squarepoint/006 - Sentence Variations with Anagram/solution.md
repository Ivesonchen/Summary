# Sentence Variations with Anagram

| Field | Value |
| --- | --- |
| Company | Squarepoint |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/squarepoint/coding-questions/699b517e6e73e4abccc9a847/practice?questionId=699bb05f6e73e4abccc9a9e4 |

## Problem

*(This question is a variation of the LeetCode question [49. Group Anagrams
](https://leetcode.com/problems/group-anagrams/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given:

- A list of words `wordSet` of size `n`, where each element in `wordSet` is unique.
- A list of sentences `sentences` of size `m`, where each sentence is a string of space-separated words, and every word consists of only lowercase English letters.

Two words are considered **anagrams** if they contain exactly the same characters with the same frequencies, possibly in a different order.  For every sentence, you are allowed to substitute any word with any of its anagrams that are present in `wordSet`.

If a word in the sentence has no anagrams in `wordSet` (including itself), then no valid sentence can be formed, and the count for that sentence is `0`.

Your task is to return an array `result` of size `m`, where `result[i]` equals the number of distinct sentences that can be formed from `sentences[i]`.

**Constraints:**
- 0 ≤ `wordSet.length` ≤ `$$10^4$$`
- 1 ≤ `sentences.length` ≤ `$$10^3$$`
- 1 ≤ `wordSet[i].length` ≤ 20
- All words in this question are lowercase letters only

**Example 1:**
> **Input:** wordSet = ["listen", "silent", "it", "is"], sentences = ["listen it is silent"]
> **Output:** [4]
> **Explanation:** The 4 possible sentences are:
> - "listen it is listen"
> - "listen it is silent"
> - "silent it is listen"
> - "silent it is silent"

**Example 2:**
> **Input:** wordSet = ["ab", "ba", "cd"], sentences = ["ab ef"]
> **Output:** [0]

**Example 3:**
> **Input:** wordSet = ["ab", "ba", "abc", "bca", "cab", "de", "ed"], sentences = ["ab abc de abc", "ba cab ed ab", "cab ed ab ba", "abc abc abc", "ab de", "abc ba de", "xy ab"]
> **Output:** [36, 24, 24, 27, 4, 12, 0]

## 推荐算法

**用字母频次分组，逐词相乘**

两个词能互换，当且仅当它们的 26 个字母计数逐项相等。词典中的词互不重复，同一个词也能在多个位置使用，所以每个位置独立贡献一组选项。按返回类型假设每句的答案能用 int 表示。

词典和句子共 L 个字符，词典有 g 种频次，最长句长 s，共 m 句。固定字母表下平均时间 O(L + m)，含结果的空间 O(g + s + m)。

## 伪代码

```text
为词典中每个词统计从 a 到 z 的出现次数
    用完整的计数序列作键，把这一组的词数加一
对每个句子，去掉首尾空白，按连续空白分词，令方案数为 1
    依次用每个词的计数序列查词典，找不到就记为 0 种
    将方案数乘以查到的词数，积为 0 时停止处理本句
    把本句的方案数加入结果
按句子的输入顺序返回所有计数
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> countSentences(List<String> wordSet, List<String> sentences) {
        // create a hashmap
        Map<String, Integer> wordhash = new HashMap<>();

        for (String word : wordSet) {
            int[] count = new int[26];
            for (char s : word.toCharArray()) {
                count[s - 'a']++;
            }
            String key = Arrays.toString(count);
            wordhash.put(key, wordhash.getOrDefault(key, 0) + 1);
        }

        // calculate rslt
        List<Integer> rslt = new ArrayList<>();
        for (String sentence : sentences) {
            String[] wordlist = sentence.trim().split("\\s+");
            int count = 1;
            for (String word : wordlist) {
                int[] key = new int[26];
                for (char s : word.toCharArray()) {
                    key[s - 'a']++;
                }
                count *= wordhash.getOrDefault(Arrays.toString(key), 0);
                if (count == 0) {
                    break;
                }
            }
            rslt.add(count);
        }
        return rslt;
    }
}
```

## Signature

```java
public List<Integer> countSentences(List<String> wordSet, List<String> sentences)
```

## Test cases

**Case 1**

```
Input:    wordSet = ["listen", "silent", "it", "is"]
Input:    sentences = ["listen it is silent"]
Expected: [4]
```

**Case 2**

```
Input:    wordSet = ["ab", "ba", "cd"]
Input:    sentences = ["ab ef"]
Expected: [0]
```

**Case 3**

```
Input:    wordSet = ["ab", "ba", "abc", "bca", "cab", "de", "ed"]
Input:    sentences = ["ab abc de abc", "ba cab ed ab", "cab ed ab ba", "abc abc abc", "ab de", "abc ba de", "xy ab"]
Expected: [36, 24, 24, 27, 4, 12, 0]
```

**Case 4**

```
Input:    wordSet = ["ab", "ba"]
Input:    sentences = ["ab ab"]
Expected: [4]
```

**Case 5**

```
Input:    wordSet = ["a", "b"]
Input:    sentences = ["a   b", "   a", "b   "]
Expected: [1, 1, 1]
```

**Case 6**

```
Input:    wordSet = []
Input:    sentences = ["a b c"]
Expected: [0]
```
