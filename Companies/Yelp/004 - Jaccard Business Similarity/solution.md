# Jaccard Business Similarity

| Field | Value |
| --- | --- |
| Company | Yelp |
| Difficulty | EASY |
| Topics | STRING |
| Interview stage | SCREENING, ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/yelp/coding-questions/67fd437ed2adf72ba62b0ec0/practice?questionId=67fd5bf3d2adf72ba62b0ecc |

## Problem

Given two business names represented as strings `s1` and `s2`, compute the [Jaccard similarity index](https://en.wikipedia.org/wiki/Jaccard_index). The index is defined as the ratio between the number of common distinct words and the total number of distinct words from both strings. The result should be rounded to **two decimal places**. If both input strings are empty, return `1.0`.

**Constraints:**
- Each input string consists of words separated by one space.
- Business names are case-sensitive.

**Example 1:**
> **Input:** s1 = "Roof Repair", s2 = "Larry's Roof Repair"
> **Output:** 0.67
> **Explanation:** The distinct words in "s1" are ["Roof", "Repair"]. The distinct words in "s2" are ["Larry's", "Roof", "Repair"]. The intersection (common words) is ["Roof", "Repair"] and the union is ["Larry's", "Roof", "Repair"]. Therefore, the Jaccard similarity is calculated as 2/3, which results in 0.67 after rounding.

**Example 2:**
> **Input:** s1 = "Plumbing Service", s2 = "Plumbing Service"
> **Output:** 1.0

**Example 3:**
> **Input:** s1 = "Coffee Shop", s2 = "Auto Repair"
> **Output:** 0.0

## 推荐算法

**对区分大小写的词集合求交并比，用整数做两位小数四舍五入**

同一名称中重复出现的词只能算一次。得到交集大小后，并集大小等于两集合大小之和减交集大小。先把比值按百分位用整数舍入，避免 29/200 在二进制浮点中略小于 0.145 而被舍成 0.14。

两个名称共 L 个字符。哈希建表与交集统计平均时间 O(L + 1)，词集合空间 O(L + 1)。

## 伪代码

```text
将两个名称分别按空格拆成去重词集合，保留大小写，空串对应空集
遍历第一集合中的每个词
    若第二集合也有该词，交集计数 I 加一
用两集合的大小之和减 I 得到并集大小 U
若 U 为 0，返回 1.0
将 (200 × I + U) 整除 (2 × U)，得到四舍五入后的百分位整数
把该整数除以 100.0 返回相似度
```

## Solution

```java
import java.util.*;

class Solution {
    public double jaccardSimilarity(String s1, String s2) {
        Set<String> first = words(s1);
        Set<String> second = words(s2);
        long common = 0;
        for (String word : first) {
            if (second.contains(word)) common++;
        }
        long union = (long) first.size() + second.size() - common;
        if (union == 0) return 1.0;
        long hundredths = (200 * common + union) / (2 * union);
        return hundredths / 100.0;
    }

    private Set<String> words(String name) {
        if (name.isEmpty()) return Collections.emptySet();
        return new HashSet<>(Arrays.asList(name.split(" ")));
    }
}
```

## Signature

```java
public double jaccardSimilarity(String s1, String s3)
```

## Test cases

**Case 1**

```
Input:    s1 = "Roof Repair"
Input:    s3 = "Larry's Roof Repair"
Expected: 0.67
```

**Case 2**

```
Input:    s1 = "Plumbing Service"
Input:    s3 = "Plumbing Service"
Expected: 1
```

**Case 3**

```
Input:    s1 = "Coffee Shop"
Input:    s3 = "Auto Repair"
Expected: 0
```

**Case 4**

```
Input:    s1 = "Nail Salon"
Input:    s3 = "Nail Spa Salon and Massage"
Expected: 0.4
```

**Case 5**

```
Input:    s1 = ""
Input:    s3 = ""
Expected: 1
```

**Case 6**

```
Input:    s1 = "Downtown Seattle Premium Italian Restaurant and Wine Bar with Outdoor Patio Seating"
Input:    s3 = "Authentic Italian Restaurant and Pizzeria with Family Recipes and Wine Selection"
Expected: 0.29
```

**Case 7**

```
Input:    s1 = "Bob's Professional Home Cleaning Service Home Office Cleaning Carpet Cleaning Window Cleaning Deep Cleaning Services"
Input:    s3 = "Professional Cleaning and Maintenance Service for Residential and Commercial Properties Carpet Cleaning Deep Cleaning"
Expected: 0.31
```

**Case 8**

```
Input:    s1 = "Nail Salon"
Input:    s3 = ""
Expected: 0
```
