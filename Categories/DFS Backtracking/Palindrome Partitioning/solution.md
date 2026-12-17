# Palindrome Partitioning

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |

## Problem

Given a string s, partition it such that every substring of the partition is a palindrome. Return all possible palindrome partitionings.

```text
Example: s = "aab" -> [["a","a","b"],["aa","b"]]
```

## 推荐算法

**先填回文表，再从左到右选择每一刀的终点**

两端字符相同且内部也是回文，整段才是回文。让起点从后往前移动，检查内部时就能直接查表。回溯的每层固定下一段的起点，只尝试回文段的终点。到达串尾才代表每个字符都恰好用了一次。

设串长 n。含预处理、取子串和复制结果，最坏时间 O(n²+n·2^n)，回文表和递归路径占 O(n²+n) 额外空间，输出至多占 O(n·2^n) 空间。

## 伪代码

```text
从后往前枚举起点 i，从 i 往后枚举终点 j：
    回文[i,j] ← 两端相等 且 (长度不超过 2 或 回文[i+1,j−1])
从下标 0 开始切分
切分(起点)：
    若起点到达串尾，保存当前分段列表的副本并返回
    逐个尝试从起点到末尾的终点 j：
        如果这段不是回文，跳过
        加入这段子串，递归切分(j+1)
        取出刚加的子串，改试更长的一段
返回所有切分
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<String>> partition(String s) {
        int n = s.length();
        boolean[][] palindrome = new boolean[n][n];
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                palindrome[i][j] = s.charAt(i) == s.charAt(j)
                        && (j - i < 2 || palindrome[i + 1][j - 1]);
            }
        }
        List<List<String>> result = new ArrayList<>();
        cut(s, 0, palindrome, new ArrayList<>(), result);
        return result;
    }

    private void cut(String s, int start, boolean[][] palindrome, List<String> parts,
                     List<List<String>> result) {
        if (start == s.length()) {
            result.add(new ArrayList<>(parts));
            return;
        }
        for (int end = start; end < s.length(); end++) {
            if (!palindrome[start][end]) continue;
            parts.add(s.substring(start, end + 1));
            cut(s, end + 1, palindrome, parts, result);
            parts.remove(parts.size() - 1);
        }
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：DFS + 回溯。递归树的每一层决定"从 startIndex 开始切多长的一刀"。

```text
只有当 s[startIndex..end] 本身是回文时这一刀才合法，否则剪枝。
```

切完之后从 end + 1 继续递归，走到字符串末尾就收获一个完整方案。 回溯时把刚加进去的那段移除，恢复现场。

```text
先用 DP 预处理出 isPalindrome[i][j]，把每次 O(n) 的回文判断降到 O(1)。
```

Time  O(n * 2^n) worst case - up to 2^(n-1) partitions, each costing O(n) to copy. Space O(n^2) for the palindrome table plus O(n) recursion depth.

### 原始代码（仅供对照）

```java
public class Solution {
    public List<List<String>> partition(String s) {
        int length = s.length();

        // isPalindrome[i][j] == true when s[i..j] reads the same both ways.
        boolean[][] isPalindrome = new boolean[length][length];
        for (int start = length - 1; start >= 0; start--) {
            for (int end = start; end < length; end++) {
                if (s.charAt(start) == s.charAt(end)
                        && (end - start < 2 || isPalindrome[start + 1][end - 1])) {
                    isPalindrome[start][end] = true;
                }
            }
        }

        List<List<String>> allPartitions = new ArrayList<>();
        List<String> currentPartition = new ArrayList<>();
        collectPartitions(s, 0, isPalindrome, currentPartition, allPartitions);
        return allPartitions;
    }

    private void collectPartitions(String s, int startIndex, boolean[][] isPalindrome,
                                   List<String> currentPartition,
                                   List<List<String>> allPartitions) {
        if (startIndex == s.length()) {
            allPartitions.add(new ArrayList<>(currentPartition));
            return;
        }

        for (int end = startIndex; end < s.length(); end++) {
            if (!isPalindrome[startIndex][end]) {
                continue;
            }
            currentPartition.add(s.substring(startIndex, end + 1));
            collectPartitions(s, end + 1, isPalindrome, currentPartition, allPartitions);
            currentPartition.remove(currentPartition.size() - 1);
        }
    }
}
```
