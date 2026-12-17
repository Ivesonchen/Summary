# Longest Substring With K Typed Characters

| Field | Value |
| --- | --- |
| Category | Sliding window |
| Group | 2 - Medium |

## Problem

Given a string, return the longest contiguous substring that contains exactly k type of characters.

Return null if there does not exist such substring.

**Assumptions**

- The given string is not null and guaranteed to have at least k different characters. k > 0.

**Examples**

```text
input = "aabcc", k = 3, output = "aabcc".
input = "aabcccc", k = 2, output = "bcccc".
```

## 推荐算法

**保留至多 k 种字符的最长窗口，只在恰好 k 种时取答案**

用表记下窗口内每种字符最后一次出现的下标。种类过多时左端逐步右移，越过某字符的最后一次出现才能删除它。刚恢复到 k 种时窗口已经尽可能长。少于 k 种的窗口不合题意，不能用它更新答案。

串长为 n，字符按码点计，答案长为 r。时间平均 O(n)，位置表占 O(min(n, k + 1)) 额外空间，返回子串占 O(r) 空间。

## 伪代码

```text
若 k 不为正，返回 null
建立空位置表，窗口为空，尚无答案
依次把右端码点加入窗口，更新它的最后位置：
    当表中种类多于 k 时：
        看左端字符，若当前位置是它的最后位置，从表中删掉它
        左端越过该字符，窗口码点数减一
    若恰有 k 种且窗口比已知答案更长，保存起止下标和长度
若从未命中，返回 null，否则按所存下标截出原串的一段
```

## Solution

```java
import java.util.*;

class Solution {
    public String longest(String input, int k) {
        if (k <= 0) return null;
        Map<Integer, Integer> last = new HashMap<>();
        int left = 0, size = 0, best = 0, start = -1, end = 0;
        for (int right = 0; right < input.length(); ) {
            int c = input.codePointAt(right);
            last.put(c, right);
            right += Character.charCount(c);
            size++;
            while (last.size() > k) {
                int out = input.codePointAt(left);
                if (last.get(out) == left) last.remove(out);
                left += Character.charCount(out);
                size--;
            }
            if (last.size() == k && size > best) {
                start = left;
                end = right;
                best = size;
            }
        }
        return start < 0 ? null : input.substring(start, end);
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
hashmap 可以 记录 last occur position     也可以记录 出现的次数
```

Much better

### 原始代码（仅供对照）

```java
public class Solution {
    public String longest(String input, int k) {
      // Write your solution here
      int len = input.length();
  
      Map<Character, Integer> lastOccurMap = new HashMap<>();  //正是由于这个 才能确切的每次从左边删除一个 字符
      int left = 0, res = 0;
      String str = "";
  
      for(int i = 0; i < len; i++){
          lastOccurMap.put(input.charAt(i), i);
          while(lastOccurMap.size() > k){
              if(lastOccurMap.get(input.charAt(left)) == left) {
                  lastOccurMap.remove(input.charAt(left));
              }
              left ++;
          }
  
          if(lastOccurMap.size() == k){
            if(i - left + 1 > res){
              res = i - left + 1;
              str = input.substring(left, i + 1);
            }
          }
          // res = Math.max(res, i - left + 1);
      }
  
      return str;
    }
  }

public class Solution {
    public String longest(String input, int k) {
      // Write your solution here
      int len = input.length();
      HashMap<Character, Integer> map = new HashMap<>();  // <字符, 出现次数>
      String res = "";
      int length = 0;
      int start = 0;
  
      for(int i = 0; i < len; i++){
        char c = input.charAt(i);
        map.put(c, map.getOrDefault(c, 0) + 1);
  
        while(map.size() > k){
          // remove charAt(i - k)
          char preChar = input.charAt(start);
          int count = map.get(preChar);
          if(count <= 1){
            map.remove(preChar);
          } else {
            map.put(preChar, count - 1);
          }
          start ++;
        }
        if(map.size() == k){
          if(i - start + 1 > length){
            res = input.substring(start, i + 1);
            length = i - start + 1;
          }
        }
      }
      return res;
    }
}
```
