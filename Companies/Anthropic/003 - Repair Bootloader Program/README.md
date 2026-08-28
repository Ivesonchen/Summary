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
