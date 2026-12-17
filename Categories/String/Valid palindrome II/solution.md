# Valid palindrome II

| Field | Value |
| --- | --- |
| Category | String |
| Group | 2 - Medium |

## Problem

Given a non-empty string s, you may delete at most one character. Judge whether you can make it a palindrome.

Example 1:

Input: "aba" Output: True Example 2:

Input: "abca" Output: True Explanation: You could delete the character 'c'.

**Note**

- The string will only contain lowercase characters a-z. The maximum length of the string is 50000.

## 推荐算法

**首次失配时，分别试着跳过左端或右端**

已经相等的外层可以保留。第一次遇到不同的两个字符时，删除中间字符不会改变这一对，所以只需试删其中一端。每个分支都已用掉唯一的删除机会，余下区间必须本身就是回文。

串长为 n。最多再检查两个区间，时间 O(n)，不复制子串也不递归，额外空间 O(1)。

## 伪代码

```text
令左、右指针从两端向中间扫描：
    若两端字符相同，左右各向内一步，继续扫描
    否则返回以下两种检查是否至少有一种成功：
        不再删除，检查跳过左端后的区间是否为回文
        不再删除，检查跳过右端后的区间是否为回文
全程没有失配，返回真
检查某个区间时，从两端逐对比较，遇到不同就返回假，相遇或交错则返回真
```

## Solution

```java
class Solution {
    public boolean validPalindrome(String input) {
        int left = 0, right = input.length() - 1;
        while (left < right) {
            if (input.charAt(left) != input.charAt(right)) {
                return palindrome(input, left + 1, right)
                        || palindrome(input, left, right - 1);
            }
            left++;
            right--;
        }
        return true;
    }

    private boolean palindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) return false;
        }
        return true;
    }
}
```

## 原有笔记与解法

### 原始笔记

对向双指针  当遇到第一对不等的i 和 j的时候， 检查 (i + 1, j) 和 (i, j - 1)  也就是说检查 去掉任意一个 字符

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean validPalindrome(String input) {
      // Write your solution here
      int i = 0;
      int j = input.length() - 1;
  
      while(i < j) {
        if(input.charAt(i) == input.charAt(j)){
          i++;
          j--;
        } else {
          return isPalindrome(input, i + 1, j) || isPalindrome(input, i, j - 1);
        }
      }
      return true;
    }
  
    public boolean isPalindrome(String input, int i, int j){
      while(i < j){
        if(input.charAt(i) == input.charAt(j)){
          i++;
          j--;
        } else {
          return false;
        }
      }
      return true;
    }
  }
```
