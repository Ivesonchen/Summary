# Repair Bootloader Program

| Field | Value |
| --- | --- |
| Company | Anthropic |
| Difficulty | HARD |
| Topics | SIMULATION |
| Interview stage | ONSITE, SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/anthropic/coding-questions/6a373b2b6849fecc81442861/practice?questionId=6a373b356849fecc81442862 |

## Problem

A [bootloader](https://en.wikipedia.org/wiki/Bootloader) stores its program as an array of text instructions, and you need to find where the execution first starts repeating.

You are given `instructions`, where each entry has the form `"<operation> <value>"`. The operation is one of `"plus"`, `"next"`, or `"jump"`.

- `"plus x"` adds `x` to a global accumulator, then moves to the next instruction.
- `next x` leaves the accumulator unchanged and moves to the next instruction. The value `x` is preserved in the instruction format but is **ignored** and not used in this question.
- `"jump x"` leaves the accumulator unchanged, then moves to the instruction at the current index plus `x`.

The program starts with `pc = 0` and `accumulator = 0`, where `pc` is the current instruction index. The program terminates normally when `pc` becomes equal to the length of `instructions`.

The program enters a loop when it is about to execute an instruction that has already been executed. Return the **0-based** index of the first instruction that would be executed for the second time.

This index represents the instruction where the program begins repeating its execution. If the program terminates normally without repeating any instruction, return `-1`.

**Constraints:**
- 1 ≤ `instructions.length` ≤ `$$10^5$$`
- Each instruction uses one of the operations `"plus"`, `"next"`, or `"jump"`
- Each value is in the range [`$$-10^5$$`, `$$10^5$$`]
- During a valid execution, the program counter never becomes negative and never exceeds `instructions.length`

**Example 1:**
> **Input:** instructions = ["plus +1", "next +0", "plus +3", "jump -2", "plus +5"]
> **Output:** 1
> **Explanation:** The program counter follows the path 0 -> 1 -> 2 -> 3 -> 1. Instruction 1 is the first instruction that would be executed for the second time, so the answer is 1.

**Example 2:**
> **Input:** instructions = ["plus +5", "jump +2", "plus +100", "next +0", "plus -3", "jump -3", "plus +10"]
> **Output:** 3

**Example 3:**
> **Input:** instructions = ["plus +2", "next +0", "jump +2", "plus +99", "plus +4"]
> **Output:** -1

## 推荐算法

**跟踪程序计数器，在第二次执行前拦下重复位置**

下一条指令的位置只由当前位置和操作决定，累加器的值不会影响跳转。因此只要记住执行过哪些下标。首次到达已标记的位置时，返回的是即将重复的指令，而不是刚执行的跳转指令。

指令数 n，题内单条指令长度有固定上限。时间 O(n)，标记数组占空间 O(n)。

## 伪代码

```text
从下标 0 开始，把所有指令标记为未执行
只要还没走到下标 n，且当前位置没有执行过
    先标记当前位置，再读出操作和整数参数 x
    若是 jump，就把当前位置加上 x，包括 x 为 0 或负数的情况
    若是 plus 或 next，就前进到下一条
走到 n 返回 −1，否则返回当前已标记的下标
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int findLoopStart(String[] instructions) {
        boolean[] seen = new boolean[instructions.length];
        int index = 0;

        while (index < instructions.length && !seen[index]) {
            seen[index] = true;
            String[] parts = instructions[index].split(" ");
            String op = parts[0];
            int value = Integer.parseInt(parts[1]);

            if (op.equals("plus") || op.equals("next")) {
                index += 1;
            } else {
                index += value;
            }
        }

        if (index == instructions.length) {
            return -1;
        }

        return index;
    }
}
```

## Signature

```java
public int findLoopStart(String[] instructions)
```

## Test cases

**Case 1**

```
Input:    instructions = ["plus +1", "next +0", "plus +3", "jump -2", "plus +5"]
Expected: 1
```

**Case 2**

```
Input:    instructions = ["plus +5", "jump +2", "plus +100", "next +0", "plus -3", "jump -3", "plus +10"]
Expected: 3
```

**Case 3**

```
Input:    instructions = ["plus +2", "next +0", "jump +2", "plus +99", "plus +4"]
Expected: -1
```

**Case 4**

```
Input:    instructions = ["next +0", "plus +7", "jump +2", "plus +20", "jump -2", "plus +5", "jump -5"]
Expected: 2
```

**Case 5**

```
Input:    instructions = ["plus -8"]
Expected: -1
```

**Case 6**

```
Input:    instructions = ["jump +0"]
Expected: 0
```

**Case 7**

```
Input:    instructions = ["plus +4", "plus -1", "next +99", "plus +6"]
Expected: -1
```

**Case 8**

```
Input:    instructions = ["next +0", "jump +3", "plus +100", "plus +2", "jump -3", "plus +8"]
Expected: 1
```

**Case 9**

```
Input:    instructions = ["plus +10", "jump +2", "plus +20", "jump +2", "plus -5", "jump -4", "plus +7"]
Expected: 1
```

**Case 10**

```
Input:    instructions = ["plus +1", "plus +2", "jump +2", "plus +100", "next +0", "jump -3", "plus +9"]
Expected: 2
```
