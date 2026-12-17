# indexOf

| Field | Value |
| --- | --- |
| Category | String |

## Problem

Find the index of the first occurrence of `needle` in `haystack`, or `-1` if `needle` is not part of `haystack` (the behaviour of `String.indexOf` / `strStr`).

**Assumptions**

- An empty `needle` matches at index `0`.

**Examples**

```text
haystack = "aabbaccc", needle = "ac"    -> 4
haystack = "sadbutsad", needle = "sad"  -> 0
haystack = "leetcode", needle = "leeto" -> -1
```

## 推荐算法

**用 KMP 前缀表查找首次完整匹配**

模式串某个前缀匹配后又失配，可能有一段结尾正好也是模式的开头。前缀表保存这段可复用的最长长度，不包括整段自身。按表回退模式位置即可，正文指针不用后退。首次匹配完时，用末字符下标加一再减去模式长度，就得到起始下标。

正文长 n，模式长 m。时间 O(n + m)，前缀表占 O(m) 额外空间。

## 伪代码

```text
若模式为空，返回 0
前缀表首项置零，从模式第二位起逐项填表：
    从前一项的长度开始，若字符接不上，就按表尝试更短的前缀
    若能接上，长度加一
    把所得长度记入当前表项
已匹配长度 ← 0
依次读取正文中下标 i 处的字符：
    若失配且已有匹配，反复把匹配长度改为前缀表中对应的可复用长度
    若当前字符与模式下一位相同，已匹配长度加一
    若整个模式都匹配，返回 i + 1 − 模式长度
返回 −1
```

## Solution

```java
class Solution {
    public int strStr(String haystack, String needle) {
        if (needle.isEmpty()) return 0;
        int[] prefix = buildPrefix(needle);
        int matched = 0;
        for (int i = 0; i < haystack.length(); i++) {
            char c = haystack.charAt(i);
            while (matched > 0 && c != needle.charAt(matched)) {
                matched = prefix[matched - 1];
            }
            if (c == needle.charAt(matched)) matched++;
            if (matched == needle.length()) return i + 1 - matched;
        }
        return -1;
    }

    private int[] buildPrefix(String pattern) {
        int[] prefix = new int[pattern.length()];
        for (int i = 1; i < pattern.length(); i++) {
            int len = prefix[i - 1];
            while (len > 0 && pattern.charAt(i) != pattern.charAt(len)) {
                len = prefix[len - 1];
            }
            if (pattern.charAt(i) == pattern.charAt(len)) len++;
            prefix[i] = len;
        }
        return prefix;
    }

    public int indexOf(String aStr, String bStr) {
        return strStr(aStr, bStr);
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
         a a b b a c c c
         a c
```

### 原始代码（仅供对照）

```java
public int strStr(String haystack, String needle) {

  int h=0,n=0;
  while(h < haystack.length() && n < needle.length()){
      if(haystack.charAt(h) == needle.charAt(n)){
          //if both are equals then increase needle index
          n++;
      }else{
          //else get back to index where needle and haystack first char matched
          h=h-n;
          n=0;
      }
      //increase by 1 in both conditions so everytime if complete needles does not match
      //start from the next index of before matched index of heystack
      h++;
  }
  if(n==needle.length()){
      return h-n;
  }
  return -1;
}

/**
 *          a a b b a c c c
 *          a c
 */

public int indexOf(String aStr, String bStr) {
  int a = 0;
  int b = 0;

  while(a < aStr.length() && b < bStr.length()) {
    if(aStr.charAt(a) == b.charAt(b)) {
      b++;
      a++;
    } else {
      a = a - b + 1;
      b = 0;
    }
  }

  if(b == bStr.length()) return a - b;

  return -1;
}
```
