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

## 推荐算法

**维护已提交的连续前缀，暂存缺口之后的偏移量**

用 h 表示已提交了 0 到 h。无论后面处理完了多少消息，只要 h+1 还缺失就不能前进。一旦补上这个缺口，可以连同已经处理好的后续偏移量一起提交。因此只有前缀变长时才报告新的终点。

设有 n 条消息。每个偏移量至多入集合、出集合各一次，平均总时间 O(n)，等待集合和结果共占 O(n) 空间。

## 伪代码

```text
令 h 为 −1，等待集合为空
按实际处理顺序逐个接收偏移量，先放入等待集合
    若集合中没有 h+1，本步记录 −1，继续等待
    否则只要 h+1 在集合中，就取走它并让 h 前进 1
    连续段不能再延长时，本步只记录一次新的 h
按处理步骤的先后返回记录序列
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> commitOffset(List<Integer> offsets) {
        int highestCommitted = -1;
        Set<Integer> waiting = new HashSet<>();
        List<Integer> results = new ArrayList<>();

        for (int offset : offsets) {
            waiting.add(offset);
            // If the next expected offset is available, commit all contiguous offsets
            if (waiting.contains(highestCommitted + 1)) {
                while (waiting.contains(highestCommitted + 1)) {
                    waiting.remove(highestCommitted + 1);
                    highestCommitted++;
                }
                results.add(highestCommitted);
            } else {
                results.add(-1);
            }
        }
        return results;
    }
}
```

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
