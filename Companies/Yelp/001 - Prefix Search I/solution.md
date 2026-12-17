# Prefix Search I

| Field | Value |
| --- | --- |
| Company | Yelp |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/yelp/coding-questions/67f56cb283ba2e5f057e6df8/practice?questionId=67f5703f83ba2e5f057e6dfb |

## Problem

Given an array of business names `bizNames`, implement a function that returns the top `k` names containing a given prefix. The prefix should match any word in a business name (case-insensitively). Names are ranked first by the word's position where the prefix first appears, and then alphabetically if there's a tie.

**Constraints:**
- Each business name is a non-empty string consisting of words separated by a space.
- The prefix is a non-empty string and the prefix matching is case-insensitive.
- `k` is a positive integer.

**Example 1:**
> **Input:** bizNames = ["Bobs Burgers", "Burger King", "McDonald's", "Five Guys", "Super Duper Burgers", "Wahlburgers"], prefix = "Bur", k = 2
> **Output:** ["Burger King", "Bobs Burgers"]
> **Explanation:**
> - For "Burger King", splitting yields ["Burger", "King"], and the prefix "Bur" matches "Burger" at index 0.
> - For "Bobs Burgers", splitting yields ["Bobs", "Burgers"], where "Burgers" (at index 1) is the first match.
> - Sorted by the occurrence index, the top 2 names are ["Burger King", "Bobs Burgers"].

**Example 2:**
> **Input:** bizNames = ["Apple Store", "Google", "Microsoft"], prefix = "Z", k = 2
> **Output:** []

**Example 3:**
> **Input:** bizNames = ["Alpha Beta", "Alpha Gamma", "Beta Alpha", "AlphaGo"], prefix = "alpha", k = 2
> **Output:** ["Alpha Beta", "Alpha Gamma"]

## 推荐算法

**逐名称找最早匹配的单词位置，用小根堆选前 k 个**

匹配必须从某个单词的开头开始，不区分大小写。同一名称命中多次时，只用最靠前的单词序号参与排名。堆按该序号升序排列，同序号时直接比较原始商家名的字典序。

名称总长 L，最长名称长 b，共 w 个词，前缀长 p，命中 h 个名称。逐词转小写并比较、入堆和取前 k 项总时间上界 O(L + wp + hb log(h + 1))，额外空间 O(b + p + h)。

## 伪代码

```text
准备按「首次命中词序号，原名称」升序排列的堆
逐个处理商家名称，转小写并按空格拆词
    遍历各词，若以小写前缀开头，就更新最早命中的词序号
    只要命中过，就将最早序号与原名称一起放入堆，整个名称只入堆一次
重复取出堆顶名称，直到取满 k 个或堆为空
返回取出的名称列表，保留原始大小写
```

## Solution

```java
import java.util.*;
import java.math.*;

class BizEntry {
    int index;
    String name;
    BizEntry(int index, String name) {
        this.index = index;
        this.name = name;
    }
}

class Solution {
    public List<String> topKNames(String[] bizNames, String prefix, int k) {
        // Sorts by occurrence index first, then lexicographically.
        PriorityQueue<BizEntry> heap = new PriorityQueue<>((a, b) -> {
            if (a.index != b.index) {
                return a.index - b.index;
            }
            return a.name.compareTo(b.name);
        });

        for (String name : bizNames) {
            String[] words = name.toLowerCase().split(" ");
            int idx = Integer.MAX_VALUE;
            // Check each word for the prefix with minimum index.
            for (int i = 0; i < words.length; i++) {
                if (words[i].startsWith(prefix.toLowerCase())) {
                    idx = Math.min(idx, i);
                }
            }
            // If at least one word matches, add to the heap.
            if (idx != Integer.MAX_VALUE) {
                heap.add(new BizEntry(idx, name));
            }
        }

        List<String> result = new ArrayList<>();
        for (int i = 0; i < k && !heap.isEmpty(); i++) {
            result.add(heap.poll().name);
        }
        return result;
    }
}
```

## Signature

```java
public List<String> topKNames(String[] bizNames, String prefix, int k)
```

## Test cases

**Case 1**

```
Input:    bizNames = ["Bobs Burgers", "Burger King", "McDonald's", "Five Guys", "Super Duper Burgers", "Wahlburgers"]
Input:    prefix = "Bur"
Input:    k = 2
Expected: ["Burger King", "Bobs Burgers"]
```

**Case 2**

```
Input:    bizNames = ["Apple Store", "Google", "Microsoft"]
Input:    prefix = "Z"
Input:    k = 2
Expected: []
```

**Case 3**

```
Input:    bizNames = ["Alpha Beta", "Alpha Gamma", "Beta Alpha", "AlphaGo"]
Input:    prefix = "alpha"
Input:    k = 2
Expected: ["Alpha Beta", "Alpha Gamma"]
```

**Case 4**

```
Input:    bizNames = ["Hello World", "World Hello", "Hi There"]
Input:    prefix = "Hello"
Input:    k = 2
Expected: ["Hello World", "World Hello"]
```

**Case 5**

```
Input:    bizNames = ["A B", "B A", "C D"]
Input:    prefix = "B"
Input:    k = 5
Expected: ["B A", "A B"]
```
