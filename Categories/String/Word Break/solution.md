# Word Break

| Field | Value |
| --- | --- |
| Category | String |
| Source | <https://leetcode.com/problems/word-break/discuss/43886/Evolve-from-brute-force-to-optimal-a-review-of-all-solutions> |

## Problem

Given a string s and a dictionary of strings wordDict, return true if s can be segmented into a space-separated sequence of one or more dictionary words. Note that the same word in the dictionary may be reused multiple times in the segmentation.

```text
Input: s = "leetcode", wordDict = ["leet","code"]
```

Output: true Explanation: Return true because "leetcode" can be segmented as "leet code".

https://leetcode.com/problems/word-break/discuss/43886/Evolve-from-brute-force-to-optimal-a-review-of-all-solutions

## 推荐算法

**用前缀动态规划记录切点，从可达位置沿词典树找下一个词**

切点 i 可达，表示前 i 个字符能恰好拆完。从 i 开始沿词典树连续读字符，每遇到一个完整单词就能标记新的切点。遇到词尾仍要继续尝试更长的词，不能只取最短或最长的匹配。词典不删词，所以同一个词能反复使用。

设串长 n，词典总字符数加词数为 D，最长词长为 L。时间平均 O(D + n(1 + min(n, L)))，词典树和可达表共占 O(D + n) 空间。

## 伪代码

```text
若原串为空，按至少使用一个词的要求，返回词典是否包含空串
把每个词逐字符插入词典树，标出词尾
只把切点 0 标为可达
从左到右枚举每个可能的起点 i：
    若切点 i 不可达，跳过
    从树根出发，依次读取原串从 i 开始的字符：
        若没有对应的子节点，停止尝试这个起点
        进入子节点，若它是词尾，将当前字符之后的切点标为可达
返回串尾切点是否可达
```

## Solution

```java
import java.util.*;

class Solution {
    private static class Node {
        Map<Character, Node> next = new HashMap<>();
        boolean word;
    }

    public boolean wordBreak(String s, List<String> wordDict) {
        if (s.isEmpty()) return wordDict.contains("");
        Node root = new Node();
        for (String word : wordDict) {
            Node node = root;
            for (int i = 0; i < word.length(); i++) {
                node = node.next.computeIfAbsent(word.charAt(i), c -> new Node());
            }
            node.word = true;
        }
        boolean[] reachable = new boolean[s.length() + 1];
        reachable[0] = true;
        for (int i = 0; i < s.length(); i++) {
            if (!reachable[i]) continue;
            Node node = root;
            for (int j = i; j < s.length(); j++) {
                node = node.next.get(s.charAt(j));
                if (node == null) break;
                if (node.word) reachable[j + 1] = true;
            }
        }
        return reachable[s.length()];
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {    
      return wordBreak(0,s,new HashSet(wordDict));   
    }
    private boolean wordBreak(int p, String s, Set<String> dict){
        int n=s.length();
        if(p==n) {
            return true;
        }
        for(int i=p+1;i<=n;i++) {
            if(dict.contains(s.substring(p,i)) && wordBreak(i,s,dict)) {
                return true;
            }
        }
        return false;
    }
 }

// DFS + Memoization
class Solution {
  Boolean[] mem;

  public boolean wordBreak(String s, List<String> wordDict) {
    mem = new Boolean[s.length()];
    return wordBreak(0,s,new HashSet<String>(wordDict));
  }
  private boolean wordBreak(int p, String s, Set<String> dict){
    int n=s.length();
    if(p==n) {
        return true;
    }
    if(mem[p]!=null) {
        return mem[p];
    }
    for(int i=p+1;i<=n;i++) {
        if(dict.contains(s.substring(p,i)) && wordBreak(i,s,dict)) { 
            return mem[p]=true;
        }
    }
    return mem[p]=false;
  }
}
```
