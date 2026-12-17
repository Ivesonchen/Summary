# Alien Dictionary

| Field | Value |
| --- | --- |
| Category | Graph |
| Group | 3 - Hard |
| Source | <https://github.com/grandyang/leetcode/issues/269> |

## Problem

There is a new alien language which uses the latin alphabet. However, the order among letters are unknown to you. You receive a list of non-empty words from the dictionary, where words are sorted lexicographically by the rules of this new language. Derive the order of letters in this language.

Example 1: Given the following words in dictionary,

```text
[
  "wrt",
  "wrf",
  "er",
  "ett",
  "rftt"
]
```

The correct order is: "wertf".

Example 2: Given the following words in dictionary,

```text
[
  "z",
  "x"
]
```

The correct order is: "zx".

Example 3: Given the following words in dictionary,

```text
[
  "z",
  "x",
  "z"
]
```

The order is invalid, so return "".

**Note**

- You may assume all letters are in lowercase.
- You may assume that if a is a prefix of b, then a must appear before b in the given dictionary.
- If the order is invalid, return an empty string.
- There may be multiple valid order of letters, return any one of them is fine.

- https://github.com/grandyang/leetcode/issues/269

## 推荐算法

**从相邻单词的首个不同字母建边，再做拓扑排序**

两个单词的先后只由第一个不同的位置决定，不能拿后面的字符继续推断。如果没有不同位置，长词排在自己的前缀之前就无解。把出现过的字母都登记为顶点，包括没有约束的字母。重复推导的同一条边只计算一次入度。

总字符数为 S，字母表大小 A = 26。相邻比较总时间 O(S)，用邻接矩阵做拓扑排序需 O(A²)，总时间 O(S+A²)，额外空间 O(A²)，结果长至多 A。

## 伪代码

```text
若词表缺失或为空，返回空串；否则登记出现过的所有字母
依次比较每对相邻词，跳过相同前缀：
    若一个词已结束，前词更长则返回空串，否则继续下一对
    令首个不同字母为 u、v；若尚无 u 到 v 的边，建边并增加 v 的入度
把出现过且入度为 0 的字母入队
当队列不空：
    取出字母 u 并写入结果
    对每条从 u 到 v 的边，将 v 的入度减 1，变成 0 时入队
若写完了全部已登记字母，返回结果，否则有环，返回空串
```

## Solution

```java
import java.util.*;

class Solution {
    public String alienOrder(String[] words) {
        if (words == null || words.length == 0) return "";
        boolean[] present = new boolean[26];
        boolean[][] edge = new boolean[26][26];
        int[] degree = new int[26];
        int count = 0;
        for (String word : words) {
            for (int i = 0; i < word.length(); i++) {
                int c = word.charAt(i) - 'a';
                if (!present[c]) {
                    present[c] = true;
                    count++;
                }
            }
        }
        for (int i = 1; i < words.length; i++) {
            String a = words[i - 1], b = words[i];
            int j = 0, limit = Math.min(a.length(), b.length());
            while (j < limit && a.charAt(j) == b.charAt(j)) j++;
            if (j == limit) {
                if (a.length() > b.length()) return "";
                continue;
            }
            int u = a.charAt(j) - 'a', v = b.charAt(j) - 'a';
            if (!edge[u][v]) {
                edge[u][v] = true;
                degree[v]++;
            }
        }
        Queue<Integer> ready = new ArrayDeque<>();
        for (int i = 0; i < 26; i++) {
            if (present[i] && degree[i] == 0) ready.add(i);
        }
        StringBuilder order = new StringBuilder();
        while (!ready.isEmpty()) {
            int u = ready.remove();
            order.append((char) ('a' + u));
            for (int v = 0; v < 26; v++) {
                if (edge[u][v] && --degree[v] == 0) ready.add(v);
            }
        }
        return order.length() == count ? order.toString() : "";
    }
}
```

## 原有笔记与解法

### 原始笔记

这道题让给了一些按“字母顺序”排列的单词，但是这个字母顺序不是我们熟知的顺序，而是另类的顺序，让根据这些“有序”的单词来找出新的字母顺序， 这实际上是一道有向图遍历的问题，跟之前的那两道 Course Schedule II 和 Course Schedule 的解法很类似， 我们先来看 BFS 的解法，需要一个 TreeSet 来保存可以推测出来的顺序关系，比如题目中给的例子1，可以推出的顺序关系有：

```text
    t->f
    w->e
    r->t
    e->r
    这些就是有向图的边，对于有向图中的每个结点，计算其入度，然后从入度为0的结点开始 BFS 遍历这个有向图，然后将遍历路径保存下来返回即可。下面来看具体的做法：

    根据之前讲解，需用 TreeSet 来保存这些 pair，还需要一个 HashSet 来保存所有出现过的字母，需要一个一维数组 in 来保存每个字母的入度，
    另外还要一个 queue 来辅助拓扑遍历，我们先遍历单词集，把所有字母先存入 HashSet，然后我们每两个相邻的单词比较，找出顺序 pair，
    然后根据这些 pair 来赋度，把 HashSet 中入度为0的字母都排入 queue 中，然后开始遍历，如果字母在 TreeSet 中存在，
    则将其 pair 中对应的字母的入度减1，若此时入度减为0了，则将对应的字母排入 queue 中并且加入结果 res 中，直到遍历完成，
    看结果 res 和 ch 中的元素个数是否相同，若不相同则说明可能有环存在，返回空字符串
```

### 原始代码（仅供对照）

```java
public class Solution {
    public String alienOrder(String[] words) {
      // Write your solution here
      Map<Character, Set<Character>> map = new HashMap<Character, Set<Character>>();
      Map<Character, Integer> degree = new HashMap<Character, Integer>();
  
      String result = "";
      if(words == null || words.length == 0) return result;
  
      for(String s : words){
        for(char c : s.toCharArray()){
          degree.put(c, 0);
        }
      } // get all character int degree map
  
      for(int i = 0; i < words.length - 1; i++){
        String cur = words[i];
        String next = words[i + 1];
        int length = Math.min(cur.length(), next.length());
        for(int j = 0; j < length; j++){
          char c1 = cur.charAt(j);
          char c2 = next.charAt(j);
          if(c1 != c2){
            Set<Character> set = new HashSet<Character>();
            if(map.containsKey(c1)) set = map.get(c1);
            if(!set.contains(c2)){
              set.add(c2);
              map.put(c1, set);
              degree.put(c2, degree.get(c2) + 1);
            }
            break;
          }
        }
      }
  
      Queue<Character> q = new LinkedList<Character>();
      for(char c : degree.keySet()){
        if(degree.get(c) == 0) q.add(c);
      }
  
      while(!q.isEmpty()){
        char c = q.remove();
        result += c;
        if(map.containsKey(c)){
          for(char c2 : map.get(c)){
            degree.put(c2, degree.get(c2) - 1);
            if(degree.get(c2) == 0) q.add(c2);
          }
        }
      }
      if(result.length() != degree.size()) return "";
      return result;
    }
  }
```
