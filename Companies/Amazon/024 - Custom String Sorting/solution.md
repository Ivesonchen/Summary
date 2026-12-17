# Custom String Sorting

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | EASY |
| Topics | STRING |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67ce799a8f73eb6319edd206/practice?questionId=67ce7ab08f73eb6319edd207 |

## Problem

Given a custom alphabet order and an array of strings, sort the strings based on a custom lexicographical order. In this order, the precedence of characters is defined by the provided string `customOrder`. A string `$$x$$` is considered lexicographically smaller than string `$$y$$` if either:
- `$$x$$` is a prefix of `$$y$$` (and thus shorter), or
- there is an index `$$i$$` such that all characters before `$$i$$` are the same in both strings, and the character at `$$i$$` in `$$x$$` appears earlier in order than the character at `$$i$$` in `$$y$$`.

Implement a function that sorts the array `words` according to the custom lexicographical rules described above.

**Constraints:**
- Total length of all strings ≤ `$$10^6$$`
- Every string contains only characters present in the custom order.

**Example 1:**
> **Input:** customOrder = "7BbAz", words = ["Abb", "A7z", "z7AAAA", "BbbABB"]
> **Output:** ["BbbABB", "A7z", "Abb", "z7AAAA"]
> **Explanation:** The comparisons are shown below:
> | String1 | String2 | Larger String | Explanation                                                         |
> |---------|---------|---------------|---------------------------------------------------------------------|
> | Abb     | A7z     | Abb           | The first orders are the same, but "7" comes before "b" in the string order. |
> | Abb     | z7AAAA   | z7AAAA         | "z" comes after "A".                                               |
> | Abb     | BbbABB  | Abb| "A" comes after "B".                                               |
> | A7z     | z7AAAA   | z7AAAA         | "z" comes after "A".                                               |
> | A7z     | BbbABB  | A7z           | "A" comes after "B".                                               |
> | z7AAAA   | BbbABB | z7AAAA   | "z" comes after "B".                                               |

**Example 2:**
> **Input:** customOrder = "9AacB", words = ["BBBBa", "BBBB9", "B9ca", "Aa999", "B9A", "B", "B9A"]
> **Output:** ["Aa999", "B", "B9A", "B9A", "B9ca", "BBBB9", "BBBBa"]

**Example 3:**
> **Input:** customOrder = "cba", words = ["abc", "acb", "bac", "bca", "cab", "cba"]
> **Output:** ["cba", "cab", "bca", "bac", "acb", "abc"]

## 推荐算法

**用自定义字母排名比较首个不同字符**

字典序比较到第一个不同字符就能决定胜负。先为字符建立排名表，再让排序器按该顺序比较，而不是使用字符本身的编码。若公共部分完全相同，短词是长词的前缀，应排在前面。

设字母表长 A，有 n 个单词、最长词长 L。平均时间 O(A + n log n × L)，排名表与对象排序的额外空间 O(A + n)。

## 伪代码

```text
遍历自定义字母表，给每个字符登记它的先后名次
比较两个单词时，从它们的第一个字符一起向右走
    发现名次不同，名次靠前的单词排在前面，结束本次比较
    若一直比到较短单词末尾，则先排较短的单词
用这个比较规则排序所有单词并返回
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public String[] prioritizedSorting(String customOrder, String[] words) {
        // Create a mapping for the order of each character
        Map<Character, Integer> orderMap = new HashMap<>();
        for (int i = 0; i < customOrder.length(); i++) {
            orderMap.put(customOrder.charAt(i), i);
        }

        // Sort the strings based on the custom order
        Arrays.sort(words, ((s1, s2) -> {
            for (int i = 0; i < Math.min(s1.length(), s2.length()); i++) {
                int pos1 = orderMap.getOrDefault(s1.charAt(i), -1);
                int pos2 = orderMap.getOrDefault(s2.charAt(i), -1);
                if (pos1 != pos2) {
                    return Integer.compare(pos1, pos2);
                }
            }
            return Integer.compare(s1.length(), s2.length());
        }));

        return words;
    }
}
```

## Signature

```java
public String[] prioritizedSorting(String customOrder, String[] words)
```

## Test cases

**Case 1**

```
Input:    customOrder = "7BbAz"
Input:    words = ["Abb", "A7z", "z7AAAA", "BbbABB"]
Expected: ["BbbABB", "A7z", "Abb", "z7AAAA"]
```

**Case 2**

```
Input:    customOrder = "9AacB"
Input:    words = ["BBBBa", "BBBB9", "B9ca", "Aa999", "B9A", "B", "B9A"]
Expected: ["Aa999", "B", "B9A", "B9A", "B9ca", "BBBB9", "BBBBa"]
```

**Case 3**

```
Input:    customOrder = "cba"
Input:    words = ["abc", "acb", "bac", "bca", "cab", "cba"]
Expected: ["cba", "cab", "bca", "bac", "acb", "abc"]
```

**Case 4**

```
Input:    customOrder = "5A8ZhgW2"
Input:    words = ["Zhgg2", "hA85WWh", "8g2AAA", "58ghZ22", "ZhggW"]
Expected: ["58ghZ22", "8g2AAA", "ZhggW", "Zhgg2", "hA85WWh"]
```
