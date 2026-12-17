# Valid palindrome I

| Field | Value |
| --- | --- |
| Category | String |
| Group | 2 - Medium |

## Problem

Given a string, determine if it is a palindrome, considering only alphanumeric characters('0'-'9','a'-'z','A'-'Z') and ignoring cases.

For example, "an apple, :) elp pana#" is a palindrome.

"dia monds dn dia" is not a palindrome.

## 推荐算法

**两端跳过无关字符，再忽略大小写比较**

题目只保留 ASCII 数字和英文字母，不能把其他文字也当成待比较的字母。两端先跳过范围外的字符，再统一大小写。只要一对不同就不是回文，指针相遇说明所有有效字符都匹配。

串长为 n。时间 O(n)，额外空间 O(1)，不构造过滤后的副本。

## 伪代码

```text
左右指针分别指向串首和串尾
当左指针在右指针之前时：
    从左端跳过不是数字或英文字母的字符，不越过右端
    从右端做同样的跳过，不越过左端
    若两端字符转为小写后不同，返回假
    两个指针各向内走一步
返回真
```

## Solution

```java
class Solution {
    public boolean valid(String input) {
        int left = 0, right = input.length() - 1;
        while (left < right) {
            while (left < right && !keep(input.charAt(left))) left++;
            while (left < right && !keep(input.charAt(right))) right--;
            if (Character.toLowerCase(input.charAt(left))
                    != Character.toLowerCase(input.charAt(right))) return false;
            left++;
            right--;
        }
        return true;
    }

    private boolean keep(char c) {
        return (c >= '0' && c <= '9') || (c >= 'a' && c <= 'z')
                || (c >= 'A' && c <= 'Z');
    }
}
```

## 原有笔记与解法

### 原始笔记

two pointer O(n) O(1)

Stack???

### 原始代码（仅供对照）

```java
public class Solution {
    // stack
    // double pointer
    public boolean valid(String input) {
      // Write your solution here
  
      input = input.toLowerCase();
      
      int left = 0;
      int right = input.length() - 1;
  
      while(left < right){
        char leftChar = input.charAt(left);
        char rightChar = input.charAt(right);
  
        if(!Character.isLetterOrDigit(leftChar)){
          left++;
        } else if (!Character.isLetterOrDigit(rightChar)){
          right--;
        } else if (leftChar != rightChar){
          return false;
        } else {
          left++;
          right--;
        }
      }
  
      return true;
    }
  }
```
