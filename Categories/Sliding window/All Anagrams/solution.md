# All Anagrams

| Field | Value |
| --- | --- |
| Category | Sliding window |
| Group | 2 - Medium |

## Problem

Find all occurrence of anagrams of a given string s in a given string l. Return the list of starting indices.

**Assumptions**

```text
    s is not null or empty.
    l is not null.
```

**Examples**

```text
    l = "abcbac", s = "ab", return [0, 3]
    since the substring with length 2 starting from index 0/3 are all anagrams of "ab" ("ab", "ba").
```

## 推荐算法

**固定窗口长度，跟踪还缺多少个字符**

按方法签名，s 是正文，p 是模式。对 p 中的每个码点，差额等于所需次数减去窗口次数，负数表示多余。只统计尚缺的份数。连续窗口与 p 等长且不缺字符时，次数一定完全相同。每次只滑过一个字符，重叠的匹配也能找到。

正文和模式长度为 n、m，模式有 d 种字符，命中 r 次。时间平均 O(n + m)，额外空间 O(d)，结果空间 O(r)。

## 伪代码

```text
若模式为空或正文比模式短，返回空列表
差额 ← 模式的字符频次，缺少数 ← 模式的码点数 m
从正文左端的空窗口开始，逐个码点向右扩展：
    若新字符属于模式：
        若差额为正，缺少数减一
        把新字符的差额减一
    若窗口超过 m 个码点：
        移走最左字符，左端越过这个码点
        若移走的字符属于模式，把它的差额加一，加完为正则缺少数加一
    若窗口恰有 m 个码点且缺少数为零，记下左端的 Java 下标
返回所有记录的下标
```

## Solution

```java
import java.util.*;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> starts = new ArrayList<>();
        if (p.isEmpty() || s.length() < p.length()) return starts;
        Map<Integer, Integer> need = new HashMap<>();
        p.codePoints().forEach(c -> need.merge(c, 1, Integer::sum));
        int m = p.codePointCount(0, p.length());
        int missing = m, size = 0, left = 0;
        for (int right = 0; right < s.length(); ) {
            int c = s.codePointAt(right);
            right += Character.charCount(c);
            size++;
            if (need.containsKey(c)) {
                int before = need.get(c);
                if (before > 0) missing--;
                need.put(c, before - 1);
            }
            if (size > m) {
                int out = s.codePointAt(left);
                left += Character.charCount(out);
                size--;
                if (need.containsKey(out)) {
                    int after = need.get(out) + 1;
                    need.put(out, after);
                    if (after > 0) missing++;
                }
            }
            if (size == m && missing == 0) starts.add(left);
        }
        return starts;
    }
}
```

## 原有笔记与解法

### 原始笔记

#### HashTable
- count character apperance 就想到hashtable
- 注意countS, countP 的技巧: 作比较只需要O(26)
- Overall timeO(n)
- 小心不要用一个int[] count 来计数 查0, 复杂度是O(n)

```text
    Thoughts:
    1. Two pointers with range of p.length(). O(n)
    2. Use counter to count the character apperance in s and p.
    3. For s, when moving the pointer, always -- on past index, and ++ on new index
    4. Compare countS, countP => O(26)
    Overall O(n)
```

### 原始代码（仅供对照）

```java
class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> rst = new ArrayList<>();
        if (s == null || s.length() == 0 || s.length() < p.length()) {
            return rst;
        }
        
        int n = p.length();
        int[] countS = new int[26];
        int[] countP = new int[26];
        for (int i = 0; i < n; i++) {
            countS[s.charAt(i) - 'a']++;
            countP[p.charAt(i) - 'a']++;
        }
        
        if (compare(countS, countP)) {
            rst.add(0);
        }
        
        for (int i = n; i < s.length(); i++) {
            countS[s.charAt(i) - 'a']++;
            countS[s.charAt(i - n) - 'a']--;
            if (compare(countS, countP)) {
                rst.add(i - n + 1);
            }
        }
        
        return rst;
    }
    
    private boolean compare(int[] countS, int[] countP) {
        for (int i = 0; i < 26; i++) {
            if (countS[i] != countP[i]) {
                return false;
            }
        }
        return true;
    }
}

/*
Thoughts:
1. Two pointers with range of p.length(). O(n)
2. isAnagram(a, b). O(n)
=> Overall O(n^2)
*/
class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> rst = new ArrayList<>();
        if (s == null || s.length() == 0 || s.length() < p.length()) {
            return rst;
        }
        if (s.length() == p.length() && isAnagram(s, p)) {
            rst.add(0);
            return rst;
        }

        int i = 0;
        int j = p.length();
        while (j <= s.length()) {
            if (isAnagram(s.substring(i, j), p)) {
                rst.add(i);
            }
            i++;
            j++;
        }
        
        return rst;
    }
    
    private boolean isAnagram(String a, String b) {
        int[] arr = new int[26];
        for (int i = 0; i < a.length(); i++) {
            arr[a.charAt(i) - 'a']++;
            arr[b.charAt(i) - 'a']--;
        }
        for (int i = 0; i < 26; i++) {
            if (arr[i] != 0) {
                return false;
            }
        }
        return true;
    }
}
```
