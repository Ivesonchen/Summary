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

## 推荐算法

**用一个宽整数保存等差序列的下一项**

起点可取，终点不可取。正步长看当前值是否还小于终点，负步长则反过来。最后一次相加可能跨过 32 位整数边界，用 long 保存下一项，避免越界后绕回另一端继续输出。

初始化、hasNext 和 next 的时间均为 O(1)，生成 n 项的时间 O(n)，额外空间 O(1)。

## 伪代码

```text
若步长为零，抛出 IllegalArgumentException
记住终点和步长，把当前值设为起点，使用 64 位整数
判断还有没有下一项
    步长为正时要求当前值小于终点，为负时要求当前值大于终点
取下一项时，若条件不成立则抛出 IllegalStateException
    否则保存当前值，当前值加上步长，返回保存的整数
```

## Solution

```java
import java.util.Iterator;

class RangeIterator implements Iterator<Integer> {
    private long current;
    private final int stop, step;

    public RangeIterator(int start, int stop, int step) {
        if (step == 0) throw new IllegalArgumentException("Step cannot be zero.");
        this.current = start;
        this.stop = stop;
        this.step = step;
    }

    public boolean hasNext() {
        return step > 0 ? current < stop : current > stop;
    }

    public Integer next() {
        if (!hasNext()) throw new IllegalStateException("No more elements to iterate.");
        int value = (int) current;
        current += step;
        return value;
    }
}
```
