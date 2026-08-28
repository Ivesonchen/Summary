# Nested Set Equality

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | HARD |
| Topics | RECURSION, SORTING |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/680982d9cbb5948f87732b45/practice?questionId=680984a8cbb5948f87732b46 |

## Problem

Given two nested sets represented as lists, determine whether they are equal regardless of element order at any level. Each element of the list is either:

- An atomic string, or  
- Another nested list following the same rules recursively.

Two nested sets are **equal** if they contain exactly the same atomic strings and nested subsets, with identical nesting structure, ignoring the ordering of elements within any list.

**Constraints:**
- The total number of atomic and nested elements across both inputs is up to 10⁴.
- Element order in any list does not affect equality.
- Duplicate elements, if present, must be matched appropriately.
- Both inputs may be empty.

**Example 1:**
> **Input:** nestedSet1 = ["a", ["b", ["c"], "d"]], nestedSet2 = [["d", "b", ["c"]], "a"] 
> **Output:** true
> **Explanation:** Both sets have one atomic element "a" and one nested subset. The nested subsets ["b", ["c"], "d"] and ["d", "b", ["c"]] can be reordered to match in normalized form. Since their normalized forms are identical, the sets are considered equal.

**Example 2:**
> **Input:** nestedSet1 = ["a", ["b", ["c"]]], nestedSet2 = ["a", ["b", "c"]] 
**Output:** false

**Example 3:**
> **Input:** nestedSet1 = [],  nestedSet2 = []
**Output:** true

## Test cases

**Case 1**

```
Input:    arg0 = ["a", "[b,[c],d]"]
Input:    arg1 = ["[d,b,[c]]", "a"]
Expected: true
```

**Case 2**

```
Input:    arg0 = ["a", "[b,[c]]"]
Input:    arg1 = ["a", "[b,c]"]
Expected: false
```

**Case 3**

```
Input:    arg0 = []
Input:    arg1 = []
Expected: true
```

**Case 4**

```
Input:    arg0 = ["x", "x", "[y,z,z]", "[[a]]"]
Input:    arg1 = ["[[a]]", "x", "[z,y,z]", "x"]
Expected: true
```

**Case 5**

```
Input:    arg0 = ["a", "[b,c]", "d"]
Input:    arg1 = ["a", "[b,x]", "d"]
Expected: false
```
