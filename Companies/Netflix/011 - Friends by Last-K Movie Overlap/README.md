# Friends by Last-K Movie Overlap

| Field | Value |
| --- | --- |
| Company | Netflix |
| Difficulty | MEDIUM |
| Topics | SLIDING_WINDOW |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/netflix/coding-questions/68e2c587dab409e303d92946/practice?questionId=68e2c59adab409e303d92947 |

## Problem

A video-streaming platform keeps every customer's complete viewing history in chronological order.
You receive:
- `customerIds` – a list of **distinct** customer IDs,
- `movies` – a list where `movies[i]` is the watch list of `customerIds[i]`,
- `k` – an integer representing the length of the suffix to consider for matching.

A **group of customers** is formed if all of them share the same set of last `k` movies (order does not matter). Customers belonging to the same group are considered friends.

Return all groups of customer IDs where the size of each group is at least 2 in any order. Each group should appear once. 

**Constraints:**
- 2 ≤ `customerIds.length = movies.length` ≤ 1000
- For every `i`, 1 ≤ `movies[i].length` ≤ 1000
- 1 ≤ `k` ≤`movies[i].length`

**Example 1:**
> **Input:** customerIds = ["A", "B", "C"], movies = [["M1", "M2", "M3"], ["M0", "M2", "M3"], ["M2", "M3"]], k = 2
**Output:** [["A", "B", "C"]]
**Explanation:** All three customers share the same last two movies ["M2", "M3"].

**Example 2:**
>**Input:** customerIds = ["A", "B"], movies = [["M1", "M2", "M3"], ["M2", "M3", "M4"]], k = 3
**Output:** []

**Example 3:**
> **Input:** customerIds = ["Alice", "Bob", "Charlie", "David"], movies = [["M1", "M2", "M3", "M4", "M5"], ["M2", "M3", "M4", "M5"], ["M0", "M3", "M4", "M5"], ["M3", "M4", "M5"]], k = 3
**Output:** [["Alice", "Bob", "Charlie", "David"]]

## Signature

```java
public List<List<String>> findFriends(List<String> customerIds, List<List<String>> movies, int k)
```

## Test cases

**Case 1**

```
Input:    customerIds = ["A", "B", "C"]
Input:    movies = [["M1", "M2", "M3"], ["M0", "M2", "M3"], ["M2", "M3"]]
Input:    k = 2
Expected: [["A", "B", "C"]]
```

**Case 2**

```
Input:    customerIds = ["A", "B"]
Input:    movies = [["M1", "M2", "M3"], ["M2", "M3", "M4"]]
Input:    k = 3
Expected: []
```

**Case 3**

```
Input:    customerIds = ["Alice", "Bob", "Charlie", "David"]
Input:    movies = [["M1", "M2", "M3", "M4", "M5"], ["M2", "M3", "M4", "M5"], ["M0", "M3", "M4", "M5"], ["M3", "M4", "M5"]]
Input:    k = 3
Expected: [["Alice", "Bob", "Charlie", "David"]]
```

**Case 4**

```
Input:    customerIds = ["A", "B", "C", "D"]
Input:    movies = [["X", "Y", "Z"], ["Y", "Z"], ["P", "Q", "R"], ["Q", "R"]]
Input:    k = 2
Expected: [["A", "B"], ["C", "D"]]
```

**Case 5**

```
Input:    customerIds = ["Tom", "Jerry", "Spike", "Tyke", "Butch"]
Input:    movies = [["A", "B", "C"], ["X", "B", "C"], ["Y", "C", "B"], ["Q", "W", "E"], ["W", "E"]]
Input:    k = 2
Expected: [["Tom", "Jerry", "Spike"], ["Tyke", "Butch"]]
```

**Case 6**

```
Input:    customerIds = ["X", "Y", "Z"]
Input:    movies = [["M1", "M2"], ["M3", "M4"], ["M5", "M6"]]
Input:    k = 2
Expected: []
```
