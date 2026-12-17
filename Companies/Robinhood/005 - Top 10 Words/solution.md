# Top 10 Words

| Field | Value |
| --- | --- |
| Company | Robinhood |
| Difficulty | MEDIUM |
| Topics | DESIGN, HEAP |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/robinhood/coding-questions/68ae903cc8631a6568126dd8/practice?questionId=68bad7afb5314dcd938cb9fe |

## Problem

Given a paragraph of text `s`, identify and extract all valid words, normalize them, and return the **10 most frequent words** (case-insensitive) along with their occurrence counts.

A *word* is defined as the longest possible sequence of consecutive English letters (`'A'` - `'Z'` or `'a'` - `'z'`). Treat all non-letter characters as delimiters and ignore them.

Return up to 10 word-frequency pairs, each as a string represented `[word, frequency]`.
Results should be ordered by **descending frequency**. For words with the same frequency, order them in **ascending lexicographical order**. If there are fewer than 10 unique words, return all available pairs.

**Constraints:**
- The input string `s` can contain any printable ASCII characters.
- Words are case-insensitive for counting purposes.
- Empty strings should return an empty result.
- 0 ≤ `s.length` ≤ `$$10^{\text{5}}$$`

**Example 1:**
> **Input:** s = "The quick brown fox jumps over the lazy dog. The dog was really lazy."
> **Output:** [["the", "3"], ["dog", "2"], ["lazy", "2"], ["brown", "1"], ["fox", "1"], ["jumps", "1"], ["over", "1"], ["quick", "1"], ["really", "1"], ["was", "1"]]
> **Explanation:** The word "the" appears 3 times (case-insensitive), making it the most frequent. Both "dog" and "lazy" appear 2 times each, but "dog" comes before "lazy" alphabetically, so it appears first in the output. All remaining words appear once and are ordered alphabetically among words with the same frequency.

**Example 2:**
> **Input:** s = "Hello, world! This is a test. Hello123 world456 test789."
> **Output:** [["hello", "2"], ["test", "2"], ["world", "2"], ["a", "1"], ["is", "1"], ["this", "1"]]

**Example 3:**
> **Input:** s = ""
> **Output:** []

## 推荐算法

**提取连续英文字母并计数，用优先队列选出前十**

单词是最长的连续英文字母段。数字或标点会断开单词，不能删掉它们后再拼接。先统一为小写，再让出现次数多、同次数时字典序小的词优先出队。队列装入全部不同词，但只取前十项。

设文本长 n、不同词数 k、最长词长 w。含字符串比较的平均时间上界 O(n + wk log(k+1))，单词列表、计数表和堆共占 O(n) 空间。

## 伪代码

```text
从左到右提取每一段连续的 A 到 Z 或 a 到 z，转成小写
按小写单词累加出现次数
把每个不同的词和次数放入优先队列
    次数多的优先，次数相同则字典序小的优先
取队首直到得到十项或队列为空，将取出的项按相同规则排好
把次数转成字符串，返回各项 [单词，次数]，没有单词则返回空列表
```

## Solution

```java
import java.util.*;
import java.math.*;
import java.util.regex.*;

class Solution {
    public List<List<String>> top10FrequentWords(String s) {
        // Extract words using regex - only English letters
        Matcher matcher = Pattern.compile("[a-zA-Z]+").matcher(s);
        List<String> words = new ArrayList<>();
        while (matcher.find()) {
            words.add(matcher.group().toLowerCase());
        }

        Map<String, Integer> wordCount = new HashMap<>();
        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        // Build a min heap for top 10
        PriorityQueue<Map.Entry<String, Integer>> topk = new PriorityQueue<>(
            10,
            (a, b) -> a.getValue().equals(b.getValue())
                ? a.getKey().compareTo(b.getKey())
                : Integer.compare(b.getValue(), a.getValue())
        );

        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            topk.offer(entry);
        }

        List<Map.Entry<String, Integer>> sorted = new ArrayList<>();
        int count = 0;
        while (!topk.isEmpty() && count < 10) {
            sorted.add(topk.poll());
            count++;
        }

        // Sort lexicographically if counts are equal
        sorted.sort((a, b) -> {
            int cmp = Integer.compare(b.getValue(), a.getValue());
            return cmp != 0 ? cmp : a.getKey().compareTo(b.getKey());
        });

        List<List<String>> result = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : sorted) {
            result.add(Arrays.asList(entry.getKey(), String.valueOf(entry.getValue())));
        }
        return result;
    }
}
```

## Signature

```java
public List<List<String>> top10FrequentWords(String s)
```

## Test cases

**Case 1**

```
Input:    s = "The quick brown fox jumps over the lazy dog. The dog was really lazy."
Expected: [["the", "3"], ["dog", "2"], ["lazy", "2"], ["brown", "1"], ["fox", "1"], ["jumps", "1"], ["over", "1"], ["quick", "1"], ["really", "1"], ["was", "1"]]
```

**Case 2**

```
Input:    s = "Hello, world! This is a test. Hello123 world456 test789."
Expected: [["hello", "2"], ["test", "2"], ["world", "2"], ["a", "1"], ["is", "1"], ["this", "1"]]
```

**Case 3**

```
Input:    s = ""
Expected: []
```

**Case 4**

```
Input:    s = "!@#$%^&*()123456"
Expected: []
```

**Case 5**

```
Input:    s = "a b c d e f g h i j k l m n o p q r s t u v w x y z"
Expected: [["a", "1"], ["b", "1"], ["c", "1"], ["d", "1"], ["e", "1"], ["f", "1"], ["g", "1"], ["h", "1"], ["i", "1"], ["j", "1"]]
```

**Case 6**

```
Input:    s = "zebra apple zebra apple banana cherry"
Expected: [["apple", "2"], ["zebra", "2"], ["banana", "1"], ["cherry", "1"]]
```

**Case 7**

```
Input:    s = "word word word word word"
Expected: [["word", "5"]]
```
