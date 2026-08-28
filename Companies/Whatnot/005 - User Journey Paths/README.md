# User Journey Paths

| Field | Value |
| --- | --- |
| Company | Whatnot |
| Difficulty | MEDIUM |
| Topics | TRIE |
| Interview stage | SCREENING, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/whatnot/coding-questions/6a2091bf8b879849ebc118ab/practice?questionId=6a2091c38b879849ebc118ad |

## Problem

*(This question is a variation of the LeetCode question [208. Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a list of user action logs `logs`, where each log entry is a list of exactly three strings: `[userId, timestamp, action]`. The `timestamp` is a numeric string used only for ordering. For each user, their actions must be processed in ascending order of the integer value of `timestamp`, not lexicographic order. Each user has distinct timestamp values.

Build a **User Journey Trie** from all users' action sequences. For each user, their sorted actions form one path in the Trie. Each Trie node represents an action at a specific depth. The count of a node is the number of distinct users whose journey passes through that exact prefix.

Return a list of strings representing the Trie, where each string represents one node with the following formatting rules: 
- The root is implicit and should not be included in the output.
- Root children are at depth `0`.
- A depth-0 node is formatted as:`"<action> (<count>)"`
- A node at depth `d >= 1` is formatted with `2 * depth` dots followed by `"> "`, for example:
  - depth 1: `"..> action (count)"`
  - depth 2: `"....> action (count)"`
  - depth 3: `"......> action (count)"`

- Children under the same node must be listed in lexicographic order by action name.
- If `logs` is empty, return an empty list.

**Constraints:**

- 0 <= `logs.size()`<= `$$10^5$$`
- `logs[i].length == 3`
- `userId`, `timestamp`, and `action` are non-empty strings
- `timestamp` represents a non-negative integer

**Example 1:**

> **Input:** logs = [["100", "1000", "A"], ["300", "1150", "A"], ["200", "1200", "B"], ["100", "1200", "B"], ["100", "1300", "C"], ["200", "1400", "A"], ["300", "1500", "B"], ["300", "1550", "B"], ["100", "1560", "D"]]
> **Output:** ["A (2)", "..> B (2)", "....> B (1)", "....> C (1)", "......> D (1)", "B (1)", "..> A (1)"]
> **Explanation:** After sorting each user's logs by integer timestamp, the journeys are:
> - User "100": A -> B -> C -> D
> - User "200": B -> A
> - User "300": A -> B -> B
> 
> Users "100" and "300" share the prefix A -> B, so those nodes have a count 2. Under the shared A -> B node, user "300" continues with B, while user "100" continues with C -> D. Since children are sorted lexicographically, B appears before C.
> ```
> A (2)
> ..> B (2)
> ....> C (1)
> ......> D (1)
> ....> B (1)
> B (1)
> ..> A (1)
> ```

**Example 2:**

> **Input:** logs = [["100", "1", "A"], ["101", "2", "A"], ["100", "3", "B"], ["102", "4", "B"], ["101", "5", "C"], ["100", "6", "C"], ["103", "7", "A"], ["103", "8", "B"]]
> **Output:** ["A (3)", "..> B (2)", "....> C (1)", "..> C (1)", "B (1)"]

**Example 3:**

> **Input:** logs = [["1", "300", "C"], ["1", "100", "A"], ["1", "200", "B"], ["2", "200", "X"], ["2", "100", "Y"]]
> **Output:** ["A (1)", "..> B (1)", "....> C (1)", "Y (1)", "..> X (1)"]

## Signature

```java
public List<String> buildActionSummary(List<List<String>> logs)
```

## Test cases

**Case 1**

```
Input:    logs = [["100", "1000", "A"], ["300", "1150", "A"], ["200", "1200", "B"], ["100", "1200", "B"], ["100", "1300", "C"], ["200", "1400", "A"], ["300", "1500", "B"], ["300", "1550", "B"], ["100", "1560", "D"]]
Expected: ["A (2)", "..> B (2)", "....> B (1)", "....> C (1)", "......> D (1)", "B (1)", "..> A (1)"]
```

**Case 2**

```
Input:    logs = [["100", "1", "A"], ["101", "2", "A"], ["100", "3", "B"], ["102", "4", "B"], ["101", "5", "C"], ["100", "6", "C"], ["103", "7", "A"], ["103", "8", "B"]]
Expected: ["A (3)", "..> B (2)", "....> C (1)", "..> C (1)", "B (1)"]
```

**Case 3**

```
Input:    logs = [["1", "300", "C"], ["1", "100", "A"], ["1", "200", "B"], ["2", "200", "X"], ["2", "100", "Y"]]
Expected: ["A (1)", "..> B (1)", "....> C (1)", "Y (1)", "..> X (1)"]
```

**Case 4**

```
Input:    logs = [["1", "10", "B"], ["1", "2", "A"], ["2", "1", "A"], ["2", "11", "C"]]
Expected: ["A (2)", "..> B (1)", "..> C (1)"]
```

**Case 5**

```
Input:    logs = [["1", "100", "A"], ["1", "200", "B"], ["1", "300", "B"], ["2", "100", "A"], ["2", "200", "B"]]
Expected: ["A (2)", "..> B (2)", "....> B (1)"]
```

**Case 6**

```
Input:    logs = []
Expected: []
```

**Case 7**

```
Input:    logs = [["1", "100", "X"]]
Expected: ["X (1)"]
```
