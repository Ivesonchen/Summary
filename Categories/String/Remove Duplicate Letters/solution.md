# Remove Duplicate Letters

| Field | Value |
| --- | --- |
| Category | String |
| Source | <https://leetcode.com/problems/remove-duplicate-letters/> |

## Problem

Given a string which contains only lowercase letters, remove duplicate letters so that every letter appear once and only once. You must make sure your result is the smallest in lexicographical order among all possible results.

**Example**

- Given "bcabc"
- Return "abc"

- Given "cbacdcbc"
- Return "acdb"

- https://leetcode.com/problems/remove-duplicate-letters/

## 推荐算法

**贪心栈保留字典序最小的不重复子序列**

只能删除，不能排序，答案是保持相对顺序的子序列。若栈顶比当前字母大，且后面还会出现栈顶字母，就能先弹出它，让更小的字母排在前面。若后面不再出现，弹出就会永久丢失这个字母。

串长为 n。每次入栈至多对应一次出栈，时间 O(n)。小写字母只有 26 种，计数、栈、标记和输出共占 O(1) 空间。

## 伪代码

```text
统计每个小写字母的剩余次数，准备空栈和入栈标记
从左到右读取字母 c：
    c 的剩余次数减一
    若 c 已在栈中，跳过
    当栈非空、栈顶大于 c 且栈顶字母以后还会出现时：
        弹出栈顶，并清除它的入栈标记
    把 c 压入栈并标为已入栈
按栈底到栈顶的顺序返回字符串
```

## Solution

```java
class Solution {
    public String removeDuplicateLetters(String s) {
        int[] remaining = new int[26];
        boolean[] used = new boolean[26];
        for (int i = 0; i < s.length(); i++) remaining[s.charAt(i) - 'a']++;
        StringBuilder stack = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            remaining[c - 'a']--;
            if (used[c - 'a']) continue;
            while (stack.length() > 0) {
                char top = stack.charAt(stack.length() - 1);
                if (top <= c || remaining[top - 'a'] == 0) break;
                stack.setLength(stack.length() - 1);
                used[top - 'a'] = false;
            }
            stack.append(c);
            used[c - 'a'] = true;
        }
        return stack.toString();
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
         b
```

### 原始代码（仅供对照）

```java
public class Solution {
    public String removeDuplicateLetters(String s) {

      Stack<Character> stack = new Stack<>();

      // this lets us keep track of what's in our solution in O(1) time
      HashSet<Character> seen = new HashSet<>();

      // this will let us know if there are any more instances of s[i] left in s
      HashMap<Character, Integer> last_occurrence = new HashMap<>();
      for(int i = 0; i < s.length(); i++) last_occurrence.put(s.charAt(i), i);

      for(int i = 0; i < s.length(); i++){
          char c = s.charAt(i);
          // we can only try to add c if it's not already in our solution
          // this is to maintain only one of each character
          if (!seen.contains(c)){
              // if the last letter in our solution:
              //     1. exists
              //     2. is greater than c so removing it will make the string smaller
              //     3. it's not the last occurrence
              // we remove it from the solution to keep the solution optimal
              while(!stack.isEmpty() && c < stack.peek() && last_occurrence.get(stack.peek()) > i){
                  seen.remove(stack.pop());
              } // 这个循环保证了 stack里面每次插入新值之前 检测有没有 按照 字母顺序 排好 顺序
              seen.add(c);
              stack.push(c);
          }
      }
      StringBuilder sb = new StringBuilder(stack.size());
      for (Character c : stack) sb.append(c.charValue());
      return sb.toString();
  }
}

public class Solution {
    public String removeDuplicateLetters(String s) {
        // find pos - the index of the leftmost letter in our solution
        // we create a counter and end the iteration once the suffix doesn't have each unique character
        // pos will be the index of the smallest character we encounter before the iteration ends
        int[] cnt = new int[26];
        int pos = 0;
        for (int i = 0; i < s.length(); i++) cnt[s.charAt(i) - 'a']++;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) < s.charAt(pos)) pos = i;
            if (--cnt[s.charAt(i) - 'a'] == 0) break;
        }
        // our answer is the leftmost letter plus the recursive call on the remainder of the string
        // note that we have to get rid of further occurrences of s[pos] to ensure that there are no duplicates
        return s.length() == 0 ? "" : s.charAt(pos) + removeDuplicateLetters(s.substring(pos + 1).replaceAll("" + s.charAt(pos), ""));
    }
}
```
