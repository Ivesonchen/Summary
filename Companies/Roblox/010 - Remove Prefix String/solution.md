# Remove Prefix String

| Field | Value |
| --- | --- |
| Company | Roblox |
| Difficulty | MEDIUM |
| Topics | TRIE, STRING |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/roblox/coding-questions/68ac4e241bf7d2097f647ef4/practice?questionId=68ac50961bf7d2097f647ef5 |

## Problem

Given a list of **unique** strings `words`. You need to remove every string that is a **prefix** of any other string in the list.

A string `a` is a prefix of string `b` if `b` starts with `a` and the length of `a` is **strictly less** than the length of `b`.

Your output should contain only the strings from `words` that are **not** a prefix of any other string in the list, and the **relative order** of the strings in the output list must match their order in the original input list.

**Constraints:**

* 1 ≤ `words.length` ≤ 10⁴
* 1 ≤ `words[i].length` ≤ 100
* Each `words[i]` consists of lowercase English letters, spaces, or printable characters.
* All strings in `words` are distinct.

**Example 1:**

> **Input:** words = ["a", "abc", "abc hello", "bc"]
> **Output:** ["abc hello", "bc"]
> **Explanation:**
> - "a" is a prefix of both "abc" and "abc hello", so it is removed.
> -  "abc" is a prefix of "abc hello", so it is removed.
> - "abc hello" and "bc" are not prefixes of any other string.

**Example 2:**

> **Input:** words = ["a", "ab", "abc"]
> **Output:** \["abc"]

**Example 3:**

> **Input:** words = \["cat", "dog", "bird", "fish"]
> **Output:** \["cat", "dog", "bird", "fish"]

## 推荐算法

**建字典树，按原顺序保留终点没有子节点的词**

每个输入串在字典树中对应从根出发的一条路径。走完整条路径后若还能向下走，建树时就有更长的词经过这里，当前串是它的严格前缀。第二遍按输入顺序筛选，不按树的分支顺序输出。

设所有字符串总长 L。每个字符建树和查找各一次，平均时间 O(L)，字典树和结果共占 O(L) 空间。

## 伪代码

```text
先把所有词逐字符插入同一棵字典树，缺少分支就建立
每个词走完时标记终点，空格也作为普通字符
再按原顺序逐个检查输入词
    从根沿该词的字符走到终点
    若终点仍有子节点，跳过这个词，否则把它加入结果
返回保留下来的词
```

## Solution

```java
import java.util.*;
import java.math.*;

class TrieNode {
    Map<Character, TrieNode> children = new HashMap<>();
    boolean isEnd = false;
}

class Solution {
    public List<String> removePrefix(List<String> words) {
        TrieNode root = new TrieNode();

        // Insert all words into Trie
        for (String word : words) {
            TrieNode curr = root;
            for (char c : word.toCharArray()) {
                if (!curr.children.containsKey(c)) {
                    curr.children.put(c, new TrieNode());
                }
                curr = curr.children.get(c);
            }
            curr.isEnd = true;
        }

        List<String> result = new ArrayList<>();

        // Check each word if it's a prefix of any other word
        for (String word : words) {
            TrieNode curr = root;
            for (char c : word.toCharArray()) {
                curr = curr.children.get(c);
            }
            if (curr.children.isEmpty()) {
                result.add(word);
            }
        }

        return result;
    }
}
```

## Signature

```java
public List<String> removePrefix(List<String> words)
```

## Test cases

**Case 1**

```
Input:    words = ["a", "abc", "abc hello", "bc"]
Expected: ["abc hello", "bc"]
```

**Case 2**

```
Input:    words = ["a", "ab", "abc"]
Expected: ["abc"]
```

**Case 3**

```
Input:    words = ["cat", "dog", "bird", "fish"]
Expected: ["cat", "dog", "bird", "fish"]
```

**Case 4**

```
Input:    words = ["data@", "data@123", "data@123.txt", "config-file", "config-file.yaml"]
Expected: ["data@123.txt", "config-file.yaml"]
```

**Case 5**

```
Input:    words = ["x", "xy", "xyz", "y", "yz", "z"]
Expected: ["xyz", "yz", "z"]
```

**Case 6**

```
Input:    words = ["single"]
Expected: ["single"]
```

**Case 7**

```
Input:    words = ["user@domain", "user@domain.com", "path/to", "path/to/file", "api://v1", "api://v1/users"]
Expected: ["user@domain.com", "path/to/file", "api://v1/users"]
```

**Case 8**

```
Input:    words = ["prefix", "prefixabc", "prefixabcdef", "other", "othertest", "independent"]
Expected: ["prefixabcdef", "othertest", "independent"]
```
