# Simulate a Deterministic Finite Automaton

| Field | Value |
| --- | --- |
| Company | Point72 |
| Difficulty | EASY |
| Topics | STRING, SIMULATION |
| Interview stage | OA |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/point72/coding-questions/6a4e6cc4665efda9311f4d81/practice?questionId=6a4e6cd2665efda9311f4d82 |

## Problem

You are given a string `input` consisting only of `'a'` and `'b'`. Simulate the [deterministic finite automaton (DFA)](https://en.wikipedia.org/wiki/Deterministic_finite_automaton) below by processing the characters from left to right. Return `true` if the automaton ends in the accepting state after all characters have been processed. Otherwise, return `false`.

The figure provides a visual reference, while the transition table defines the DFA behavior precisely.

<img src="https://assets.hack2hire.com/post/6a4e6cc4665efda9311f4d81/3022bb5c-f56b-4309-ae38-a52520b32687_20260708.webp" alt="" height="200" />

The automaton starts in state `1`, and state `3` is the only accepting state.

| Current State | `'a'` | `'b'` |
|---|---:|---:|
| 1 | 1 | 2 |
| 2 | 2 | 3 |
| 3 | 3 | 1 |

**Constraints:**

- 0 ≤ `input.length()` ≤ 10<sup>4</sup>
- Each character of `input` is either `'a'` or `'b'`.

**Example 1:**
> **Input:** input = "abab"
> **Output:** true
> **Explanation:** Trace the DFA state for each character: state 1 →(a)→ 1 →(b)→ 2 →(a)→ 2 →(b)→ 3. The automaton ends in state 3, which is the accepting state.

**Example 2:**
> **Input:** input = "ab"
> **Output:** false

**Example 3:**
> **Input:** input = "aabbaa"
> **Output:** true

## 推荐算法

**保留当前状态，只有读到 b 才循环前进一步**

转移表里每个状态读到 a 都留在原处，读到 b 则依次从 1 到 2、从 2 到 3、从 3 回到 1。因此只需记录一个状态，必须读完整个输入再判断，途中到达状态 3 还不能提前接受。

设输入长 n。时间 O(n)，状态本身占空间 O(1)，Java 用 toCharArray 复制字符，因此实际额外空间 O(n)。

## 伪代码

```text
把当前状态设为初态 1
按从左到右的顺序逐个读取字符
    读到 a 就保持当前状态
    读到 b 就将状态改为当前状态除以 3 的余数加 1
读完后，仅在状态等于 3 时返回真，空串停在初态并返回假
```

## Solution

```java
import java.util.*;

class Solution {
    public boolean isAccepted(String input) {
        int state = 1;

        for (char c : input.toCharArray()) {
            if (c == 'b') {
                state = state % 3 + 1;
            }
        }

        return state == 3;
    }
}
```

## Signature

```java
public boolean isAccepted(String input)
```

## Test cases

**Case 1**

```
Input:    input = "abab"
Expected: true
```

**Case 2**

```
Input:    input = "ab"
Expected: false
```

**Case 3**

```
Input:    input = "aabbaa"
Expected: true
```

**Case 4**

```
Input:    input = "bbb"
Expected: false
```

**Case 5**

```
Input:    input = "aaaa"
Expected: false
```

**Case 6**

```
Input:    input = ""
Expected: false
```

**Case 7**

```
Input:    input = "bb"
Expected: true
```
