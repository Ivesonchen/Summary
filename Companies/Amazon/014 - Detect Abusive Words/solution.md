# Detect Abusive Words

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | HARD |
| Topics | TRIE |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/688bd4593867670cfb894187/practice?questionId=688bd5423867670cfb894188 |

## Problem

Many online platforms receive large volumes of user comments daily. To bypass automatic moderation, some users attempt to disguise abusive words using symbols, numbers, or alternate characters. For example, `"@ss"` might be a disguised form of `"ass"`.

You are given a list of `comments`, where each element is a string of text submitted by a user. You are also given a list of known `abuseWords`, which are lowercase English words without any obfuscation.

Additionally, you are provided with a transformation map in the form of two arrays:
- `transformMapKey` — an array of characters that may appear in obfuscated text (e.g., `'@'`, `'3'`, `'1'`)
- `transformMapVals` — a 2D array where `transformMapVals[i]` is the list of lowercase letters that `transformMapKey[i]` can be interpreted as

Your task is to detect which comments contain **at least one** abusive word, considering that the comment may contain transformed (obfuscated) characters. The transformation rules are defined only by the mapping provided. If a character is not listed in `transformMapKey` and is not an English letter, it should not be considered as part of a valid abusive word match.

Return a list of **0-based indices** of the comments that contain at least one abusive word (directly or via transformation).

**Constraints:**
- 1 <= `comments.length` <= `$${10^4}$$`
- 1 <= `abuseWords.length` <= `$${10^3}$$`
- `transformMapKey.length == transformMapVals.length`
- Matching is **case-insensitive**

**Example 1:**
> **Inputs:** comments = ["You are such an @ss", "You are amazing"], abuseWords = ["ass", "fucker", "fuck"], transformMapKey = ["@", "0", "3", "1", "x", "f", "k", "s", "c"], transformMapVals = [["a"], ["o"], ["e"], ["i", "l"], ["u"], ["f"], ["k"], ["s"], ["c"]];
> **Outputs:** [0]
> **Explanation:** The word "@ss" appears in the comment. With the mapping '@' -> 'a', it transforms into "ass", which is a known abusive word.

**Example 2:**
> **Inputs:** comments = ["Get lost you fxxk3r"], abuseWords = ["ass", "fucker", "fuck"], transformMapKey = ["@", "0", "3", "1", "x", "f", "k", "s", "c"], transformMapVals = [["a"], ["o"], ["e"], ["i", "l"], ["u", "c"],  ["f"], ["k"], ["s"], ["c"]];
> **Outputs:** [0]

**Example 3:**
> **Inputs:** comments = ["I love this!"], abuseWords = ["ass", "fucker", "fuck"], transformMapKey = ["@", "0", "3", "1", "x", "f", "k", "s", "c"], transformMapVals = [["a"], ["o"], ["e"], ["i", "l"], ["u"], ["f"], ["k"], ["s"], ["c"]];
> **Outputs:** []

## 推荐算法

**前缀树共享词典路径，按给定映射判断评论是否命中**

一条评论中的符号可能对应多个字母。若先生成所有替换后的整句，许多候选从第一位就不可能命中。改为沿词典的前缀树同步匹配，只继续检查词典中已有的分支。

设词典和映射总长为 S，评论总长 n，最长词长 L，单字符最多 b 个候选。最坏时间 O(S + n × (b + 1)^L)，索引空间 O(S)，单次递归路径及候选列表占 O(Lb)，另需当前评论副本。

## 伪代码

```text
把映射表与词典统一为小写，并在前缀树标出每个完整词的终点
按原下标处理每条评论，逐个尝试作为匹配的起点
    到达完整词的终点即命中；文本用完仍不到词尾则失败
    按给定映射列出当前字符可能代表的字母，字母本身也作为候选
    只沿存在的树边递归匹配下一位，任一路成功就停止
每条命中评论只记录一次下标，按出现顺序返回
```

## Solution

```java
import java.util.*;

class Solution {
    public List<Integer> detectAbuse(
            String[] comments,
            List<String> abuseWords,
            List<String> transformMapKey,
            List<List<String>> transformMapVals) {

        // Build transformation map
        Map<Character, List<Character>> transformMap = buildTransformMap(transformMapKey, transformMapVals);

        // Insert all abuse words into the trie
        Trie trie = new Trie();
        for (String word : abuseWords) {
            trie.insert(word.toLowerCase());
        }

        List<Integer> result = new ArrayList<>();

        // Check each comment
        for (int index = 0; index < comments.length; index++) {
            String comment = comments[index].toLowerCase();
            if (containsAbuse(comment, trie, transformMap)) {
                result.add(index);
            }
        }

        return result;
    }

    private Map<Character, List<Character>> buildTransformMap(List<String> keys, List<List<String>> vals) {
        Map<Character, List<Character>> map = new HashMap<>();
        for (int i = 0; i < keys.size(); i++) {
            String keyStr = keys.get(i).toLowerCase();
            if (keyStr.isEmpty()) continue;
            char keyChar = keyStr.charAt(0);

            map.putIfAbsent(keyChar, new ArrayList<>());

            for (String mapped : vals.get(i)) {
                if (!mapped.isEmpty()) {
                    map.get(keyChar).add(mapped.toLowerCase().charAt(0));
                }
            }
        }
        return map;
    }

    private boolean containsAbuse(String comment, Trie trie, Map<Character, List<Character>> transformMap) {
        int n = comment.length();
        for (int i = 0; i < n; i++) {
            if (trie.matchesFrom(comment, i, transformMap)) {
                return true;
            }
        }
        return false;
    }
}

// Classic Trie
class Trie {

    static class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        boolean isEnd = false;
    }

    private final TrieNode root = new TrieNode();

    // Insert an abuse word into the trie
    public void insert(String word) {
        TrieNode node = root;
        for (char ch : word.toCharArray()) {
            node = node.children.computeIfAbsent(ch, k -> new TrieNode());
        }
        node.isEnd = true;
    }

    public boolean matchesFrom(String text, int start, Map<Character, List<Character>> transformMap) {
        return dfs(text, start, root, transformMap);
    }

    private boolean dfs(String text, int pos, TrieNode node, Map<Character, List<Character>> transformMap) {
        if (node.isEnd) return true;
        if (pos >= text.length()) return false;

        char c = text.charAt(pos);
        List<Character> candidates = new ArrayList<>();

        // Add transformations if available
        if (transformMap.containsKey(c)) {
            candidates.addAll(transformMap.get(c));
        }

        // If it's already a letter, add itself
        if (Character.isLetter(c)) {
            candidates.add(c);
        }

        for (char realChar : candidates) {
            if (node.children.containsKey(realChar)) {
                if (dfs(text, pos + 1, node.children.get(realChar), transformMap)) {
                    return true;
                }
            }
        }

        return false;
    }
}
```

## Signature

```java
public List<Integer> detectAbuse(String[] comments, List<String> abuseWords, List<String> transformMapKey, List<List<String>> transformMapVals)
```

## Test cases

**Case 1**

```
Input:    comments = ["You are such an @ss", "You are amazing"]
Input:    abuseWords = ["ass", "fucker", "fuck"]
Input:    transformMapKey = ["@", "0", "3", "1", "x", "f", "k", "s", "c"]
Input:    transformMapVals = [["a"], ["o"], ["e"], ["i"], ["u"], ["f"], ["k"], ["s"], ["c"]]
Expected: [0]
```

**Case 2**

```
Input:    comments = ["Get lost you fxxk3r"]
Input:    abuseWords = ["ass", "fucker", "fuck"]
Input:    transformMapKey = ["@", "0", "3", "1", "x", "f", "k", "s", "c"]
Input:    transformMapVals = [["a"], ["o"], ["e"], ["i", "l"], ["u", "c"], ["f"], ["k"], ["s"], ["c"]]
Expected: [0]
```

**Case 3**

```
Input:    comments = ["I love this!"]
Input:    abuseWords = ["ass", "fucker", "fuck"]
Input:    transformMapKey = ["@", "0", "3", "1", "x", "f", "k", "s", "c"]
Input:    transformMapVals = [["a"], ["o"], ["e"], ["i", "l"], ["u"], ["f"], ["k"], ["s"], ["c"]]
Expected: []
```

**Case 4**

```
Input:    comments = ["Nice work team!", "This is 5tup1d", "Well done, great effort!"]
Input:    abuseWords = ["ass", "fucker", "fuck", "stupid"]
Input:    transformMapKey = ["@", "0", "3", "1", "x", "f", "k", "s", "c", "5"]
Input:    transformMapVals = [["a"], ["o"], ["e"], ["i", "l"], ["u"], ["f"], ["k"], ["s"], ["c"], ["s"]]
Expected: [1]
```

**Case 5**

```
Input:    comments = ["Nice work team!", "This is 5tup1d", "Well done, great effort!", "You are such an @ss"]
Input:    abuseWords = ["ass", "fucker", "fuck", "stupid"]
Input:    transformMapKey = ["@", "0", "3", "1", "x", "f", "k", "s", "c", "5"]
Input:    transformMapVals = [["a"], ["o"], ["e"], ["i", "l"], ["u"], ["f"], ["k"], ["s"], ["c"], ["s"]]
Expected: [1, 3]
```
