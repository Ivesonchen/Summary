# Role Privilege System

| Field | Value |
| --- | --- |
| Company | Robinhood |
| Difficulty | MEDIUM |
| Topics | GRAPH, SORTING |
| Interview stage | SCREENING, ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/robinhood/coding-questions/6801bfbd6cd5d6c88778f209/practice?questionId=6801c3b66cd5d6c88778f20c |

## Problem

In an access‑control system, each role may have privileges explicitly **allowed** or **disallowed**, and can **inherit** privileges from other roles. Given a hierarchy of roles (a **Directed Acyclic Graph**) and per‑role allowed/disallowed privilege lists, determine the final set of privileges each role is permitted.

You are given:  
- An integer `n` (roles are labeled `0` to `n-1`).  
- A list `grants` of pairs `[from, to]`, meaning role `to` inherits from role `from`.  
- `allowedList`: list of privileges (letters `'A'` - `'Z'`) explicitly allowed for roles in order.  
- `disallowedList`: list of privileges explicitly disallowed for roles in order.

Return an array `answer` of length `n`, where `answer[i]` is the **sorted** list of effective privileges for role `i` after inheritance and removing any disallowed ones.

**Constraints:**
- 1 <= `n` <= 1000
- 0 <= `grants.length` <= `$$10^{\text{4}}$$`
- 0 <= `allowedList[i].length`, `disallowedList[i].length` <= 26
- No cycles in `grants` (the graph is a DAG).

**Example 1**
> **Input:** n = 3, grants = [[0, 1], [1, 2]], allowedList = [["B"], ["A"], []], disallowedList = [[], [], ["B"]]
> **Output:** [["B"], ["A", "B"], ["A"]]
> **Explanation:**  
> - Role 0 only has privilege "B".  
> - Role 1 inherits "B" and also has "A", so its privileges are ["A", "B"].  
> - Role 2 inherits ["A", "B"] but has "B" disallowed, leaving only ["A"].  

**Example 2**
> **Input:** n = 3, grants = [[0, 1], [0, 2]], allowedList = [["B"], ["A"], []], disallowedList = [[], [], ["B"]]
> **Output:** [["B"], ["A", "B"], []]

**Example 3**
> **Input:** n = 4, grants = [[0, 1], [1, 2], [1, 3]], allowedList = [["A", "B"], ["C"], ["D"], ["E"]], disallowedList = [[], ["B"], [], ["A"]]
> **Output:**  [["A", "B"], ["A", "C"], ["A", "C", "D"], ["C", "E"]]

## Signature

```java
public List<List<String>> resolvePrivileges(int n, List<List<Integer>> grants, List<List<String>> allowedList, List<List<String>> disallowedList)
```

## Test cases

**Case 1**

```
Input:    n = 3
Input:    grants = [[0, 1], [1, 2]]
Input:    allowedList = [["B"], ["A"], []]
Input:    disallowedList = [[], [], ["B"]]
Expected: [["B"], ["A", "B"], ["A"]]
```

**Case 2**

```
Input:    n = 3
Input:    grants = [[0, 1], [0, 2]]
Input:    allowedList = [["B"], ["A"], []]
Input:    disallowedList = [[], [], ["B"]]
Expected: [["B"], ["A", "B"], []]
```

**Case 3**

```
Input:    n = 4
Input:    grants = [[0, 1], [1, 2], [1, 3]]
Input:    allowedList = [["A", "B"], ["C"], ["D"], ["E"]]
Input:    disallowedList = [[], ["B"], [], ["A"]]
Expected: [["A", "B"], ["A", "C"], ["A", "C", "D"], ["C", "E"]]
```

**Case 4**

```
Input:    n = 5
Input:    grants = [[0, 1], [0, 2], [1, 3], [2, 4]]
Input:    allowedList = [["A", "B", "C"], ["D"], ["E"], ["F"], []]
Input:    disallowedList = [[], ["B"], ["C"], ["A", "E"], ["D"]]
Expected: [["A", "B", "C"], ["A", "C", "D"], ["A", "B", "E"], ["C", "D", "F"], ["A", "B", "E"]]
```

**Case 5**

```
Input:    n = 6
Input:    grants = [[0, 1], [0, 2], [1, 3], [2, 4], [4, 5]]
Input:    allowedList = [["A", "B"], [], [], ["C"], ["D"], []]
Input:    disallowedList = [[], ["A"], [], [], [], ["B"]]
Expected: [["A", "B"], ["B"], ["A", "B"], ["B", "C"], ["A", "B", "D"], ["A", "D"]]
```
