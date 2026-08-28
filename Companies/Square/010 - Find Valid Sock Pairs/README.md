# Find Valid Sock Pairs

| Field | Value |
| --- | --- |
| Company | Square |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, SORTING |
| Interview stage | ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/square/coding-questions/68dee3e64b499ddb216af5eb/practice?questionId=68dee4164b499ddb216af5ec |

## Problem

You are given three lists of equal length representing a collection of socks:

- `ids`: a list of **distinct** integers representing the unique identifier of each sock
- `colors`: a list of strings representing the color of each sock
- `feet`: a list of strings where each element is either `"left"` or `"right"`, indicating the foot the sock is designed for

Each sock can be paired with **at most one** other sock. A valid pair must satisfy the following rules:

- Both socks have the **same color**
- One sock is for the **left** foot and the other is for the **right** foot

Your task is to return a list of valid sock pairs. Each pair should be represented as a list of two sock IDs. You may return the pairs in any order.

**Constraints:**

- 1 ≤ `ids.length = colors.length = feet.length` ≤ 10⁵
- All values in `ids` are unique
- Each value in `feet` is either `"left"` or `"right"`

**Example 1:**

> **Input:** ids = [1, 2, 3, 4, 5], colors = ["black", "pink", "pink", "black", "blue"], feet = ["left", "right", "left", "right", "right"]
> **Output:** [[1, 4], [2, 3]] 
> **Explanation:** Sock 1 pairs with 4 (same color "black", opposite feet), and 2 pairs with 3 (same color "pink", opposite feet). Sock 5 remains unpaired.

**Example 2:**

> **Input:** ids = [1, 2, 3, 4], colors = ["red", "red", "blue", "blue"], feet = ["left", "right", "left", "right"] 
> **Output:** [[1, 2], [3, 4]]

**Example 3:**

> **Input:** ids = [], colors = [], feet = [] 
> **Output:** []

## Signature

```java
public List<List<Integer>> pairSocks(int[] ids, String[] colors, String[] feet)
```

## Test cases

**Case 1**

```
Input:    ids = [1, 2, 3, 4, 5]
Input:    colors = ["black", "pink", "pink", "black", "blue"]
Input:    feet = ["left", "right", "left", "right", "right"]
Expected: [[1, 4], [2, 3]]
```

**Case 2**

```
Input:    ids = [1, 2, 3, 4]
Input:    colors = ["red", "red", "blue", "blue"]
Input:    feet = ["left", "right", "left", "right"]
Expected: [[1, 2], [3, 4]]
```

**Case 3**

```
Input:    ids = []
Input:    colors = []
Input:    feet = []
Expected: []
```

**Case 4**

```
Input:    ids = [1]
Input:    colors = ["purple"]
Input:    feet = ["left"]
Expected: []
```

**Case 5**

```
Input:    ids = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
Input:    colors = ["red", "blue", "green", "red", "blue", "green", "yellow", "orange", "yellow", "orange"]
Input:    feet = ["left", "right", "left", "right", "left", "right", "left", "left", "right", "right"]
Expected: [[1, 4], [8, 10], [3, 6], [5, 2], [7, 9]]
```

**Case 6**

```
Input:    ids = [1, 2, 3, 4]
Input:    colors = ["red", "red", "blue", "blue"]
Input:    feet = ["left", "left", "left", "left"]
Expected: []
```
