# Partition Labels

| Field | Value |
| --- | --- |
| Category | String |

## Problem

You are given a string s. Partition it into as many parts as possible so that each letter appears in at most one part. Return a list of the part sizes.

```text
Example: s = "ababcbacadefegdehijhklij" -> [9,7,8]
```

思路：贪心 + 扫描线。 先记录每个字母最后一次出现的下标 lastIndexOf。 再扫一遍字符串，维护当前段必须延伸到的最远边界 segmentEnd =

```text
max(segmentEnd, lastIndexOf[当前字符])。
```

当下标走到 segmentEnd 时，说明这一段内出现过的所有字母都已经用完， 可以在这里切一刀，并开始新的一段。

Time  O(n) - two linear passes. Space O(1) - 26 slots for the last-index table.

## Solution

```java
public class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] lastIndexOf = new int[26];
        for (int i = 0; i < s.length(); i++) {
            lastIndexOf[s.charAt(i) - 'a'] = i;
        }

        List<Integer> partitionSizes = new ArrayList<>();
        int segmentStart = 0;
        int segmentEnd = 0;

        for (int i = 0; i < s.length(); i++) {
            segmentEnd = Math.max(segmentEnd, lastIndexOf[s.charAt(i) - 'a']);
            if (i == segmentEnd) {
                partitionSizes.add(segmentEnd - segmentStart + 1);
                segmentStart = i + 1;
            }
        }

        return partitionSizes;
    }
}
```
