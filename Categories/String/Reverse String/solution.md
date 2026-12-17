# Reverse String

| Field | Value |
| --- | --- |
| Category | String |
| Group | 1 - Basic |

## Problem

Reverse a given string.

**Assumptions**

- The given string is not null.

## 推荐算法

**从右向左读码点，按读到的顺序写出**

把原串的最后一个字符写在结果最前面，逐个向左就能得到逆序。Java 中一个码点可能占两个 char。每次先读出完整码点，再按它占用的长度回退，避免颠倒代理对的两个部分。

串长为 n。时间 O(n)，构造结果的缓冲区和返回值各占 O(n) 空间。

## 伪代码

```text
读指针放在原串末尾之后，结果设为空串
当读指针还没有到串首时：
    取出紧挨指针左边的完整码点
    把它追加到结果末尾
    指针左移该码点占用的 UTF-16 单元数
返回结果
```

## Solution

```java
class Solution {
    public String reverse(String input) {
        StringBuilder result = new StringBuilder(input.length());
        int end = input.length();
        while (end > 0) {
            int c = input.codePointBefore(end);
            result.appendCodePoint(c);
            end -= Character.charCount(c);
        }
        return result.toString();
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public String reverse(String input) {
      // Write your solution here
      int len = input.length();
      if(len == 0) return input;
  
      char[] arr = input.toCharArray();
      int left = 0;
      int right = len - 1;
  
      while(left < right){
        char temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        left++;
        right--;
      }
  
      return new String(arr);
    }
  }
```
