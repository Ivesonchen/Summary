# Range Iterator

| Field | Value |
| --- | --- |
| Company | Coinbase |
| Difficulty | EASY |
| Topics | ARRAY |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/coinbase/coding-questions/678d75bafa7ce9616e190fb4/practice?questionId=678d7c57fa7ce9616e190fb5 |

## Problem

Design a range iterator that generates a sequence of integers starting from a given `start` value (inclusive) and ending at an `end` value (exclusive), incrementing or decrementing by a specified `step`. The iterator should work for both positive and negative step values:
- For positive steps, it increments from `start` toward `end`.
- For negative steps, it decrements from `start` toward `end`.

Implement the `RangeIterator` class:
- `RangeIterator(int start, int stop, int step)`: Initializes the iterator with a start (inclusive), stop (exclusive), and a step value.
- `boolean hasNext()`: Returns `true` if there are more elements remaining in the sequence to iterate over.
- `int next()`: Returns the next integer in the sequence.

The iteration should stop once the sequence exceeds or falls below the `end` value, depending on the direction of the step.

**Constraints:**
- `step` cannot be zero.
- All input values are integers.

**Example 1:**
> **Input:** start = 0, stop = 10, step = 2
> **Output:** [0, 2, 4, 6, 8]
> **Explanation:** By calling `next()` repeatedly until `hasNext()` returns false, the order of elements returned by next should be: [0, 2, 4, 6, 8]

**Example 2:**
> **Input:** start = 10, stop = 0, step = -2
> **Output:** [10, 8, 6, 4, 2]

**Example 3:**
> **Input:** start = 5, stop = 2, step = 1
> **Output:** []
