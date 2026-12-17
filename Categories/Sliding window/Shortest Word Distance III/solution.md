# Shortest Word Distance III

| Field | Value |
| --- | --- |
| Category | Sliding window |
| Group | 1 - Basic |

## Problem

This is a follow up of Shortest Word Distance. The only difference is now word1 could be the same as word2.

Given a list of words and two words word1 and word2, return the shortest distance between these two words in the list.

word1 and word2 may be the same and they represent two individual words in the list.

For example,

```text
Assume that words = ["practice", "makes", "perfect", "coding", "makes"].
```

Given word1 = “makes”, word2 = “coding”, return 1. Given word1 = "makes", word2 = "makes", return 3.

**Note**

- You may assume word1 and word2 are both in the list.

## 推荐算法

**只比较相邻的两次目标词命中**

略过无关词后，最短的一对必定相邻。若中间还有一次命中，它能和某个端点组成更近的一对。目标相同时，比较同一个词相邻两次出现的位置。先计算距离再覆盖旧位置，避免把一个位置和自己配对。

设有 n 个词、共 L 个字符。时间 O(n + L)，若单词比较为常数时间则为 O(n)，额外空间 O(1)。

## 伪代码

```text
判断两个目标词是否相同
上次命中位置 ← 未出现，最短距离 ← 无穷大
依次检查原列表的每个位置 i：
    若这个词既不是 word1 也不是 word2，跳过
    若已有上次命中，且两个目标相同或两次命中的词不同：
        用 i − 上次命中位置更新最短距离
    上次命中位置 ← i
返回最短距离
```

## Solution

```java
class Solution {
    public int shortestWordDistance(String[] words, String word1, String word2) {
        boolean same = word1.equals(word2);
        int previous = -1, best = Integer.MAX_VALUE;
        for (int i = 0; i < words.length; i++) {
            if (!word1.equals(words[i]) && !word2.equals(words[i])) continue;
            if (previous >= 0 && (same || !words[previous].equals(words[i]))) {
                best = Math.min(best, i - previous);
            }
            previous = i;
        }
        return best;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int shortestWordDistance(String[] words, String word1, String word2) {
      // Write your solution here
      int indexWord1 = -1;
      int indexWord2 = -1;
      boolean flag = word1.equals(word2);
  
      int distance = Integer.MAX_VALUE;
      for (int i = 0; i < words.length; i++) {
          if (words[i].equals(word1)) {
              if(flag){ // 如果两个词相同   则只更新一个index       因为index2之后还会更新一次 相当于排除了之后那个word2的判断
                indexWord1 = indexWord2;
                indexWord2 = i;
              } else {
                indexWord1 = i;
              }
          }
          
          if (words[i].equals(word2)) {
              indexWord2 = i;
          }
          if (indexWord1 >= 0 && indexWord2 >= 0) {
              distance = Math.min(distance, Math.abs(indexWord2 - indexWord1));
          }
      }
      return distance;
    }
  }
```
