# Iterator with Filter

| Field | Value |
| --- | --- |
| Company | Coinbase |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/coinbase/coding-questions/678dc014fa7ce9616e190fb6/practice?questionId=678dc780fa7ce9616e190fb7 |

## Problem

Design a custom iterator that filters elements from a provided list based on a specified filter function `$$F(n)$$`. The iterator should return only the elements that satisfy the filter condition (considered "valid") while preserving their original order. 

Note that the dataset may contain over a million elements, but the number of `next()` calls is relatively small, the implementation must be efficient and optimized for this use case.

Implement the `FilteringIterator` class:
- `FilteringIterator(List<Integer> arr, Predicate<Integer> filter)`:  Initializes the iterator with a list of integers and a filter function.
- `boolean hasNext()`: Returns `true` if there are additional **valid** elements remaining in the sequence to iterate over.
- `int next()`: Returns the next **valid** integer in the sequence.

**Constraints:**
- The list contains between 0 and 10<sup>5</sup> elements.
- Each element in the list is an integer within the range [-10<sup>9</sup>, 10<sup>9</sup>].
- The filter function can perform any valid integer-based condition.

**Example 1:**
> **Input:** nums = [1, 2, 3, 4, 5, 6, 7, 8], `$$F(n)$$` = n -> n % 2 == 0
**Output:** [2, 4, 6, 8]
**Explanation:** The filter function filters out even numbers from the array. By calling `next()` repeatedly until `hasNext()` returns false, the order of elements returned by next should be: [2, 4, 6, 8]

**Example 2:**
> **Input:** nums = [0, 3, 5, 7, 10, 12, 15], `$$F(n)$$` = n -> n > 5
> **Output:** [7, 10, 12, 15]

**Example 3:**
> **Input:** nums = [2, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13], filter = x -> isPrime(x)
> **Output:** [2, 5, 7, 11, 13]
