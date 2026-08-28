# Build Transition Graph

| Field | Value |
| --- | --- |
| Company | Atlassian |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/atlassian/coding-questions/6a221ee6981072682a6f1e06/practice?questionId=6a222b9c981072682a6f1e5a |

## Problem

You are given a list of **unordered** server access logs. Each entry is a three-element array `[<timestampString>, <userId>, <resource>]`. Build a **transition graph** showing how users move between resources. Each user's timestamps are distinct.

For a path `[r1, r2, ..., rN]`, the transitions are `"START" → r1`, `r1 → r2`, ..., and `rN → "END"`, where `"START"` is a virtual state before any user's first resource and `"END"` is a virtual terminal state after any user's last resource. Neither `"START"` nor `"END"` appears as an actual resource name. If multiple users produce the same transition, their counts accumulate.

For each source (including `"START"`), compute the probability of transitioning to each target as the count of that transition divided by the total outgoing transitions from that source.

Return the graph as a flat sorted array of rows. Each row is a three-element array `[<sourceResource>, <targetResource>, <probabilityString>]`, where `probabilityString` is the probability rounded to exactly **2 decimal places** (e.g., `"0.60"`, `"0.71"`).

Rows are sorted first by `sourceResource` **lexicographically ascending**, then by `targetResource` **lexicographically ascending**. You may assume `"END"` never appears as a source.

**Constraints:**
- 1 ≤ `logs.size()` ≤ 10<sup>4</sup>
- `timestampString` is a valid string representation of a non-negative integer that fits in a signed 64-bit integer.

**Example 1:**
> **Input:** logs = [["1", "user_96", "resource_5"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["1", "user_10", "resource_5"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["301", "user_11", "resource_5"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["301", "user_12", "resource_5"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["603", "user_12", "resource_5"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["1603", "user_12", "resource_7"]]
> **Output:** [["START", "resource_5", "1.00"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["resource_5", "END", "0.60"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["resource_5", "resource_5", "0.20"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["resource_5", "resource_7", "0.20"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["resource_7", "END", "1.00"]]
> **Explanation:** The transition probabilities are computed as follows:
> - user_96, user_10, and user_11 each visit only "resource_5", contributing "START → resource_5" and "resource_5 → END".
> - user_12's path, contributing "START → resource_5", "resource_5 → resource_5", "resource_5 → resource_7", and "resource_7 → END".
> 
> All 4 users start with "resource_5" → "START → resource_5": 4/4 = "1.00". From "resource_5", 5 total outgoing transitions: 3 to "END", 1 self-loop, 1 to "resource_7", giving probabilities "0.60", "0.20", "0.20".

**Example 2:**
> **Input:** logs = [["200", "user_1", "resource_5"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["3", "user_1", "resource_1"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["620", "user_1", "resource_1"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["620", "user_3", "resource_1"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["34", "user_6", "resource_2"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["95", "user_9", "resource_1"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["416", "user_6", "resource_1"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["58523", "user_3", "resource_1"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["53760", "user_3", "resource_3"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["58522", "user_22", "resource_1"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["100", "user_3", "resource_6"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["400", "user_6", "resource_2"]]
> **Output:** [["START", "resource_1", "0.60"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["START", "resource_2", "0.20"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["START", "resource_6", "0.20"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["resource_1", "END", "0.71"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["resource_1", "resource_3", "0.14"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["resource_1", "resource_5", "0.14"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["resource_2", "resource_1", "0.50"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["resource_2", "resource_2", "0.50"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["resource_3", "resource_1", "1.00"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["resource_5", "resource_1", "1.00"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["resource_6", "resource_1", "1.00"]]

**Example 3:**
> **Input:** logs = [["357", "user", "resource_2"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["1262", "user", "resource_1"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["1462", "user", "resource_2"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["1060", "user", "resource_1"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["756", "user", "resource_3"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["1090", "user", "resource_3"]]
> **Output:** [["START", "resource_2", "1.00"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["resource_1", "resource_2", "0.50"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["resource_1", "resource_3", "0.50"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["resource_2", "END", "0.50"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["resource_2", "resource_3", "0.50"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["resource_3", "resource_1", "1.00"]]

## Signature

```java
public List<List<String>> buildTransitionGraph(List<List<String>> logs)
```

## Test cases

**Case 1**

```
Input:    logs = [["1", "user_96", "resource_5"], ["1", "user_10", "resource_5"], ["301", "user_11", "resource_5"], ["301", "user_12", "resource_5"], ["603", "user_12", "resource_5"], ["1603", "user_12", "resource_7"]]
Expected: [["START", "resource_5", "1.00"], ["resource_5", "END", "0.60"], ["resource_5", "resource_5", "0.20"], ["resource_5", "resource_7", "0.20"], ["resource_7", "END", "1.00"]]
```

**Case 2**

```
Input:    logs = [["200", "user_1", "resource_5"], ["3", "user_1", "resource_1"], ["620", "user_1", "resource_1"], ["620", "user_3", "resource_1"], ["34", "user_6", "resource_2"], ["95", "user_9", "resource_1"], ["416", "user_6", "resource_1"], ["58523", "user_3", "resource_1"], ["53760", "user_3", "resource_3"], ["58522", "user_22", "resource_1"], ["100", "user_3", "resource_6"], ["400", "user_6", "resource_2"]]
Expected: [["START", "resource_1", "0.60"], ["START", "resource_2", "0.20"], ["START", "resource_6", "0.20"], ["resource_1", "END", "0.71"], ["resource_1", "resource_3", "0.14"], ["resource_1", "resource_5", "0.14"], ["resource_2", "resource_1", "0.50"], ["resource_2", "resource_2", "0.50"], ["resource_3", "resource_1", "1.00"], ["resource_5", "resource_1", "1.00"], ["resource_6", "resource_1", "1.00"]]
```

**Case 3**

```
Input:    logs = [["357", "user", "resource_2"], ["1262", "user", "resource_1"], ["1462", "user", "resource_2"], ["1060", "user", "resource_1"], ["756", "user", "resource_3"], ["1090", "user", "resource_3"]]
Expected: [["START", "resource_2", "1.00"], ["resource_1", "resource_2", "0.50"], ["resource_1", "resource_3", "0.50"], ["resource_2", "END", "0.50"], ["resource_2", "resource_3", "0.50"], ["resource_3", "resource_1", "1.00"]]
```

**Case 4**

```
Input:    logs = [["100", "alice", "resource_B"], ["50", "alice", "resource_A"], ["200", "alice", "resource_C"]]
Expected: [["START", "resource_A", "1.00"], ["resource_A", "resource_B", "1.00"], ["resource_B", "resource_C", "1.00"], ["resource_C", "END", "1.00"]]
```

**Case 5**

```
Input:    logs = [["1", "alice", "resource_A"], ["2", "alice", "resource_B"], ["1", "bob", "resource_C"]]
Expected: [["START", "resource_A", "0.50"], ["START", "resource_C", "0.50"], ["resource_A", "resource_B", "1.00"], ["resource_B", "END", "1.00"], ["resource_C", "END", "1.00"]]
```

**Case 6**

```
Input:    logs = [["100", "user_1", "resource_A"]]
Expected: [["START", "resource_A", "1.00"], ["resource_A", "END", "1.00"]]
```

**Case 7**

```
Input:    logs = [["1", "u1", "resource_A"], ["2", "u2", "resource_B"], ["3", "u3", "resource_A"]]
Expected: [["START", "resource_A", "0.67"], ["START", "resource_B", "0.33"], ["resource_A", "END", "1.00"], ["resource_B", "END", "1.00"]]
```
