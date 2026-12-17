# Shortest Palindrome

| Field | Value |
| --- | --- |
| Category | String |

## Problem

Given a string S, you are allowed to convert it to a palindrome by adding characters in front of it. Find and return the shortest palindrome you can find by performing this transformation.

For example:

Given "aacecaaa", return "aaacecaaa".

Given "abcd", return "dcbabcd".

## 推荐算法

**用 KMP 找最长回文前缀，把剩余后缀逆序补到前面**

只能在前面加字符，原串末尾的每个未配对字符都要在开头补一个。留下的原串前缀越长，补得越少。原串的前缀若等于逆序串的同长后缀，就等于自己的逆序。用原串作模式，倒着读原串，最后的匹配长度就是最长回文前缀的长度。

设有 n 个码点。构表和逆向匹配各用 O(n) 时间，码点数组、前缀表和含输出的总空间均为 O(n)。

## 伪代码

```text
把原串转为码点数组 a，建立初值为零的前缀表
从第二个位置起，找出每个前缀中相同的最长开头和结尾，不能取整段：
    沿用前一项的长度，失配时按表缩短，匹配则加一，存下新长度
匹配长度 ← 0
从后向前读 a 的每个码点：
    若无法接在已匹配前缀之后，就反复按表缩短匹配长度，最短退到零
    若当前码点能接上，匹配长度加一
将最长回文前缀之后的码点从后往前写出
接上未经改动的原串并返回
```

## Solution

```java
class Solution {
    public String shortestPalindrome(String input) {
        int[] a = input.codePoints().toArray();
        int[] prefix = new int[a.length];
        for (int i = 1, len = 0; i < a.length; i++) {
            while (len > 0 && a[i] != a[len]) len = prefix[len - 1];
            if (a[i] == a[len]) len++;
            prefix[i] = len;
        }
        int matched = 0;
        for (int i = a.length - 1; i >= 0; i--) {
            while (matched > 0 && a[i] != a[matched]) matched = prefix[matched - 1];
            if (a[i] == a[matched]) matched++;
        }
        StringBuilder result = new StringBuilder();
        for (int i = a.length - 1; i >= matched; i--) result.appendCodePoint(a[i]);
        return result.append(input).toString();
    }
}
```

## 原有笔记与解法

### 原始笔记

hmmmm 认为 对称 右侧的 字符串是完整的  只要找出 左侧缺几个

### 原始代码（仅供对照）

```java
public class Solution {
    public String shortestPalindrome(String input) {
      // Write your solution here
      int i = 0, j = input.length() - 1;
      int end = input.length() - 1;
  
      while(i < j) {
        if(input.charAt(i) == input.charAt(j)){
          i++;
          j--;
        } else {
          // 不停地 移动右侧的挡板 去掉字符
          i = 0;
          end--;
          j = end;
        }
      }
      return new StringBuilder(input.substring(end + 1)).reverse().toString() + input;
    }
  }
```
