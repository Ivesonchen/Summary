# Find Shortest Unique Prefix

| Field | Value |
| --- | --- |
| Company | Meta |
| Difficulty | MEDIUM |
| Topics | TRIE |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/meta/coding-questions/67e4aa9a50b60b77022f3849/practice?questionId=67e4ab3b50b60b77022f384a |

## Problem

Given a list of words, find the shortest unique prefix for each word such that the prefix uniquely identifies it among all words. The shortest unique prefix is the **minimum** starting substring that differentiates the word from the rest. Return the result list in the same order as the input.

**Constraints**
- 1 ≤ `words.length` ≤ 10⁵
- 1 ≤ `words[i].length` ≤ 100
-  Each word consists only of lowercase English letters ('a' - 'z').
-  No word in the list is a prefix of another, ensuring each word can have a unique prefix.

**Example 1:**
> **Input:** words = ["zebra", "dog", "duck", "dove"]
> **Output:** ["z", "dog", "du", "dov"]
> **Explanation:** For "zebra", since no other word starts with 'z', the unique prefix is "z". For "dog", the letter "d" is common with "duck" and "dove", so the prefix is extended to "dog". Similarly, "duck" requires "du" and "dove" needs "dov" to be uniquely identified.

**Example 2:**
> **Input:** words = ["codetest", "code", "coder", "coding"]
> **Output:** ["codet", "code", "coder", "codi"]

**Example 3:**
> **Input:** words = ["a", "ab", "aab", "abc", "aabc", "def"]
> **Output:** ["a", "ab", "aab", "abc", "aabc", "d"]

## 推荐算法

**按字典序排列单词，只比较相邻词的公共前缀**

共享同一前缀的词在字典序中一定相邻成段。因此一个词与其他词共享的最长前缀，只需看它的左右邻居。再多取一个字符就能区分。虽然约束说不存在前缀词，示例却有 code 和 coder，这种情况下短词按示例返回全词。

有 n 个词，最长词长为 L，输出共 R 个字符。时间 O(nL log(n + 1))，排序索引和词引用占 O(n) 空间，含结果共占 O(n + R) 空间。

## 伪代码

```text
记住每个词的原下标，按词的字典序排列这些下标
沿排序结果扫描，最左边没有前邻词，公共长度记为 0
    逐字符求当前词与右邻词的公共前缀长，没有右邻词时取 0
    取左右两个公共长度的较大值加一，最多取到当前词的末尾
    截取这个长度的前缀，填回当前词原来的位置
    保存右侧公共长度，作为下一个词的左侧公共长度
按输入顺序返回所有前缀
```

## Solution

```java
import java.util.*;

class Solution {
    public List<String> findShortestUniquePrefix(List<String> words) {
        String[] input = words.toArray(String[]::new);
        int n = input.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) order[i] = i;
        Arrays.sort(order, Comparator.comparing(i -> input[i]));

        String[] answer = new String[n];
        int sharedLeft = 0;
        for (int i = 0; i < n; i++) {
            int original = order[i];
            String word = input[original];
            int sharedRight = i + 1 < n ? commonPrefix(word, input[order[i + 1]]) : 0;
            int length = Math.min(word.length(), 1 + Math.max(sharedLeft, sharedRight));
            answer[original] = word.substring(0, length);
            sharedLeft = sharedRight;
        }
        return Arrays.asList(answer);
    }

    private int commonPrefix(String a, String b) {
        int length = 0;
        while (length < a.length() && length < b.length() && a.charAt(length) == b.charAt(length)) {
            length++;
        }
        return length;
    }
}
```

## Signature

```java
public List<String> findShortestUniquePrefix(List<String> words)
```

## Test cases

**Case 1**

```
Input:    words = ["zebra", "dog", "duck", "dove"]
Expected: ["z", "dog", "du", "dov"]
```

**Case 2**

```
Input:    words = ["codetest", "code", "coder", "coding"]
Expected: ["codet", "code", "coder", "codi"]
```

**Case 3**

```
Input:    words = ["a", "ab", "aab", "abc", "aabc", "def"]
Expected: ["a", "ab", "aab", "abc", "aabc", "d"]
```

**Case 4**

```
Input:    words = ["application", "apple", "appreciate", "approach", "appropriate"]
Expected: ["appli", "apple", "appre", "approa", "approp"]
```

**Case 5**

```
Input:    words = ["cat", "category", "cathedral", "caterpillar", "catch"]
Expected: ["cat", "categ", "cath", "cater", "catc"]
```

**Case 6**

```
Input:    words = ["aaaaa", "aaaab", "aaaba", "aabaa", "abaaa", "baaaa", "caaaa"]
Expected: ["aaaaa", "aaaab", "aaab", "aab", "ab", "b", "c"]
```
