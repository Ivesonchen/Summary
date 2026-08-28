# Design Lazy Array

| Field | Value |
| --- | --- |
| Company | Databricks |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/databricks/coding-questions/68539976d3dbd4fb8b026e9e/practice?questionId=68539b6bd3dbd4fb8b026e9f |

## Problem

Design a class `LazyArray` that supports **deferred mapping** operations on an integer array. The class should allow chaining multiple transformations via a `map` method, but defer their execution until an `indexOf` query is made. 

Specifically, implement `LazyArray` class:

* `LazyArray(int[] arr)` Initializes the class with a list of elements `arr`.
* `LazyArray map(Function fn)` returns a new `LazyArray` instance that accumulates `$$F(n)$$` into its transformation pipeline but without applying it immediately.
* `int indexOf(int target)` applies all accumulated functions to each original element and returns the zero-based index of the first transformed value equal to `target`. If no match is found, returns `-1`.

It is guaranteed that any valid query yields at most one matching index.

**Constraints:**

* 1 <= `arr.length` <= `$$10^5$$`
* Up to 10 chained `map` calls before any `indexOf` call.
* Each `map` function transforms exactly one element (no filtering or insertion).

**Example 1:**
> **Input:** arr = [10, 20, 30, 40, 50], `$$F(n)$$`= n -> n * 2, target = 40
> **Output:** 1
> **Explanation:** The pipeline contains one function n -> n * 2. Applying it to each element of the input array produces [20, 40, 60, 80, 100]. The first occurrence of 40 is at index 1.
> - `LazyArray array = new LazyArray([10, 20, 30, 40, 50]);`
> - `array.map(n -> n * 2).indexOf(40);` // Returns 1.

**Example 2:**
> **Input:** arr = [10, 20, 30, 40, 50], `$$F_1(n)$$` = n -> n * 2, `$$F_2(n)$$` = n -> n * 3, target = 240
> **Output:** 3
> **Explanation:** The pipeline contains two functions and the invocation chain as follows:
> - `LazyArray array = new LazyArray([10, 20, 30, 40, 50]);`
> - `array.map(n -> n * 2).map(n -> n * 3).indexOf(240);` // Returns 3.

**Example 3:**

> **Input:** arr = [1, 2, 3, 4, 5], `$$F(n)$$`= n -> n + 10, target = 100
> **Output:** -1
