# Highlight Phrases in Review

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | HARD |
| Topics | STRING, TRIE |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68bacaaeb5314dcd938cb9fa/practice?questionId=68bacaefb5314dcd938cb9fb |

## Problem

As a developer for a leading travel review platform, you're building a feature to highlight key phrases within user reviews.

You are given a string (`review`) and a list of mappings (`mapping`) that associate specific phrases with their corresponding categories. Your task is to replace each occurrence of a mapped phrase in the `review` with the format `"[category]{matched_text}"`.

The replacements must adhere to the following rules:

* **Whole Words Only**:
  Matches must correspond to complete words or phrases, separated by non-alphanumeric characters or the boundaries of the string. For example, `"san"` matches the start of `"san?"` but not `"sandbox"` (partial word matches are not allowed).

* **Case-Insensitive Matching**:
   Phrase matching should be performed case-insensitively. However, in the output, the `matched_text` should preserve its original casing as it appeared in the `review`.

* **Longest Match Priority**:
  If multiple phrases could match at the same starting position, always choose the longest phrase. For example, both `"san"` and `"san francisco"` can match the start of `"san francisco city"`, but `"san francisco"` takes priority.

* **No Overlaps**:
  Once a phrase is replaced, continue searching for the next match immediately after the replaced segment. Overlapping matches are not allowed.

**Constraints:**
-   1 ≤ `review.length` ≤ `$$10^4$$`
-   1 ≤ `mapping.length` ≤ `$$10^3$$`
-   Each key in `mapping` is a non-empty string of alphanumeric characters and spaces.
-   Each value in `mapping` is a non-empty string of alphanumeric characters.

**Example 1:**
> **Input:** review = "I booked a house on Airbnb for my trip to San Francisco. It was a lovely experience.", mapping = [["Airbnb", "business"], ["san francisco", "city"]]
> **Output:** "I booked a house on [business]{Airbnb} for my trip to [city]{San Francisco}. It was a lovely experience."
> **Explanation:** The word "Airbnb" is found and replaced. Later, "San Francisco" is matched case-insensitively with the key "san francisco" and replaced, preserving its original case in the output.

**Example 2:**
> **Input:** review = "I stayed in san francisco.", mapping = [["san", "name"], ["francisco", "name"], ["san francisco", "city"]]
> **Output:** "I stayed in [city]{san francisco}."

**Example 3:**
> **Input:** review = "My business trip with Airbnb was great.", mapping = [["Airbnb", "business"], ["business", "industry"]]
> **Output:** "My [industry]{business} trip with [business]{Airbnb} was great."

## 推荐算法

**用前缀树找当前位置能匹配的最长完整短语**

多个短语可能共享开头，所以遇到一个词尾不能立即停止。沿树继续走，记下最后一个满足单词边界的终点。匹配时忽略大小写，展示时保留原评论中的拼写。

设词典字符总数为 S、评论长 n、最长短语长 L、输出长 R。每步最多探查 L 个字符，原实现反复复制候选子串，最坏时间 O(S + nL² + R)，空间 O(S + L + R)。

## 伪代码

```text
把所有短语转为小写后插入前缀树，在词尾保存分类
从左到右扫描评论，仅当当前位置是单词边界时才尝试匹配
    沿小写字符对应的分支前进，遇到右边界合法的词尾就记为最新候选
    找到候选时，取最长匹配的原始文本及分类，按 [分类]{原文} 写入
    从匹配结束处继续，不允许两段高亮重叠
    没有匹配时照抄当前字符，前进一步
返回拼接后的评论
```

## Solution

```java
import java.util.*;
import java.math.*;

class TrieNode {
    Map<Character, TrieNode> children;
    String category; // null if not end of word, category if end of word

    public TrieNode() {
        children = new HashMap<>();
        category = null;
    }
}

class Solution {
    private TrieNode root;

    public String highlightPhrases(String review, String[][] mapping) {
        buildTrie(mapping);

        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < review.length()) {
            String match = findLongestMatch(review, i);
            if (match != null) {
                // Found a valid match, perform replacement
                TrieNode current = root;
                for (char c : match.toLowerCase().toCharArray()) {
                    current = current.children.get(c);
                }

                String category = current.category;
                result.append("[").append(category).append("]{").append(match).append("}");
                i += match.length();
            } else {
                // No match found, add current character
                result.append(review.charAt(i));
                i++;
            }
        }

        return result.toString();
    }

    private void buildTrie(String[][] mapping) {
        root = new TrieNode();

        for (String[] entry : mapping) {
            String key = entry[0];
            String category = entry[1];

            TrieNode current = root;
            for (char c : key.toLowerCase().toCharArray()) {
                if (!current.children.containsKey(c)) {
                    current.children.put(c, new TrieNode());
                }
                current = current.children.get(c);
            }
            current.category = category;
        }
    }

    private String findLongestMatch(String review, int start) {
        TrieNode current = root;
        String longestMatch = null;

        // Check if start position is at word boundary
        if (!(start == 0 || !Character.isLetterOrDigit(review.charAt(start - 1)))) {
            return null;
        }

        for (int i = start; i < review.length(); i++) {
            char c = Character.toLowerCase(review.charAt(i));

            if (!current.children.containsKey(c)) {
                break;
            }
            current = current.children.get(c);

            // Check if this is end of a word in trie and at word boundary
            if (current.category != null
                    && ((i + 1) == review.length() || !Character.isLetterOrDigit(review.charAt(i + 1)))) {
                longestMatch = review.substring(start, i + 1);
            }
        }

        return longestMatch;
    }
}
```

## Signature

```java
public String highlightPhrases(String review, String[][] mapping)
```

## Test cases

**Case 1**

```
Input:    review = "I booked a house on Airbnb for my trip to San Francisco. It was a lovely experience."
Input:    mapping = [["Airbnb", "business"], ["san francisco", "city"]]
Expected: "I booked a house on [business]{Airbnb} for my trip to [city]{San Francisco}. It was a lovely experience."
```

**Case 2**

```
Input:    review = "I stayed in san francisco."
Input:    mapping = [["san", "name"], ["francisco", "name"], ["san francisco", "city"]]
Expected: "I stayed in [city]{san francisco}."
```

**Case 3**

```
Input:    review = "My business trip with Airbnb was great."
Input:    mapping = [["Airbnb", "business"], ["business", "industry"]]
Expected: "My [industry]{business} trip with [business]{Airbnb} was great."
```

**Case 4**

```
Input:    review = "I love apple and fruit and food items."
Input:    mapping = [["apple", "fruit"], ["fruit", "food"], ["food", "apple"]]
Expected: "I love [fruit]{apple} and [food]{fruit} and [apple]{food} items."
```

**Case 5**

```
Input:    review = "I love Apple pie and Google products."
Input:    mapping = [["apple", "fruit"], ["google", "company"]]
Expected: "I love [fruit]{Apple} pie and [company]{Google} products."
```

**Case 6**

```
Input:    review = "I visited [new york city] and saw many new buildings in {york}."
Input:    mapping = [["new", "adjective"], ["york", "city"], ["new york", "location"], ["new york city", "metropolis"]]
Expected: "I visited [[metropolis]{new york city}] and saw many [adjective]{new} buildings in {[city]{york}}."
```

**Case 7**

```
Input:    review = ""
Input:    mapping = [["test", "category"]]
Expected: ""
```

**Case 8**

```
Input:    review = "Hello world!"
Input:    mapping = [["xyz", "category"]]
Expected: "Hello world!"
```
