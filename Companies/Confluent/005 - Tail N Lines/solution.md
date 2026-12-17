# Tail N Lines

| Field | Value |
| --- | --- |
| Company | Confluent |
| Difficulty | EASY |
| Topics | QUEUE, SLIDING_WINDOW |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/confluent/coding-questions/677c6ae45cbaff553b53b06b/practice?questionId=677c6cdc5cbaff553b53b06c |

## Problem

Design and implement a function that replicates the behavior of the Linux `tail -n` command.  Given a large file represented as a list of strings, efficiently retrieve the last `n` lines. If the file contains fewer than `n` lines, return all of them.

Assume the file contains millions of lines, and your solution should use minimal space.

**Constraints:**
- The number of lines in the file can be up to 10<sup>7</sup>.
- 1 <= n <= 10<sup>6</sup>

**Example 1:**
> **Input:** lines = ["This is the first line","This is the second line","This is the third line","This is the fourth line","This is the fifth line"], n = 3
> **Output:** ["This is the third line", "This is the fourth line", "This is the fifth line"]
> **Explanation:** Only the last 3 lines of the file are returned in the original order.

**Example 2:**
> **Input:** lines = ["This is the first line","This is the second line","This is the third line","This is the fourth line","This is the fifth line"], n = 10
> **Output:** ["This is the first line","This is the second line","This is the third line","This is the fourth line","This is the fifth line"]

**Example 3:**
> **Input:** lines = ["This is the first line","This is the second line","","",""], n = 4
> **Output:** ["This is the second line","","",""]

## 推荐算法

**用定长队列留住最近读到的 n 行**

读入新行时，如果队列已有 n 行，最早那行之后一定已有 n 行，不再可能属于文件末尾的 n 行。先删最早一行再加新行，队列中始终是已经读取的内容的末段，顺序也没有改变。

设文件共 m 行。扫描及复制结果的时间 O(m)，队列和输出的空间 O(min(m, n))，只保存行引用。

## 伪代码

```text
准备一个空的先进先出队列
从头到尾逐行读取文件内容
    如果队列里已有 n 行，先移走队首
    把新读的这一行加入队尾
读完后按队首到队尾的顺序复制并返回，行数不足 n 时保留所有行
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<String> tailN(String[] lines, int n) {
        Queue<String> queue = new LinkedList<>();

        // Add lines to the queue, maintaining size n
        for (String line : lines) {
            if (queue.size() == n) {
                queue.poll(); // Remove the oldest line when the queue is full
            }
            queue.offer(line); // Add the current line
        }

        return new ArrayList<>(queue);
    }
}
```

## Signature

```java
public List<String> tailN(String[] lines, int n)
```

## Test cases

**Case 1**

```
Input:    lines = ["This is the first line", "This is the second line", "This is the third line", "This is the fourth line", "This is the fifth line"]
Input:    n = 3
Expected: ["This is the third line", "This is the fourth line", "This is the fifth line"]
```

**Case 2**

```
Input:    lines = ["This is the first line", "This is the second line", "This is the third line", "This is the fourth line", "This is the fifth line"]
Input:    n = 10
Expected: ["This is the first line", "This is the second line", "This is the third line", "This is the fourth line", "This is the fifth line"]
```

**Case 3**

```
Input:    lines = ["This is the first line", "This is the second line", "", "", ""]
Input:    n = 4
Expected: ["This is the second line", "", "", ""]
```
