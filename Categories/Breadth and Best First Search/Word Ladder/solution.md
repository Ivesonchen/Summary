# Word Ladder

| Field | Value |
| --- | --- |
| Category | Breadth and Best First Search |

## Problem

```text
Input: beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]
```

Output: 5

```text
Explanation: One shortest transformation sequence is "hit" -> "hot" -> "dot" -> "dog" -> cog", which is 5 words long.
```

## 推荐算法

**把单词当作顶点，逐位换字母做分层 BFS**

一条边表示只改一个小写字母且新词在词典里。BFS 第一次找到某词时用的步数最少，所以把它从未访问词典中删掉即可。题目数的是单词数，起点占 1 个。每试完一个位置都要还原字母，避免一次改了两位。

词典有 N 个长度为 L 的词。新建并哈希字符串要 O(L)，平均时间 O(26(N+1)L²)，集合、队列和临时字符串占 O((N+1)L) 额外空间。

## 伪代码

```text
若起点就是终点，返回 1；否则若终点不在词典中，返回 0
把起点从未访问集合删去并入队，当前词数 ← 1
当队列不空：
    固定本层大小，逐个取出这一层的单词
        对每个位置，记下原字母：
            依次改成其他小写字母：
                若新词不在未访问集合就跳过，否则把它从集合删除
                若是终点，返回当前词数 + 1，否则入队
            试完该位置的所有字母后还原原字母
    当前词数加 1
返回 0
```

## Solution

```java
import java.util.*;

class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if (beginWord.equals(endWord)) return 1;
        Set<String> unused = new HashSet<>(wordList);
        if (!unused.contains(endWord)) return 0;
        unused.remove(beginWord);
        Queue<String> queue = new ArrayDeque<>();
        queue.add(beginWord);
        int length = 1;
        while (!queue.isEmpty()) {
            for (int left = queue.size(); left > 0; left--) {
                char[] word = queue.remove().toCharArray();
                for (int i = 0; i < word.length; i++) {
                    char old = word[i];
                    for (char ch = 'a'; ch <= 'z'; ch++) {
                        if (ch == old) continue;
                        word[i] = ch;
                        String next = new String(word);
                        if (!unused.remove(next)) continue;
                        if (next.equals(endWord)) return length + 1;
                        queue.add(next);
                    }
                    word[i] = old;
                }
            }
            length++;
        }
        return 0;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
  public int ladderLength(String beginWord, String endWord, List<String> wordList) {
      Set<String> set = new HashSet<>(wordList);
      Queue<String> queue = new LinkedList<>();
      queue.add(beginWord);
      // COUNT NUMBER OF WORDS TRANSFORMED
      int count = 1;
      while (!queue.isEmpty()) {
          int size = queue.size();
          // FOR ALL WORDS THIS ROUND
          for (int i = 0; i < size; i++) {
              char[] current = queue.poll().toCharArray();
              // TRAVERSE CURRENT WORD
              for (int j = 0; j < current.length; j++) {
                  char tmp = current[j];
                  // CHANGE ONE LETTER AT A TIME 
                  for (char c = 'a'; c <= 'z'; c++) {
                      current[j] = c;
                      String next = new String(current);
                      // WHEN NEXT WORD IS IN THE SET
                      if (set.contains(next)) {
                          if (next.equals(endWord)) return count + 1;
                          queue.add(next);
                          set.remove(next);
                      }
                  }
                  // HAVE TO UNDO FOR NEXT CHANGE OF LETTER
                  current[j] = tmp;
              }
          }
          // THIS ROUND ENDS WITH ONE LETTER CHANGED
          count++;
      }
      return 0;
  }
}
```
