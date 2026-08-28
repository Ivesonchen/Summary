# Three-Color Map Coloring

| Field | Value |
| --- | --- |
| Company | Snowflake |
| Difficulty | MEDIUM |
| Topics | BACKTRACKING |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/snowflake/coding-questions/67ff0db9a19f45c95d40567d/practice?questionId=67ff11d2a19f45c95d40567f |

## Problem

Given a list of nodes `locations`, and a list of lists representing pairwise nodes `adjacencies`, determine whether it is possible to assign one of three colors ("red", "blue", "green") to each node such that no two adjacent nodes share the same color. Return `true` if such a coloring exists, otherwise return `false`.

**Constraints:**
- Each list in the `adjacencies` list represents a bidirectional edge.
- Assume no duplicate edges or self-loops are present.

**Example 1:**  
> **Input:** locations = ["A", "B", "C", "D"], adjacencies = [["A", "B"], ["A", "C"], ["B", "C"], ["C", "D"]]
> **Output:** true
> **Explanation:** 
> <img src="https://res.cloudinary.com/algro/image/upload/v1752537571/production/post/67ff0db9a19f45c95d40567d/j2ffc4ic5lybgjdrjlws.jpg" alt="" height="200" width="280" />
> A valid coloring exists—for example, assigning A = "red", B = "blue", C = "green", and D = "blue" ensures that every pair of adjacent nodes has different colors.

**Example 2:**
> **Input:** locations = ["A", "B", "C", "D"], adjacencies = [["A", "B"], ["A", "C"], ["A", "D"], ["B", "C"], ["B", "D"], ["C", "D"]]
> **Output:** false

**Example 3:**  
> **Input:** locations = ["A", "B", "C", "D", "E", "F"], adjacencies = [["A", "B"], ["A", "C"], ["B", "D"], ["B", "E"], ["C", "F"]]
> **Output:** true

## Signature

```java
public boolean threeColor(List<String> locations, List<List<String>> adjacencies)
```

## Test cases

**Case 1**

```
Input:    locations = ["A", "B", "C", "D"]
Input:    adjacencies = [["A", "B"], ["A", "C"], ["B", "C"], ["C", "D"]]
Expected: true
```

**Case 2**

```
Input:    locations = ["A", "B", "C", "D"]
Input:    adjacencies = [["A", "B"], ["A", "C"], ["A", "D"], ["B", "C"], ["B", "D"], ["C", "D"]]
Expected: false
```

**Case 3**

```
Input:    locations = ["A", "B", "C", "D", "E", "F"]
Input:    adjacencies = [["A", "B"], ["A", "C"], ["B", "D"], ["B", "E"], ["C", "F"]]
Expected: true
```

**Case 4**

```
Input:    locations = ["A", "B", "C", "D", "E"]
Input:    adjacencies = [["A", "B"], ["B", "C"], ["C", "D"], ["D", "E"], ["E", "A"]]
Expected: true
```

**Case 5**

```
Input:    locations = ["A", "B", "C", "D", "E"]
Input:    adjacencies = [["A", "B"], ["B", "C"], ["C", "D"]]
Expected: true
```

**Case 6**

```
Input:    locations = ["A", "B", "C", "D"]
Input:    adjacencies = [["A", "B"], ["C", "D"]]
Expected: true
```
