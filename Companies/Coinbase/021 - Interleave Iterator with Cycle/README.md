# Interleave Iterator with Cycle

| Field | Value |
| --- | --- |
| Company | Coinbase |
| Difficulty | MEDIUM |
| Topics | ARRAY, QUEUE |
| Interview stage | ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/coinbase/coding-questions/678d52d48c349080cddc5f5f/practice?questionId=678d6982fa7ce9616e190fb3 |

## Problem

*(This question is a variation of the LeetCode question [281. Zigzag Iterator](https://leetcode.com/problems/zigzag-iterator/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Create an interleaving iterator for a list of integer arrays, which alternates between arrays in a [round-robin](https://en.wikipedia.org/wiki/Round-robin_scheduling) manner. The behavior of the iterator depends on a boolean flag indicating whether it should cycle through the arrays:

- **Non-cycled behavior**: The iterator returns elements in an interleaved order until all elements from all arrays are exhausted.
- **Cycled behavior**: After exhausting all elements, the iterator restarts from the beginning, ensuring that `hasNext()` always returns `true`.

Implement the `InterleaveIterator` class:
- `InterleaveIterator(int[][] arr, boolean isCycled)` Initializes the iterator with a 2D integer array and a flag to determine whether the iterator cycles.
- `boolean hasNext()` Returns `true` if there are elements remaining in the non-cycled mode or always returns `true` in the cycled mode.
- `int next()` Retrieves the next element from the iterator in the interleaved order. In the cycled mode, it continues to loop through the arrays indefinitely.

**Constraints:**
- 1 <= number of sub-arrays <= `$$10^5$$`
- The sum of lengths across all sub-arrays <= `$$10^5$$`
- Each element fits within a 32-bit integer

**Example 1:**
> **Input:** arr = [[1, 2], [3], [4]], isCycled = true, next() called 10 times
> **Output:** [1, 3, 4, 2, 1, 3, 4, 2, 1, 3]
> **Explanation:** By calling `next()` 10 times repeatedly, the order of elements returned by next should be [1, 3, 4, 2, 1, 3, 4, 2, 1, 3]. Here's the breakdown of all steps:
> - `iterator.next();` // Return 1, the first element from the first array, remains: [[2], [3], [4]]
> - `iterator.next();` // Return 3, the first element from the second array, remains: [[2], [], [4]]
> - `iterator.next();` // Return 4, the first element from the third array, remains: [[2], [], []]
> - `iterator.next();` // Return 2, the only element from the first array, remains: [[], [], []]
> - `iterator.next();` // Return 1, since cycling is enabled, restarts iteration and returns the first element from the first array again, remains: [[2], [3], [4]]]
> - `iterator.next();` // Return 3.
> - `iterator.next();` // Return 4.
> - `iterator.next();` // Return 2.
> - `iterator.next();` // Return 1. Restarts the iteration again.
> - `iterator.next();` // Return 3.

**Example 2:**
> **Input:** arr = [[1, 2], [3, 4], [5, 6]], isCycled = false, next() repeatedly until hasNext() returns false
> **Output:** [1, 3, 5, 2, 4, 6]

**Example 3:**
> **Input:** arr = [[1, 2], [3], [4, 5, 6, 7]], isCycled = true, next() called 12 times
> **Output:** [1, 3, 4, 2, 5, 6, 7, 1, 3, 4, 2, 5]
