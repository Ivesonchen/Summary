# Shortest Word Distance I

| Field | Value |
| --- | --- |
| Category | Sliding window |
| Group | 1 - Basic |

## Problem

Given a list of words and two words word1 and word2, return the shortest distance between these two words in the list.

For example,

```text
Assume that words = ["practice", "makes", "perfect", "coding", "makes"].
```

Given word1 = “coding”, word2 = “practice”, return 3. Given word1 = "makes", word2 = "coding", return 1.

**Note**

- You may assume that word1 does not equal to word2, and word1 and word2 are both in the list.

## 推荐算法

**分别记录两个不同单词最近一次出现的位置**

固定一对位置中靠右的那个，左边最近的另一个目标词一定给出最小距离。遇到目标词时只需更新它的最近位置，较早的同词位置不会再有优势。距离是下标之差，不是中间隔开的单词数。

设有 n 个词、共 L 个字符。计入字符串比较的时间为 O(n + L)，把单词比较视作常数时为 O(n)，额外空间 O(1)。

## 伪代码

```text
两个最近位置都设为未出现，最短距离设为无穷大
逐个读入下标 i 处的单词：
    若是第一个目标词，更新它的最近位置为 i
    若是第二个目标词，更新它的最近位置为 i
    其余单词直接跳过
    若两个位置都已知，用其差的绝对值更新最短距离
返回最短距离
```

## Solution

```java
class Solution {
    public int shortestDistance(String[] words, String word1, String word2) {
        int first = -1, second = -1, best = Integer.MAX_VALUE;
        for (int i = 0; i < words.length; i++) {
            if (word1.equals(words[i])) first = i;
            else if (word2.equals(words[i])) second = i;
            else continue;
            if (first >= 0 && second >= 0) {
                best = Math.min(best, Math.abs(first - second));
            }
        }
        return best;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int shortestDistance(String[] words, String word1, String word2) {
      // Write your solution here
        int indexWord1 = -1;
        int indexWord2 = -1;
        int distance = Integer.MAX_VALUE;
        for (int i = 0; i < words.length; i++) {
            if (words[i].equals(word1)) {
                indexWord1 = i;
            } else if (words[i].equals(word2)) {
                indexWord2 = i;
            }
            if (indexWord1 >= 0 && indexWord2 >= 0) {
                distance = Math.min(distance, Math.abs(indexWord2 - indexWord1));
            }
        }
        return distance;
    }
}

/**
    Thoughts:
    For word A and B.
    At one time, A can only be most close to two possible B's from left or right.
    For the current A, left-B is known and right-B is unkown, but will encounter in the future.
    Therefore, we always only have to keep the two index: indexA, indexB updated and always try to calculate the latest amount the two.
    This is quite Greedy.
    O(n)
*/
```
