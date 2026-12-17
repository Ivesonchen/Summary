# String Abbreviation Matching

| Field | Value |
| --- | --- |
| Category | String |
| Group | 2 - Medium |

## Problem

Word “book” can be abbreviated to 4, b3, b2k, etc. Given a string and an abbreviation, return if the string matches the abbreviation.

**Assumptions**

- The original string only contains alphabetic characters.
- Both input and pattern are not null.
- Pattern would not contain invalid information like "a0a","0".

**Examples**

- pattern “s11d” matches input “sophisticated” since “11” matches eleven chars “ophisticate”.

## 推荐算法

**双指针扫描，把连续数字合成一个跳过长度**

缩写中的字母必须和原文当前位置相同，数字则代表连续跳过的字符数。例如 11 表示跳过十一位，不能分两次各跳一位。读数字时一旦超过剩余字符数就返回假，既防止越界，也避免长数字溢出。

原文长 n，模式长 m。原文指针只向前移动，时间 O(n + m)，额外空间 O(1)。

## 伪代码

```text
计算原文剩余码点数，把两个指针放到各自串首
当模式还没读完时：
    若当前是字母：
        若原文已用尽或下一字符不同，返回假
        两边各读走一个码点，原文剩余数减一
    否则处理整段数字：
        若首位是 0，返回假
        从零累积跳过量，每读一位就乘十再加该位，超过原文剩余数立即返回假
        读完整段数字后，把原文指针一次前移指定的码点数，扣掉相应的剩余数
返回原文是否恰好用尽
```

## Solution

```java
class Solution {
    public boolean match(String input, String pattern) {
        int i = 0, j = 0;
        int remaining = input.codePointCount(0, input.length());
        while (j < pattern.length()) {
            int c = pattern.codePointAt(j);
            if (c < '0' || c > '9') {
                if (remaining == 0 || input.codePointAt(i) != c) return false;
                i += Character.charCount(c);
                j += Character.charCount(c);
                remaining--;
            } else {
                if (c == '0') return false;
                long skip = 0;
                while (j < pattern.length()) {
                    char digit = pattern.charAt(j);
                    if (digit < '0' || digit > '9') break;
                    skip = skip * 10 + (digit - '0');
                    if (skip > remaining) return false;
                    j++;
                }
                i = input.offsetByCodePoints(i, (int) skip);
                remaining -= (int) skip;
            }
        }
        return remaining == 0;
    }
}
```

## 原有笔记与解法

### 原始笔记

从后往前移动 会比较好计算 数字

结束时 指针应该都指向 -1

O（n）

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean match(String input, String pattern) {
      // Write your solution here
  
      int i = input.length() - 1;
      int j = pattern.length() - 1;
      int pos = 0;
      int num = 0;
  
      while(i >= 0 && j >= 0){                                                                                          
        if(Character.isLetter(pattern.charAt(j))){
          pos = 0;
          num = 0;
          if(i >= 0 && input.charAt(i) == pattern.charAt(j)){
            i--;
            j--;
          } else {
            return false;
          }
        } else {
          // 直接跳过 数字 代表的 位数
          int val = Integer.parseInt(String.valueOf(pattern.charAt(j)));
          num += val * Math.pow(10, pos);
          pos++;
          j--;
          i -= num;
        }
      }
  
      if(i == -1 && j == -1) return true;
  
      return false;
    }
  }
```
