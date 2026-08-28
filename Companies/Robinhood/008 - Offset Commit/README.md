# Offset Commit

| Field | Value |
| --- | --- |
| Company | Robinhood |
| Difficulty | EASY |
| Topics | GREEDY |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/robinhood/coding-questions/67eb15404c9bb801bfd0ef6e/practice?questionId=67eb157b4c9bb801bfd0ef6f |

## Problem

You are given an ordered stream of messages where each message is identified by a unique, non-negative offset starting at 0. In a multi-threaded environment, the messages may be processed out of order. However, when committing (acknowledging) a message, the system requires that all messages with lower offsets have already been processed. Below is a detailed description of the commit rules:

- **Commit Definition:** Committing an offset `$$x$$` means that all messages with offsets from 0 up to and including `$$x$$` are acknowledged.
- **Eligibility:** Offset 0 can always be committed because it is the first message. Any offset `$$x$$` can only be committed if every offset less than `$$x$$` has already been processed (or is ready to be committed).
- **No Commit:** If the continuous block of processed messages from offset 0 is incomplete, output `-1` for that processing step.

Given a list `offsets` that indicates the order in which messages are processed, determine and return the result sequence of commit events. If an offset is eligible for commit, output the highest offset in the continuous block. Otherwise, output `-1`.

**Constraints:**
- The stream always starts at offset 0, and no offsets are pre-committed.
- Each offset is a unique, non-negative integer.

**Example 1:**
> **Input:** offsets = [2, 0, 1] 
> **Output:** [-1, 0, 2] 
> **Explanation:** 
> - Process offset 2: Cannot commit because offsets 0 and 1 are missing, so record -1.  
> - Process offset 0: Commit offset 0 since it is the first message.  
> - Process offset 1: Now the contiguous blocks 0, 1, and 2 are complete, so commit offset 2.

**Example 2:**
> **Input:** offsets = [0, 1, 2] 
> **Output:** [0, 1, 2]

**Example 3:**
> **Input:** offsets = [2, 1, 0, 5, 4] 
> **Output:** [-1, -1, 2, -1, -1]

## Signature

```java
public List<Integer> commitOffset(List<Integer> offsets)
```

## Test cases

**Case 1**

```
Input:    offsets = [2, 0, 1]
Expected: [-1, 0, 2]
```

**Case 2**

```
Input:    offsets = [0, 1, 2]
Expected: [0, 1, 2]
```

**Case 3**

```
Input:    offsets = [2, 1, 0, 5, 4]
Expected: [-1, -1, 2, -1, -1]
```

**Case 4**

```
Input:    offsets = [0]
Expected: [0]
```

**Case 5**

```
Input:    offsets = [3, 1, 2, 0, 4]
Expected: [-1, -1, -1, 3, 4]
```
