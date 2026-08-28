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
