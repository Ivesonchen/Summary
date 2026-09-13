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

思路：给每个单词算一个"规范化签名"，互为字母异位词的单词签名相同。 签名可以是排序后的字符串（O(L log L)），也可以是 26 个字母的计数串（O(L)）。 这里用计数串，避免排序开销。用 HashMap<签名, 该组单词列表> 分组。

Time  O(n * L) - n words, L average length; building each signature is O(L). Space O(n * L) - the map holds every word once.

## Solution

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
