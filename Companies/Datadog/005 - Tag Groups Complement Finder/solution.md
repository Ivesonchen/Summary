# Tag Groups Complement Finder

| Field | Value |
| --- | --- |
| Company | Datadog |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/datadog/coding-questions/696a75e5cc483345efb1b220/practice?questionId=696a84b7cc483345efb1b23c |

## Problem

You are given a 2D list `groups`, where each element is a list of strings representing tags assigned together within a group. You are also given a list of strings `filter` representing tags to filter by.

A group is considered valid if it contains every tag in `filter`. Your task is to return a list of all **distinct** tags that appear in **at least one** valid group but are **not** present in `filter`. The result should contain each tag at most once and may be returned in any order.

If there are no valid groups, or if all tags in valid groups are in `filter`, return an empty list.

**Constraints:**
* 1 ≤ `groups.length` ≤ 10<sup>5
* 1 ≤ `groups[i].length` ≤ 10<sup>3
* 1 ≤ `filter.length` ≤ 10<sup>3
* All tags are non-empty strings, always quoted (e.g., "apple").
* Tags within the same group are **distinct**.

**Example 1:**
> **Input:** groups = [["apple", "facebook", "google"], ["banana", "facebook"], ["facebook", "google", "tesla"], ["intuit", "google", "facebook"]], filter = ["apple"]
> **Output:** ["facebook", "google"]
> **Explanation:** Only the first group contains "apple". Excluding "apple", the remaining tags are "facebook" and "google".

**Example 2:**
> **Input:** groups = [["apple", "facebook", "google"], ["banana", "facebook"], ["facebook", "google", "tesla"], ["intuit", "google", "facebook"]], filter = ["facebook", "google"]
> **Output:** ["apple", "tesla", "intuit"]

**Example 3:**
> **Input:** groups = [["apple", "facebook"], ["google", "tesla"]], filter = ["amazon"]
> **Output:** []

## 推荐算法

**用倒排索引求组号交集，再收集过滤条件以外的标签**

一组包含所有指定标签，等价于组号出现在每个指定标签的组号集合里。先从组数最少的标签开始求交，可以让后续每轮检查的候选尽量少。最后只看这些组，还要去掉过滤标签本身。

设各组共 T 个标签，过滤列表长 f，去重后最小组号集合有 s 项。按常数时间标签比较和平均哈希开销计，时间上界 O(T + f log(f + 1) + fs)，空间 O(T + f)。

## 伪代码

```text
逐组登记每个标签出现过的组号，过滤列表去重
若有过滤标签不在索引中，返回空列表
若无过滤标签，所有组均为候选；否则按对应组数从少到多排列过滤标签
    复制最小组号集，依次与其余集合取交，若交集为空就返回空列表
逐个查看候选组中的标签
    不属于过滤列表的标签才放入结果集合
把去重后的集合转成列表返回，顺序不限
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<String> findComplementTags(List<List<String>> groups, List<String> filter) {
        Map<String, Set<Integer>> tagMap = new HashMap<>();

        // Build inverted index: tag -> group indices
        int i = 0;
        while (i < groups.size()) {
            List<String> group = groups.get(i);
            for (String tag : group) {
                tagMap.computeIfAbsent(tag, k -> new HashSet<>()).add(i);
            }
            i++;
        }

        // Deduplicate filters
        List<String> uniqueFilter = new ArrayList<>(new LinkedHashSet<>(filter));

        Set<String> filterSet;
        Set<Integer> validIdx;

        if (uniqueFilter.isEmpty()) {
            filterSet = new HashSet<>();
            validIdx = new HashSet<>();
            for (int idx = 0; idx < groups.size(); idx++) {
                validIdx.add(idx);
            }
        } else {
            for (String tag : uniqueFilter) {
                if (!tagMap.containsKey(tag)) {
                    return new ArrayList<>();
                }
            }

            // Intersect starting from the smallest posting list
            uniqueFilter.sort((t1, t2) -> Integer.compare(tagMap.get(t1).size(), tagMap.get(t2).size()));

            validIdx = new HashSet<>(tagMap.get(uniqueFilter.get(0)));
            int j = 1;
            while (j < uniqueFilter.size()) {
                String tag = uniqueFilter.get(j);
                validIdx.retainAll(tagMap.get(tag));
                if (validIdx.isEmpty()) {
                    return new ArrayList<>();
                }
                j++;
            }

            filterSet = new HashSet<>(uniqueFilter);
        }

        Set<String> resultSet = new HashSet<>();
        for (int idx : validIdx) {
            List<String> group = groups.get(idx);
            for (String tag : group) {
                if (!filterSet.contains(tag)) {
                    resultSet.add(tag);
                }
            }
        }

        return new ArrayList<>(resultSet);
    }
}
```

## Signature

```java
public List<String> findComplementTags(List<List<String>> groups, List<String> filter)
```

## Test cases

**Case 1**

```
Input:    groups = [["apple", "facebook", "google"], ["banana", "facebook"], ["facebook", "google", "tesla"], ["intuit", "google", "facebook"]]
Input:    filter = ["apple"]
Expected: ["facebook", "google"]
```

**Case 2**

```
Input:    groups = [["apple", "facebook", "google"], ["banana", "facebook"], ["facebook", "google", "tesla"], ["intuit", "google", "facebook"]]
Input:    filter = ["facebook", "google"]
Expected: ["apple", "tesla", "intuit"]
```

**Case 3**

```
Input:    groups = [["apple", "facebook"], ["google", "tesla"]]
Input:    filter = ["amazon"]
Expected: []
```

**Case 4**

```
Input:    groups = [["a", "b", "c"], ["a", "d"], ["a", "e", "f"]]
Input:    filter = ["a"]
Expected: ["b", "c", "d", "e", "f"]
```

**Case 5**

```
Input:    groups = [["x", "y"], ["x", "y", "z"]]
Input:    filter = ["x", "y"]
Expected: ["z"]
```

**Case 6**

```
Input:    groups = [["t1", "t2", "t3", "t4"], ["t2", "t3", "t5"], ["t1", "t2", "t3", "t6"], ["t2", "t3", "t7"], ["t3", "t8"]]
Input:    filter = ["t2", "t3"]
Expected: ["t1", "t4", "t5", "t6", "t7"]
```

**Case 7**

```
Input:    groups = [["solo"]]
Input:    filter = ["solo"]
Expected: []
```
