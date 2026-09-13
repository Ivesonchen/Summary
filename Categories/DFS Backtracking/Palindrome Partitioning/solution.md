# Palindrome Partitioning

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |

## Problem

Given a string s, partition it such that every substring of the partition is a palindrome. Return all possible palindrome partitionings.

```text
Example: s = "aab" -> [["a","a","b"],["aa","b"]]
```

思路：DFS + 回溯。递归树的每一层决定"从 startIndex 开始切多长的一刀"。

```text
只有当 s[startIndex..end] 本身是回文时这一刀才合法，否则剪枝。
```

切完之后从 end + 1 继续递归，走到字符串末尾就收获一个完整方案。 回溯时把刚加进去的那段移除，恢复现场。

```text
先用 DP 预处理出 isPalindrome[i][j]，把每次 O(n) 的回文判断降到 O(1)。
```

Time  O(n * 2^n) worst case - up to 2^(n-1) partitions, each costing O(n) to copy. Space O(n^2) for the palindrome table plus O(n) recursion depth.

## Solution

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
