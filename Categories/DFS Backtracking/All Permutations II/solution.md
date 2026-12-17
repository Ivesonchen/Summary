# All Permutations II

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |
| Group | 1 - Basic |

## Problem

Given a string with possible duplicate characters, return a list with all permutations of the characters.

**Examples**

```text
Set = “abc”, all permutations are [“abc”, “acb”, “bac”, “bca”, “cab”, “cba”]
Set = "aba", all permutations are ["aab", "aba", "baa"]
Set = "", all permutations are [""]
Set = null, all permutations are []
```

## 推荐算法

**排序后让相同字符按下标顺序进入排列**

每层从所有未使用的位置里挑一个填入下一位。如果前一个相同字符还没用，先选后一个只是交换了两份相同字符的身份，会产生重复结果。反之，前一个已经在路径里时，当然可以再用一份。返回时只释放本层挑中的下标。

设 n 为字符数，P 为搜索到的不同前缀数（含完整排列），U 为答案数。时间 O(n log(n+1)+(n+1)P)，额外空间 O(n+1)，输出空间 O((n+1)U)。

## 伪代码

```text
若输入为 null，返回空列表；否则把字符码点排序并建立使用标记
从空前缀开始填第 0 位
填位(pos)：
    若已填满，保存整个排列并返回；空串也在此保存
    依次查看每个下标 i：
        若已用，或前一个字符相同却还没用，跳过
        标记 i，把它的字符写入 pos，再填下一位
        取消 i 的标记，让后续分支重新使用它
返回去重后的排列
```

## Solution

```java
import java.util.*;

class Solution {
    public List<String> permutations(String input) {
        List<String> result = new ArrayList<>();
        if (input == null) return result;
        int[] letters = input.codePoints().toArray();
        Arrays.sort(letters);
        fill(letters, new boolean[letters.length], new int[letters.length], 0, result);
        return result;
    }

    private void fill(int[] letters, boolean[] used, int[] path, int pos, List<String> result) {
        if (pos == path.length) {
            result.add(new String(path, 0, path.length));
            return;
        }
        for (int i = 0; i < letters.length; i++) {
            if (used[i]) continue;
            if (i > 0 && letters[i] == letters[i - 1] && !used[i - 1]) continue;
            used[i] = true;
            path[pos] = letters[i];
            fill(letters, used, path, pos + 1, result);
            used[i] = false;
        }
    }
}
```

## 原有笔记与解法

### 原始笔记

The difficulty is to handle the duplicates.

```text
With inputs as [1a, 1b, 2a],
If we don't handle the duplicates, the results would be: [1a, 1b, 2a], [1b, 1a, 2a]...,
```

so we must make sure 1a goes before 1b to avoid duplicates

```text
By using nums[i-1]==nums[i] && !used[i-1], we can make sure that 1b cannot be choosed before 1a
```

```text
sort + input[i] == input[i - 1] && !visited[i-1]    用来处理duplicate的情况  只能
不能只用used[i] true or false 来判断  因为duplicates顺序问题会导致最终的答案中 会有重复的排列(尽管duplicates顺序不一样)
```

Another explanation for why both

1. if(i > 0 && nums[i] == nums[i - 1] && !use[i - 1]) continue;
and

2. if(i > 0 && nums[i] == nums[i - 1] && use[i - 1]) continue;
work is given below:

The problem for Permutation II is that different orders of duplicates should only be considered as one permutation. In other words, you should make sure that when these duplicates are selected, there has to be one fixed order.

Now take a look at code 1 and 2.

Code 1 makes sure when duplicates are selected, the order is ascending (index from small to large). However, code 2 means the descending order.

### 原始代码（仅供对照）

```java
public class Solution {
    public List<String> permutations(String input) {
      // Write your solution here
      List<String> res = new ArrayList<>();
      if(input == null) return res;
      if(input.length() == 0) {
        res.add("");
        return res;
      }
      char[] inputArray = input.toCharArray();
      Arrays.sort(inputArray);
  
      dfs(res, new StringBuilder(), inputArray, new boolean[inputArray.length]);
  
      return res;
    }
  
    public void dfs(List<String> res, StringBuilder sb, char[] input, boolean[] visited){
      if(sb.length() == input.length){
        res.add(sb.toString());
        return;
      }
  
      for(int i = 0; i < input.length; i++){
        if(visited[i] || i > 0 && input[i] == input[i - 1] && !visited[i-1]) continue;
  
        visited[i] = true;
        sb.append(input[i]);
        dfs(res, sb, input, visited);
        visited[i] = false;
        sb.deleteCharAt(sb.length() - 1);
      }
    }
  }
```
