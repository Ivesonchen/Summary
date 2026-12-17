# Longest Substring with At Most Two Distinct Characters

| Field | Value |
| --- | --- |
| Category | Sliding window |
| Group | 3 - Hard |

## Problem

Given a string s , find the length of the longest substring t that contains at most 2 distinct characters. Example 1: Input: "eceba" Output: 3 Explanation: t is "ece" which its length is 3. Example 2: Input: "ccaabbb" Output: 5 Explanation: t is "aabbb" which its length is 5.

## 推荐算法

**遇到第三种字符时，只保留末尾的同字符段**

窗口至多含两种字符。新字符若是第三种，旧窗口中能与它相连的最长部分就是末尾那段相同字符。再往左一步便会包含三种。记住最后一种字符、另一种字符和末段长度，就能直接确定新的窗口长度。

按码点扫描，串长为 n。时间 O(n)，额外空间 O(1)。

## 伪代码

```text
若串为 null，返回 0
末字符和另一字符都设为未出现，末段长度、窗口长度和答案都设为 0
依次读入码点 c：
    若 c 是窗口已有的两种字符之一，窗口长度加一
    否则窗口长度 ← 末段长度 + 1
    若 c 等于末字符，末段长度加一
    否则把原末字符记为另一字符，令 c 成为末字符，末段长度重置为 1
    用窗口长度更新答案
返回答案
```

## Solution

```java
import java.util.PrimitiveIterator;

class Solution {
    public int lengthOfLongestSubstringTwoDistinct(String s) {
        if (s == null) return 0;
        int last = -1, other = -1;
        int run = 0, size = 0, best = 0;
        PrimitiveIterator.OfInt chars = s.codePoints().iterator();
        while (chars.hasNext()) {
            int c = chars.nextInt();
            size = (c == last || c == other) ? size + 1 : run + 1;
            if (c == last) {
                run++;
            } else {
                other = last;
                last = c;
                run = 1;
            }
            best = Math.max(best, size);
        }
        return best;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
    public int lengthOfLongestSubstringTwoDistinct(String s) {
        if (s == null || s.length() == 0) return 0;
        int n = s.length();
        Map<Character, Integer> lastOccurMap = new HashMap<>();  //正是由于这个 才能确切的每次从左边删除一个 字符
        int left = 0, right = 0, max = 0;

        while (right < n) {
            if (lastOccurMap.size() <= 2) { // add new char
                lastOccurMap.put(s.charAt(right), right++);
            }
            if (lastOccurMap.size() > 2) { // clean up left-most char
                int leftMost = right;
                for (int index : lastOccurMap.values()) {
                    leftMost = Math.min(leftMost, index);
                }
                lastOccurMap.remove(s.charAt(leftMost));
                left = leftMost + 1;
            }

            max = Math.max(max, right - left); //不停地计算 最远距离
        }

        return max;
    }
}

/**
 * #### Two Pointer + HashMap
- 原本想用 DP, 但是其实用 sliding window 的思想
- sliding window 的切割: 用hashmap 存 last occurrance of char index; 
- map.remove(c) 之后, 就等于彻底切掉了那一段; 那么 map.get(c) + 1 也就是新的 left window border
 */

 /**
  * /*
Thoughts:
Two pointer, use HashMap to record the passed <char, count>.
If map.size() == k, check string length.
If map.size() > k, start moving front index i until map.size() reduces [while]
*/
//另一种使用 hashmap 时并不记录 last occurance 而是 想办法把 start 标记处的 字符 在 hashmap中 清除数据
```
