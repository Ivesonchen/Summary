# Reorganize String

| Field | Value |
| --- | --- |
| Category | Heap |

## Problem

Given a string s, rearrange its characters so that no two adjacent characters are the same. Return any valid rearrangement, or "" if none exists.

```text
Example: s = "aab" -> "aba"
         s = "aaab" -> ""
```

思路：贪心 + 最大堆。每次取出剩余次数最多的字符放到结果里， 并把上一次用过的字符（如果还有剩）放回堆中 —— 延迟一轮再让它参与竞争， 就保证了相邻两个字符不会相同。 若某个字符的出现次数超过 (n + 1) / 2，无论怎么排都会挨在一起，直接返回 ""。

Time  O(n log 26) = O(n) - the heap holds at most 26 entries. Space O(1) besides the output.

## Solution

```java
public class Solution {
    public String reorganizeString(String s) {
        int[] letterCounts = new int[26];
        for (int i = 0; i < s.length(); i++) {
            letterCounts[s.charAt(i) - 'a']++;
        }

        for (int count : letterCounts) {
            if (count > (s.length() + 1) / 2) {
                return "";
            }
        }

        // Max-heap of {letterIndex, remainingCount} ordered by remaining count.
        PriorityQueue<int[]> maxHeapByCount =
                new PriorityQueue<>((left, right) -> right[1] - left[1]);
        for (int letter = 0; letter < 26; letter++) {
            if (letterCounts[letter] > 0) {
                maxHeapByCount.offer(new int[] { letter, letterCounts[letter] });
            }
        }

        StringBuilder resultBuilder = new StringBuilder();
        int[] previouslyUsed = null;

        while (!maxHeapByCount.isEmpty()) {
            int[] current = maxHeapByCount.poll();
            resultBuilder.append((char) ('a' + current[0]));
            current[1]--;

            // Hold the just-used letter back for one round so it can't repeat.
            if (previouslyUsed != null && previouslyUsed[1] > 0) {
                maxHeapByCount.offer(previouslyUsed);
            }
            previouslyUsed = current;
        }

        return resultBuilder.toString();
    }
}
```
