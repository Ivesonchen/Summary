# Build Longest Palindrome

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | HARD |
| Topics | STRING |
| Interview stage | SCREENING, ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67cf327d8f73eb6319edd22f/practice?questionId=67cf33498f73eb6319edd230 |

## Problem

Given an array of strings, determine the length of the **longest possible palindrome** that can be constructed by concatenating some or all of these strings **in any order**.

A palindrome is a sequence that reads the same forward and backward. Each string may be used **at most once** in the palindrome, and only as many times as it appears in the array.

**Constraints:**
- 1 <= `words.length` <= `$$10^4$$ `
- 1 <= `words[i].length` <= 100
- Each string in `words` consists of only lowercase English letters.

**Example 1:**
> **Input:** ["abc", "cba", "aaa", "aba"]
> **Output:** 9
> **Explanation:** The longest possible palindrome is "abc" + "aba" + "cba" = "abcabacba" or "abc" + "aaa" + "cba" = "abcaaacba", which all have a length of 9.

**Example 2:**
> **Input:** ["ab", "ba", "abc", "cba", "xy", "yx"]
> **Output:** 14

**Example 3:**
> **Input:** ["aa", "bb", "cc", "dd", "ee"]
> **Output:** 2

## 推荐算法

**等长词按反串配对，异长词从回文两端向内搜索**

词长相等时，两端的词边界对齐，除中心外每个词都要有反串。词长不同时，a 和 ba 也能拼成 aba。此时只向较短的一侧补词，若从外往里已有字符不符，再补多少词也无法修复。两侧抵消后，剩余部分本身是回文就可以停下。

设 n 为词数，L 为最大词长，d 为不同词数。等长时平均时间 O(nL)，异长时最坏时间 O(n! · dL)，空间 O(nL)。异长的精确搜索不能保证处理一万词的最坏输入。

## 伪代码

```text
统计每个词的可用次数和所有词的总长
若词长相同，每对互逆的不同词按较少的次数配对，只计算一次
    自身回文的词两两配对，若仍有剩余，至多再用一个作中心，返回总长度
否则准备正序词和反序词，从两侧都为空的状态开始，用栈回溯
    两侧一样长就补左侧，否则补短侧，左侧正读，右侧反读
    依次试用还有余量的词，从外向内与另一侧未配对的字符比较
        若重叠处不一致，跳过这个词；否则抵消重叠部分，记下哪一侧还有余串
        若余串是回文，用已选词的总长更新答案；用满全部字符就直接返回
        扣掉这个词的一次用量，进入下一层；该层试完后退栈并恢复用量
返回找到的最大长度，无法拼出非空回文时返回 0
```

## Solution

```java
import java.util.*;

public class Solution {
    public int longestPalindromeLength(String[] words) {
        Map<String, Integer> counts = new LinkedHashMap<>();
        int total = 0;
        boolean uniform = true;
        for (String word : words) {
            counts.merge(word, 1, Integer::sum);
            total += word.length();
            uniform &= word.length() == words[0].length();
        }
        if (uniform) return pairedLength(counts);

        String[] left = counts.keySet().toArray(String[]::new);
        String[] right = new String[left.length];
        int[] available = new int[left.length];
        for (int i = 0; i < left.length; i++) {
            right[i] = reverse(left[i]);
            available[i] = counts.get(left[i]);
        }

        Deque<Frame> stack = new ArrayDeque<>();
        stack.push(new Frame(-1, 0, "", false));
        int best = 0;
        while (!stack.isEmpty()) {
            Frame f = stack.peek();
            if (f.next == left.length) {
                stack.pop();
                if (f.used >= 0) available[f.used]++;
                continue;
            }
            int i = f.next++;
            if (available[i] == 0) continue;
            boolean addRight = !f.rest.isEmpty() && f.leftLonger;
            String word = addRight ? right[i] : left[i];
            int common = Math.min(f.rest.length(), word.length());
            if (!word.regionMatches(0, f.rest, 0, common)) continue;

            boolean wordLonger = word.length() > common;
            String rest = (wordLonger ? word : f.rest).substring(common);
            boolean leftLonger = wordLonger ? !addRight : f.leftLonger;
            int length = f.length + word.length();
            if (length > best && rest.equals(reverse(rest))) best = length;
            if (best == total) return best;
            available[i]--;
            stack.push(new Frame(i, length, rest, leftLonger));
        }
        return best;
    }

    private static class Frame {
        final int used, length;
        final String rest;
        final boolean leftLonger;
        int next;

        Frame(int used, int length, String rest, boolean leftLonger) {
            this.used = used;
            this.length = length;
            this.rest = rest;
            this.leftLonger = leftLonger;
        }
    }

    private int pairedLength(Map<String, Integer> counts) {
        int length = 0, center = 0;
        for (var entry : counts.entrySet()) {
            String word = entry.getKey(), mirror = reverse(word);
            int copies = entry.getValue();
            if (word.equals(mirror)) {
                length += 2 * (copies / 2) * word.length();
                if (copies % 2 == 1) center = word.length();
            } else if (word.compareTo(mirror) < 0) {
                length += 2 * Math.min(copies, counts.getOrDefault(mirror, 0)) * word.length();
            }
        }
        return length + center;
    }

    private String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }
}
```

## Signature

```java
public int longestPalindromeLength(String[] words)
```

## Test cases

**Case 1**

```
Input:    words = ["abc", "cba", "aaa", "aba"]
Expected: 9
```

**Case 2**

```
Input:    words = ["ab", "ba", "abc", "cba", "xy", "yx"]
Expected: 14
```

**Case 3**

```
Input:    words = ["aa", "bb", "cc", "dd", "ee"]
Expected: 2
```

**Case 4**

```
Input:    words = ["abc", "def", "ghi"]
Expected: 0
```

**Case 5**

```
Input:    words = ["a", "aa", "aaa", "aaaa"]
Expected: 10
```

**Case 6**

```
Input:    words = ["xyza", "aa", "zyx", "bb", "bba"]
Expected: 14
```

**Case 7**

```
Input:    words = ["xyza", "aa", "zyx"]
Expected: 9
```

**Case 8**

```
Input:    words = ["xyzc", "aa", "zyx"]
Expected: 7
```
