# Group Anagrams

| Field | Value |
| --- | --- |
| Category | String |

## Problem

Given an array of strings strs, group the anagrams together. You may return the answer in any order.

```text
Example: ["eat","tea","tan","ate","nat","bat"]
      -> [["eat","tea","ate"],["tan","nat"],["bat"]]
```

## 推荐算法

**按排好序的字符分组**

异位词只改变字符的顺序，不改变每个字符的次数。按 Unicode 码点排序后，两个词的排序结果相同，当且仅当它们互为异位词。用排序结果作键，组内存原词，重复的词也保留。这样不必假设输入只有 26 个小写字母。

设有 n 个词，第 i 个词长为 Lᵢ。时间平均 O(n + ∑ Lᵢ log(Lᵢ + 1))，含分组键和输出的空间 O(n + ∑ Lᵢ)。

## 伪代码

```text
建立空表，把排序后的字符串映射到一组原词
依次取出每个原词：
    取出它的全部码点，按从小到大排序
    把排好的码点拼成键
    若表中没有这个键，先建一个空组
    把原词追加到该组
返回表中的所有组
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String word : strs) {
            int[] sorted = word.codePoints().sorted().toArray();
            String key = new String(sorted, 0, sorted.length);
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：给每个单词算一个"规范化签名"，互为字母异位词的单词签名相同。 签名可以是排序后的字符串（O(L log L)），也可以是 26 个字母的计数串（O(L)）。 这里用计数串，避免排序开销。用 HashMap<签名, 该组单词列表> 分组。

Time  O(n * L) - n words, L average length; building each signature is O(L). Space O(n * L) - the map holds every word once.

### 原始代码（仅供对照）

```java
public class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> signatureToGroup = new HashMap<>();

        for (String word : strs) {
            int[] letterCounts = new int[26];
            for (int i = 0; i < word.length(); i++) {
                letterCounts[word.charAt(i) - 'a']++;
            }

            // Separator keeps "1,11" from colliding with "11,1".
            StringBuilder signatureBuilder = new StringBuilder();
            for (int count : letterCounts) {
                signatureBuilder.append(count).append('#');
            }
            String signature = signatureBuilder.toString();

            signatureToGroup.computeIfAbsent(signature, key -> new ArrayList<>()).add(word);
        }

        return new ArrayList<>(signatureToGroup.values());
    }
}
```
