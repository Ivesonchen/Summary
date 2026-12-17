# Segment Sequence Reconstruction

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | HARD |
| Topics | GRAPH |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6a4809beca956256d786d254/practice?questionId=6a4809cfca956256d786d255 |

## Problem

A data pipeline reconstructs a long string from ordered segments. You are given an array `segments` where each element is an array of three strings `[startId, endId, payload]`. The `startId` and `endId` mark the two endpoints of the segment, and `payload` is the string fragment it contributes.

The segments form a **single directed chain**: one segment's `endId` equals the next segment's `startId`. `startId` values are unique among all segment starts, and `endId` values are unique among all segment ends, but the same ID may appear as one segment's `endId` and another segment's `startId`.

Given the segments in any order, reconstruct the original string by concatenating the payloads in chain order.

**Constraints:**
- 1 ≤ `segments.length` ≤ `$$10^4$$`
- `startId`, `endId`, and `payload` are non-empty strings.

**Example 1:**
> **Input:** segments = [["AAA", "AAC", "AAAA"], ["AGG", "ACC", "GGGG"], ["AAC", "ACT", "TTTT"], ["ACT", "AGG", "CCCC"]]
> **Output:** "AAAATTTTCCCCGGGG"
> **Explanation:** Following the chain links in order: ("AAA","AAC","AAAA") → ("AAC","ACT","TTTT") → ("ACT","AGG","CCCC") → ("AGG","ACC","GGGG"). Concatenating the payloads: "AAAA" + "TTTT" + "CCCC" + "GGGG" = "AAAATTTTCCCCGGGG".

**Example 2:**
> **Input:** segments = [["n5", "n6", "F"], ["n4", "n5", "E"], ["n3", "n4", "D"], ["n2", "n3", "C"], ["n1", "n2", "B"], ["n0", "n1", "A"]]
> **Output:** "ABCDEF"

**Example 3:**
> **Input:** segments = [["id100", "id1000", "END"], ["id1", "id10", "START"], ["id10", "id100", "MID"]]
> **Output:** "STARTMIDEND"

## 推荐算法

**用起点索引和终点集合找链头，沿有向链拼接文本**

每段的起点只出现一次，因此知道一个起点就能唯一确定下一段。单条有向链只有第一个起点不曾是任何段的终点。找出这个编号之后，只需依次追踪终点，不必对编号按数字或字典序排序。

共 n 段，端点编号总长 I，正文总长 L。平均时间 O(n + I + L)，两张索引保存引用占 O(n) 空间，拼接结果占 O(L) 空间。

## 伪代码

```text
为每段建立起点到完整片段的映射，同时收集所有终点编号
再看一遍各段起点，找到不在终点集合中的唯一链头
以链头为当前编号，准备空字符串缓冲区
只要还能按当前编号查到片段
    将该段的正文追加到缓冲区，再把当前编号改为该段的终点
没有后继时，返回拼接好的字符串
```

## Solution

```java
import java.util.*;

class Solution {
    public String reconstructString(List<List<String>> segments) {
        Map<String, List<String>> startMap = new HashMap<>();
        Set<String> allEndIds = new HashSet<>();

        for (List<String> seg : segments) {
            startMap.put(seg.get(0), seg);
            allEndIds.add(seg.get(1));
        }

        // Find the head
        String head = null;
        for (List<String> seg : segments) {
            if (!allEndIds.contains(seg.get(0))) {
                head = seg.get(0);
                break;
            }
        }

        // Walk the chain collecting payloads
        StringBuilder result = new StringBuilder();
        String curr = head;
        while (startMap.containsKey(curr)) {
            List<String> seg = startMap.get(curr);
            result.append(seg.get(2));
            curr = seg.get(1);
        }

        return result.toString();
    }
}
```

## Signature

```java
public String reconstructString(List<List<String>> segments)
```

## Test cases

**Case 1**

```
Input:    segments = [["AAA", "AAC", "AAAA"], ["AGG", "ACC", "GGGG"], ["AAC", "ACT", "TTTT"], ["ACT", "AGG", "CCCC"]]
Expected: "AAAATTTTCCCCGGGG"
```

**Case 2**

```
Input:    segments = [["n5", "n6", "F"], ["n4", "n5", "E"], ["n3", "n4", "D"], ["n2", "n3", "C"], ["n1", "n2", "B"], ["n0", "n1", "A"]]
Expected: "ABCDEF"
```

**Case 3**

```
Input:    segments = [["id100", "id1000", "END"], ["id1", "id10", "START"], ["id10", "id100", "MID"]]
Expected: "STARTMIDEND"
```

**Case 4**

```
Input:    segments = [["alpha", "beta", "GA"], ["beta", "gamma", "GC"], ["gamma", "delta", "GT"]]
Expected: "GAGCGT"
```

**Case 5**

```
Input:    segments = [["seg3", "seg4", "GCGC"], ["seg1", "seg2", "ATAT"], ["seg4", "seg5", "TATA"], ["seg2", "seg3", "CGCG"], ["seg5", "seg6", "GTGT"]]
Expected: "ATATCGCGGCGCTATAGTGT"
```

**Case 6**

```
Input:    segments = [["start", "end", "GCATGC"]]
Expected: "GCATGC"
```
