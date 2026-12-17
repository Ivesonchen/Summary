# Palindrome Pairs

| Field | Value |
| --- | --- |
| Category | String |

## Problem

Given a list of unique words, find all pairs of distinct indices (i, j) in the given list,

```text
 so that the concatenation of the two words, i.e. words[i] + words[j] is a palindrome.
```

Example 1:

```text
Given words = ["bat", "tab", "cat"]
Return [[0, 1], [1, 0]]
The palindromes are ["battab", "tabbat"]
```

Example 2:

```text
Given words = ["abcd", "dcba", "lls", "s", "sssll"]
Return [[0, 1], [1, 0], [3, 2], [2, 4]]
The palindromes are ["dcbaabcd", "abcddcba", "slls", "llssssll"]
```

## 推荐算法

**枚举回文前缀和后缀，用反转词表查另一半**

把一个词切成 A 和 B。若 A 是回文，在词前接上 B 的逆序就能组成回文。若 B 是回文，则可在词后接上 A 的逆序。任何合法词对都能按较短词的长度在较长词上这样切分。等长的词对只用第一种情况生成，避免重复。

有 n 个互异的词，词长为 Lᵢ，返回 r 对。计入回文检查和构造查询串，时间平均 O(n + ∑ Lᵢ² + r)，额外空间 O(n + ∑ Lᵢ)，结果空间 O(r)。

## 伪代码

```text
把每个词按码点反转，用反转串作键记录原下标
对每个词 i，枚举从词首到词尾的所有切点，得到前段 A、后段 B：
    若从两端向内比较确认 A 是回文：
        用 B 查表，若找到不同于 i 的下标 j，加入有序对 (j, i)
    若 B 非空且是回文：
        用 A 查表，若找到不同于 i 的下标 j，加入有序对 (i, j)
返回所有有序对
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<Integer>> palindromePairs(String[] words) {
        Map<String, Integer> reversed = new HashMap<>();
        for (int i = 0; i < words.length; i++) {
            reversed.put(new StringBuilder(words[i]).reverse().toString(), i);
        }
        List<List<Integer>> pairs = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            int[] a = words[i].codePoints().toArray();
            for (int cut = 0; cut <= a.length; cut++) {
                if (palindrome(a, 0, cut - 1)) {
                    Integer j = reversed.get(new String(a, cut, a.length - cut));
                    if (j != null && j != i) pairs.add(List.of(j, i));
                }
                if (cut < a.length && palindrome(a, cut, a.length - 1)) {
                    Integer j = reversed.get(new String(a, 0, cut));
                    if (j != null && j != i) pairs.add(List.of(i, j));
                }
            }
        }
        return pairs;
    }

    private boolean palindrome(int[] a, int left, int right) {
        while (left < right) {
            if (a[left++] != a[right--]) return false;
        }
        return true;
    }
}
```

## 原有笔记与解法

### 原始笔记

There are several cases to be considered that isPalindrome(s1 + s2):

Case 1: If s1 is a blank string, then for any string that is palindrome s2, s1+s2 and s2+s1 are palindrome. //  easy understanding

Case 2: If s2 is the reversing string of s1, then s1+s2 and s2+s1 are palindrome. //  abc + cba

```text
Case 3: If s1[0:cut] is palindrome and there exists s2 is the reversing string of s1[cut+1:] , then s2+s1 is palindrome.
//  s1: abba|abc      s2: cba               s2 + s1 = cba|abba|abc

Case 4: Similiar to case3. If s1[cut+1: ] is palindrome and there exists s2 is the reversing string of s1[0:cut] , then s1+s2 is palindrome.
//  s1: abc|abba      s2: cba               s1 + s2 = abc|abba|cba
```

To make the search faster, build a HashMap to store the String-idx pairs.

### 原始代码（仅供对照）

```java
public class Solution {
    public List<List<Integer>> palindromePairs(String[] words) {
      // Write your solution here
      List<List<Integer>> res = new ArrayList<List<Integer>>();
      if(words == null || words.length == 0){
        return res;
      }
  
      //build the map save the key-val pairs: String - idx
      HashMap<String, Integer> map = new HashMap<>();
      for(int i = 0; i < words.length; i++){
        map.put(words[i], i);
      }
      //special cases: "" can be combine with any palindrome string
      if(map.containsKey("")){
        int blankIdx = map.get("");
        for(int i = 0; i < words.length; i++){
          if(isPalindrome(words[i])){
            if(i == blankIdx) continue;
            res.add(Arrays.asList(blankIdx, i));
            res.add(Arrays.asList(i, blankIdx));
          }
        }
      }
      //find all string and reverse string pairs
      for(int i = 0; i < words.length; i++){
        String cur_r = reverseStr(words[i]);
        if(map.containsKey(cur_r)){
          int found = map.get(cur_r);
          if(found == i) continue;
          res.add(Arrays.asList(i, found));
        }
      }
  
      //find the pair s1, s2 that 
      //case1 : s1[0:cut] is palindrome and s1[cut+1:] = reverse(s2) => (s2, s1)
      //case2 : s1[cut+1:] is palindrome and s1[0:cut] = reverse(s2) => (s1, s2)
      for(int i = 0; i < words.length; i++){
        String cur = words[i];
        for(int cut = 1; cut < cur.length(); cut++){
          if(isPalindrome(cur.substring(0, cut))){
            String cut_r = reverseStr(cur.substring(cut));
            if(map.containsKey(cut_r)){
              int found = map.get(cut_r);
              if(found == i) continue;
              res.add(Arrays.asList(found, i));
            }
          }
  
          if(isPalindrome(cur.substring(cut))){
            String cut_r = reverseStr(cur.substring(0, cut));
            if(map.containsKey(cut_r)){
              int found = map.get(cut_r);
              if(found == i) continue;
              res.add(Arrays.asList(i, found));
            }
          }
        }
      }
  
      return res;
    }
  
    private String reverseStr(String str){
      StringBuilder sb = new StringBuilder(str);
      return sb.reverse().toString();
    }
  
    private boolean isPalindrome(String s){
      int i = 0;
      int j = s.length() - 1;
      while(i <= j){
        if(s.charAt(i) != s.charAt(j)){
          return false;
        }
        i++;
        j--;
      }
      return true;
    }
  }
```
