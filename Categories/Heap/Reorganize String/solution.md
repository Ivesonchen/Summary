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

## 推荐算法

**用大根堆优先安排剩余次数最多的字符，暂时移走刚用过的字符**

出现 f 次的字符至少需要 f − 1 个其他字符把它们隔开。若最高频次超过 ⌈n ÷ 2⌉，就没有解。否则每轮先选剩余次数最多的可用字符，再把上一轮用过的字符放回堆，这样相邻两次选择不会相同。

共有 n 个字符、u 种不同字符。时间平均 O(n log(u + 1))，堆和计数表占 O(u) 空间，构造并返回结果另需 O(n) 空间。

## 伪代码

```text
按 Unicode 码点统计字符个数 n 和各字符频次
若某个频次大于 ⌈n ÷ 2⌉，返回空串
把每种字符放入按剩余次数排序的大根堆，暂存位置初始为空
只要堆不空：
	取出堆顶字符，追加到结果并扣减一次
	若暂存的上一个字符仍有剩余，把它放回堆
	暂存本轮取出的字符，下一轮选完后才能放回
返回拼好的字符串
```

## Solution

```java
import java.util.*;

class Solution {
	public String reorganizeString(String s) {
		Map<Integer, Integer> remaining = new HashMap<>();
		int n = 0;
		for (int i = 0; i < s.length();) {
			int ch = s.codePointAt(i);
			remaining.merge(ch, 1, Integer::sum);
			i += Character.charCount(ch);
			n++;
		}
		Comparator<Integer> byCount = Comparator.comparingInt(remaining::get);
		PriorityQueue<Integer> available = new PriorityQueue<>(byCount.reversed());
		for (int ch : remaining.keySet()) {
			if (remaining.get(ch) > (n + 1L) / 2) return "";
			available.offer(ch);
		}

		StringBuilder result = new StringBuilder();
		int previous = -1;
		while (!available.isEmpty()) {
			int ch = available.remove();
			result.appendCodePoint(ch);
			remaining.put(ch, remaining.get(ch) - 1);
			if (previous >= 0 && remaining.get(previous) > 0) available.offer(previous);
			previous = ch;
		}
		return result.toString();
	}
}
```

## 原有笔记与解法

### 原始笔记

思路：贪心 + 最大堆。每次取出剩余次数最多的字符放到结果里， 并把上一次用过的字符（如果还有剩）放回堆中 —— 延迟一轮再让它参与竞争， 就保证了相邻两个字符不会相同。 若某个字符的出现次数超过 (n + 1) / 2，无论怎么排都会挨在一起，直接返回 ""。

Time  O(n log 26) = O(n) - the heap holds at most 26 entries. Space O(1) besides the output.

### 原始代码（仅供对照）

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
