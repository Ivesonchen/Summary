# Remove Certain Characters

| Field | Value |
| --- | --- |
| Category | String |
| Group | 1 - Basic |

## Problem

Remove given characters in input string, the relative order of other characters should be remained. Return the new string after deletion.

**Assumptions**

- The given input string is not null.
- The characters to be removed is given by another string, it is guaranteed to be not null.

**Examples**

```text
input = "abcd", t = "ab", delete all instances of 'a' and 'b', the result is "cd".
```

## 推荐算法

**把待删字符放入集合，按原顺序过滤**

t 指定的是要删掉的每种字符，不是要整段匹配的子串，也不限制删除次数。把它的码点存入集合，扫描原串时只写出不在集合里的字符，它们的相对顺序就会保留。

原串长 n，t 长 m，待删字符有 d 种，结果长 r。时间平均 O(n + m)，集合占 O(d) 空间，构造和返回结果占 O(r + 1) 空间。

## 伪代码

```text
若 t 为空，返回原串
把 t 的所有码点加入待删集合
准备一个空结果
从左到右读取原串中的每个码点：
    若它不在待删集合中，追加到结果
返回结果
```

## Solution

```java
import java.util.*;

class Solution {
    public String remove(String input, String t) {
        if (t.isEmpty()) return input;
        Set<Integer> removed = new HashSet<>();
        t.codePoints().forEach(removed::add);
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < input.length(); ) {
            int c = input.codePointAt(i);
            if (!removed.contains(c)) result.appendCodePoint(c);
            i += Character.charCount(c);
        }
        return result.toString();
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {

    public String remove(String input, String t) {
      // Write your solution here
  
      if(t.length() == 0) return input;
  
      Set<Character> set = new HashSet<>();
      for(int i = 0; i < t.length(); i++){
        set.add(t.charAt(i));
      }
  
      int start = 0;
      char[] arr = input.toCharArray();
  
      for(int i = 0; i < arr.length; i++){
        if(!set.contains(arr[i])){
          arr[start++] = arr[i];
        }
      }
  
      return new String(arr, 0, start);
    }
}
/**
 *      用来完全匹配 t 整个字符串
        public String remove(String input, String t) {
          // Write your solution here

          if(t.length() == 0) return input;

          int start = 0;
          int j = 0;
          char[] arr = input.toCharArray();
          int prev = 0;

          for(int i = 0; i < arr.length; i++){
              arr[start] = arr[i];
              start ++;

              if(arr[i] == t.charAt(j)){
              if(j == 0) prev = start - 1;
                j++;
              } else {
                j = 0;
              }
          
              if(j == t.length()) {
                start = prev;
                j = 0;
              }
          }

          return new String(arr, 0, start);
        }
 */
```
