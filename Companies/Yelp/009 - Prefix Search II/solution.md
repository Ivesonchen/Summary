# Prefix Search II

| Field | Value |
| --- | --- |
| Company | Yelp |
| Difficulty | HARD |
| Topics | TRIE |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/yelp/coding-questions/67f8221d1d70a71460925c52/practice?questionId=67f8222b1d70a71460925c53 |

## Problem

*(This question is a variation of the LeetCode question [1268. Search Suggestions System](https://leetcode.com/problems/search-suggestions-system/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given a list of business names `bizNames` and a series of prefix queries, implement an efficient search that returns all business names where **at least one individual** word starts with the given prefix. The match is case-insensitive. For each business name, if the prefix occurs in multiple words, only the **first (leftmost) occurrence** is considered for sorting.

The result list should be sorted in ascending order by the index of the first occurrence of the prefix within each business name. If multiple names share the same prefix index, their relative order can be arbitrary.

Implement the `QuerySystem` class:
- `QuerySystem(String[] bizNames)`
  Initializes the search system with an array of business names.
- `List<String> query(String prefix)` Returns a list of business names whose words start with the given `prefix` (case-insensitive).  The results should be sorted based on the earliest position of the prefix in each name.

Assume there is a limited set of business names and a high volume of prefix-based queries. Your solution should be optimized for efficient search performance.

**Constraints:**
- Words in the business name are only separated by spaces.

**Example:**
> **Input:**
> ["QuerySystem", "query", "query", "query", "query", "query"]
> [["Alpha Beta", "Beta Alpha", "Gamma Delta", "AlphaGo", "Deep Mind"], ["Al"], ["Be"], ["Ga"], ["dE"], ["xyz"]]
> **Output:**
> [null, ["Alpha Beta", "AlphaGo", "Beta Alpha"], ["Beta Alpha", "Alpha Beta"], ["Gamma Delta"], ["Deep Mind", "Gamma Delta"], []]
> **Explanation:**
> - `QuerySystem system = new QuerySystem(bizNames);`
> - `system.query("Al");` // Returns ["Alpha Beta", "AlphaGo", "Beta Alpha"]. Because "Alpha Beta" and "AlphaGo" match the prefix "Al" at index 0, while "Beta Alpha" matches at index 6. ["AlphaGo", "Alpha Beta", "Beta Alpha"] is also considered correct.
> - `system.query("Be");` // Returns ["Beta Alpha", "Alpha Beta"].
> - `system.query("Ga");` // Returns ["Gamma Delta"].
> - `system.query("dE");` // Returns ["Deep Mind", "Gamma Delta"].
> - `system.query("xyz");` // Returns [].

## 推荐算法

**预建单词前缀树，在节点按首次命中的字符位置分组**

反复查询时，把排序工作移到建树阶段。按原名从左到右扫描单词，每到一个前缀节点，只登记这家商户第一次命中的词首字符下标。不能在全名中搜索单词子串，否则前一个词的内部匹配可能错误地提前排名。同位置允许任意次序。

所有名称总长 L，最长名称长 b，前缀长 p，命中 r 个名称。构建平均时间 O(L log(b + 2))，索引空间 O(L + 1)，单次查询平均时间和含结果的额外空间均为 O(p + r + 1)。

## 伪代码

```text
保留原始名称数组，建立空前缀树，节点内按起始字符下标维护有序分组
按商户编号逐个扫描名称，跳过空格，记下每个单词的实际起始下标
    从根开始，逐个读入该词的小写字符，路径不存在就创建
    每到一个前缀节点，若本商户尚未登记，就把编号加入这个词首下标对应的组
    同一名称后续单词再经过此节点时不重复登记
查询时将前缀转为小写，从根逐字符匹配
    若缺少分支就返回空列表
    到达目标节点后按下标升序依次读取各组编号
将编号还原成原始名称并返回
```

## Solution

```java
import java.util.*;

class TrieNode {
    final Map<Character, TrieNode> children = new HashMap<>();
    final TreeMap<Integer, List<Integer>> byStart = new TreeMap<>();
    int lastBusiness = -1;
}

public class QuerySystem {
    private final TrieNode root = new TrieNode();
    private final String[] bizNames;

    public QuerySystem(String[] bizNames) {
        this.bizNames = bizNames.clone();
        for (int id = 0; id < bizNames.length; id++) {
            String name = bizNames[id];
            int pos = 0;
            while (pos < name.length()) {
                if (name.charAt(pos) == ' ') {
                    pos++;
                    continue;
                }
                int start = pos;
                TrieNode node = root;
                while (pos < name.length() && name.charAt(pos) != ' ') {
                    char c = Character.toLowerCase(name.charAt(pos++));
                    node = node.children.computeIfAbsent(c, key -> new TrieNode());
                    if (node.lastBusiness != id) {
                        node.byStart.computeIfAbsent(start, key -> new ArrayList<>()).add(id);
                        node.lastBusiness = id;
                    }
                }
            }
        }
    }

    public List<String> query(String prefix) {
        List<String> result = new ArrayList<>();
        TrieNode node = root;
        for (char c : prefix.toCharArray()) {
            node = node.children.get(Character.toLowerCase(c));
            if (node == null) return result;
        }
        for (List<Integer> group : node.byStart.values()) {
            for (int id : group) result.add(bizNames[id]);
        }
        return result;
    }
}
```

## Signature

```java
public List<String> query(String prefix)
```

## Test cases

**Case 1**

```
# QuerySystem
Input:    arg0 = ["Alpha Beta", "Beta Alpha", "Gamma Delta", "AlphaGo", "Deep Mind"]
Expected: null
# query
Input:    prefix = "Al"
Expected: [["Alpha Beta", "AlphaGo", "Beta Alpha"], ["AlphaGo", "Alpha Beta", "Beta Alpha"]]
# query
Input:    prefix = "Be"
Expected: [["Beta Alpha", "Alpha Beta"]]
# query
Input:    prefix = "Ga"
Expected: [["Gamma Delta"]]
# query
Input:    prefix = "dE"
Expected: [["Deep Mind", "Gamma Delta"]]
# query
Input:    prefix = "xyz"
Expected: [[]]
```

**Case 2**

```
# QuerySystem
Input:    arg0 = ["Bobs Burgers", "Burger King", "McDonald's", "Five Guys", "Super Duper Burgers", "Wahlburgers"]
Expected: null
# query
Input:    prefix = "Bur"
Expected: [["Burger King", "Bobs Burgers", "Super Duper Burgers"]]
# query
Input:    prefix = "Wa"
Expected: [["Wahlburgers"]]
# query
Input:    prefix = "Du"
Expected: [["Super Duper Burgers"]]
```

**Case 3**

```
# QuerySystem
Input:    arg0 = ["Quick Quack", "Quickly Done", "The Quick Brown Fox"]
Expected: null
# query
Input:    prefix = "Qui"
Expected: [["Quick Quack", "Quickly Done", "The Quick Brown Fox"], ["Quickly Done", "Quick Quack", "The Quick Brown Fox"]]
# query
Input:    prefix = "Qua"
Expected: [["Quick Quack"]]
# query
Input:    prefix = "Bro"
Expected: [["The Quick Brown Fox"]]
```

**Case 4**

```
# QuerySystem
Input:    arg0 = ["One Two", "Three Four"]
Expected: null
# query
Input:    prefix = "Z"
Expected: [[]]
# query
Input:    prefix = "on"
Expected: [["One Two"]]
# query
Input:    prefix = "Th"
Expected: [["Three Four"]]
# query
Input:    prefix = "Fourr"
Expected: [[]]
```

**Case 5**

```
# QuerySystem
Input:    arg0 = ["Test Tester Testing", "Exam Test"]
Expected: null
# query
Input:    prefix = "Test"
Expected: [["Test Tester Testing", "Exam Test"]]
# query
Input:    prefix = "Tes"
Expected: [["Test Tester Testing", "Exam Test"]]
# query
Input:    prefix = "Teste"
Expected: [["Test Tester Testing"]]
# query
Input:    prefix = "Ex"
Expected: [["Exam Test"]]
```
