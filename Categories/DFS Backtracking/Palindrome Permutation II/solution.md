# Palindrome Permutation II

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |
| Group | 2 - Medium |

## Problem

Given a string s, return all the palindromic permutations (without duplicates) of it. Return an empty list if no palindromic permutation could be form.

Example 1:

Input: "aabb"

```text
Output: ["abba", "baab"]
```

Example 2:

Input: "abc"

```text
Output: []
```

## 推荐算法

**按字符对的剩余数量，从两端向中心填回文**

奇数次字符只能有一个，它多出的那一份必须放在中心。其余字符都按对使用，只要选定左边，右边就随之确定。每层按字符种类选一对，不按出现位置选，因此两对相同字符不会产生重复分支。

设 n 为码点数，d 为字符种类数，P 为搜索到的左半前缀数，U 为答案数。平均时间 O(n+dP+nU)，计数表、字符数组和栈共占 O(n+d) 额外空间，输出空间 O(nU)。

## 伪代码

```text
若输入为 null 或空串，按原实现返回空列表
统计各字符次数，建立与输入等长的码点数组
对每种字符，若次数为奇数就把它放到中心，遇到第二种奇数次字符则返回空列表
将每种字符的次数改为可用对数，从最外层开始填
填第 i 对()：
    若左半已经填满，保存整个回文并返回
    依次选择还有剩余对数的字符：
        让对数减 1，把该字符写在 i 和 n−1−i
        递归填下一对，回来后恢复这一对的数量
返回所有回文排列
```

## Solution

```java
import java.util.*;

class Solution {
    public List<String> generatePalindromes(String s) {
        List<String> result = new ArrayList<>();
        if (s == null || s.isEmpty()) return result;
        int[] text = s.codePoints().toArray();
        Map<Integer, Integer> pairs = new LinkedHashMap<>();
        for (int ch : text) pairs.merge(ch, 1, Integer::sum);
        boolean hasCenter = false;
        for (var entry : pairs.entrySet()) {
            int count = entry.getValue();
            if (count % 2 == 1) {
                if (hasCenter) return result;
                text[text.length / 2] = entry.getKey();
                hasCenter = true;
            }
            entry.setValue(count / 2);
        }
        fill(0, text, pairs, result);
        return result;
    }

    private void fill(int i, int[] text, Map<Integer, Integer> pairs, List<String> result) {
        if (i == text.length / 2) {
            result.add(new String(text, 0, text.length));
            return;
        }
        for (var entry : pairs.entrySet()) {
            int available = entry.getValue();
            if (available == 0) continue;
            entry.setValue(available - 1);
            text[i] = text[text.length - 1 - i] = entry.getKey();
            fill(i + 1, text, pairs, result);
            entry.setValue(available);
        }
    }
}
```

## 原有笔记与解法

### 原始笔记

Time exceed

### 原始代码（仅供对照）

```java
class Solution {
    public List<String> generatePalindromes(String s) {
      // Write your solution here
      List<String> res = new ArrayList<>();
      if(s == null || s.length() == 0) return res;
  
      char[] inputArr = s.toCharArray();
      Arrays.sort(inputArr);
  
      dfs(res, new StringBuilder(), inputArr, new boolean[s.length()]);
  
      return res;
    }
  
    public void dfs(List<String> res, StringBuilder sb, char[] input, boolean[] visited){
      if(sb.length() == input.length){
        String str = sb.toString();
        if(isPalindrome(str)) {
          res.add(str);
          return;
        } else return;
        // res.add(str);
        // return;
      }
      for(int i = 0; i < input.length; i++){
        if(visited[i] || i > 0 && input[i] == input[i-1] && !visited[i - 1]) continue;
        visited[i] = true;
        sb.append(input[i]);
        dfs(res, sb, input, visited);
        visited[i] = false;
        sb.deleteCharAt(sb.length() - 1);
      }
    }
  
    public boolean isPalindrome(String str){
      int left = 0;
      int right = str.length() - 1;
  
      while(left <= right){
        if(str.charAt(left) != str.charAt(right)) return false;
        left++;
        right--;
      }
      return true;
    }
  }

  // standerd backtrack   with little bit modified
class Solution {
    List<String> res = new ArrayList<>();
    public List<String> generatePalindromes(String s) {
        int[] count = new int[256];
        int odd = 0;
        for (char c: s.toCharArray()) {
            count[c]++;
            if (count[c] % 2 == 1) odd++;
            else odd--;
        }
        // 计算字符频率 奇数频率
        List<String> ans = new ArrayList<>();
        if (odd > 1 || s.length() == 0) return ans;
        StringBuilder sb = new StringBuilder();
        if (odd == 1) {
            for (int i = 0; i < count.length; i++) {
                if (count[i] % 2 == 1) {
                    count[i]--;
                    sb.append((char) i);
                    break;
                }
            }
        }
        backtracking(count, sb, s.length());
        return res;
    }
    private void  backtracking(int[] count, StringBuilder sb, int len) {
        if (sb.length() == len) {
            res.add(sb.toString());
        } else {
            for (int i = 0; i < 256; i++) {
                if (count[i] > 0) {
                    count[i] -= 2;
                    sb.insert(0, (char) i);
                    sb.append((char) i);
                    backtracking(count, new StringBuilder(sb), len);
                    count[i] += 2;
                    sb.setLength(sb.length() - 1);
                    sb.deleteCharAt(0);
                }
            }
        }
    }
}

// only deal with half of the string source
public class Solution {
    Set < String > set = new HashSet < > ();
    public List < String > generatePalindromes(String s) {
        int[] map = new int[128];
        char[] st = new char[s.length() / 2];
        if (!canPermutePalindrome(s, map))
            return new ArrayList < > ();
        char ch = 0;
        int k = 0;
        for (int i = 0; i < map.length; i++) {
            if (map[i] % 2 == 1)
                ch = (char) i;
            for (int j = 0; j < map[i] / 2; j++) {
                st[k++] = (char) i;
            }
        }
        permute(st, 0, ch);
        return new ArrayList < String > (set);
    }
    public boolean canPermutePalindrome(String s, int[] map) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            map[s.charAt(i)]++;
            if (map[s.charAt(i)] % 2 == 0)
                count--;
            else
                count++;
        }
        return count <= 1;
    }
    public void swap(char[] s, int i, int j) {
        char temp = s[i];
        s[i] = s[j];
        s[j] = temp;
    }
    void permute(char[] s, int l, char ch) {
        if (l == s.length) {
            set.add(new String(s) + (ch == 0 ? "" : ch) + new StringBuffer(new String(s)).reverse());
        } else {
            for (int i = l; i < s.length; i++) {
                if (s[l] != s[i] || l == i) {
                    swap(s, l, i);
                    permute(s, l + 1, ch);
                    swap(s, l, i);
                }
            }
        }
    }
}
```
