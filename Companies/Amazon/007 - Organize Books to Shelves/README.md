# Organize Books to Shelves

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/677de4ed052a260e01657069/practice?questionId=677de8b2052a260e0165706a |

## Problem

A head librarian is implementing a new system to organize incoming book shipments onto shelves. There are `numShelves` shelves numbered from `0` to `numShelves - 1`, and initially, every shelf is empty (0 books).

The library receives a batch of books to be shelved one by one. For the `$$i^{\text{th}}$$` book in the sequence, there is a restriction `limit[i]`. This book must be placed on the shelf with the **minimum number of books** currently on it, considering only the shelves from index `0` to `limit[i] - 1`.

If there are multiple shelves within that range having the same minimum number of books, the librarian chooses the shelf with the **smallest index**.

Given `numShelves` and the array `limit`, find the shelf index assigned to every book in the shipment.

> **Input:** numShelves = 5, limit = [3, 2, 3, 2, 4]
> **Output:** [0, 1, 2, 0, 3]
> **Explanation:**
> | Book Limit | Shelf Counts (Current) | Assigned To | Remarks |
> | --- | --- | --- | --- |
> | **3** | [0, 0, 0, 0, 0] | 0 | Look at shelves 0 to 2. All have 0 books. Tie-break: choose the lowest index 0. |
> | **2** | [1, 0, 0, 0, 0] | 1 | Look at shelves 0 to 1. Shelf 1 has 0 books (min). Shelf 0 has 1. Choose 1. |
> | **3** | [1, 1, 0, 0, 0] | 2 | Look at shelves 0 to 2. Shelf 2 has 0 books. Choose 2. |
> | **2** | [1, 1, 1, 0, 0] | 0 | Look at shelves 0 to 1. Both have 1 book. Tie-break: choose the lowest index 0. |
> | **4** | [2, 1, 1, 0, 0] | 3 | Look at shelves 0 to 3. Shelf 3 has 0 books. Choose 3. |

**Example 2**

> **Input:** numShelves = 3, limit = [2, 1, 3, 2, 2]
> **Output:** [0, 0, 1, 1, 0]

**Example 3**

> **Input:** numShelves = 5, limit = [4, 3, 5, 1, 4, 5]
> **Output:** [0, 1, 2, 0, 3, 4]

**Constraints:**
- 1 ≤ `numShelves` ≤ `$$10^5$$`
- 1 ≤ `limit.length` ≤ `$$10^5$$`
- 1 ≤ `limit[i]` ≤ `numShelves`

## Signature

```java
public int[] assignShelves(int numServers, int[] requests)
```

## Test cases

**Case 1**

```
Input:    numServers = 4
Input:    requests = [3, 2, 3, 2, 4]
Expected: [0, 1, 2, 0, 3]
```

**Case 2**

```
Input:    numServers = 3
Input:    requests = [2, 1, 3, 2, 2]
Expected: [0, 0, 1, 1, 0]
```

**Case 3**

```
Input:    numServers = 5
Input:    requests = [4, 3, 5, 1, 4, 5]
Expected: [0, 1, 2, 0, 3, 4]
```

**Case 4**

```
Input:    numServers = 6
Input:    requests = [3, 6, 2, 5, 4, 3, 6]
Expected: [0, 1, 0, 2, 3, 1, 4]
```

**Case 5**

```
Input:    numServers = 4
Input:    requests = [2, 2, 2, 2, 2, 2]
Expected: [0, 1, 0, 1, 0, 1]
```
