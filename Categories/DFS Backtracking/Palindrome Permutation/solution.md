# Palindrome Permutation

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |
| Group | 2 - Medium |
| Source | <https://leetcode.com/problems/palindrome-permutation/solution/> |

## Problem

Given a string, determine if a permutation of the string could form a palindrome.

For example,

```text
"code" -> False, "aab" -> True, "carerac" -> True.
```

https://leetcode.com/problems/palindrome-permutation/solution/

## 推荐算法

**用集合跟踪出现奇数次的字符**

回文中每个非中心字符都有镜像搭档，最多只能剩一个字符占据中心。反过来，只要能把其余字符全部配成对，就能把每对分放在两端。只需知道各字符次数的奇偶性，不必枚举排列。

设 n 为字符串长度，d 为不同字符数。平均时间 O(n)，额外空间 O(d)。

## 伪代码

```text
建立空集合，表示目前出现奇数次的字符
逐个读取输入的 Unicode 码点：
    若集合里已有这个字符，移除它，表示又凑成了一对
    否则加入集合，等待它的搭档
返回集合大小是否不超过 1
```

## Solution

```java
import java.util.*;

class Solution {
    public boolean canPermutePalindrome(String input) {
        Set<Integer> odd = new HashSet<>();
        for (int i = 0; i < input.length(); ) {
            int ch = input.codePointAt(i);
            if (!odd.add(ch)) odd.remove(ch);
            i += Character.charCount(ch);
        }
        return odd.size() <= 1;
    }
}
```

## 原有笔记与解法

### 原始笔记

字符串里的所有字符出现的次数 只能有一个或者小于一个字符可以出现一次

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean canPermutePalindrome(String input) {
      // Write your solution here
      int[] count = new int[256];
      
      int flag = 0;
  
      for(int i = 0; i < input.length(); i++){
        count[(int)input.charAt(i)] ++;
  
        if(count[input.charAt(i)] % 2 == 0){
          flag --;
        } else {
          flag ++;
        }
      }
  
      return flag <= 1 ? true : false;
    }
  }
```
