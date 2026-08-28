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
