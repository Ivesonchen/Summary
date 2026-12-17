# All Valid Permutations Of Parentheses I

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |
| Group | 2 - Medium |

## Problem

Given N pairs of parentheses “()”, return a list with all the valid permutations.

**Assumptions**

- N > 0

**Examples**

```text
N = 1, all valid permutations are ["()"]
N = 3, all valid permutations are ["((()))", "(()())", "(())()", "()(())", "()()()"]
```

## 推荐算法

**逐位放括号，始终保证右括号不多于左括号**

每层只能再放一个括号。左括号没放满 n 个就能放，右括号则必须有尚未配对的左括号才能放。这样不会生成以右括号开头或中途无法配对的前缀。两种选择各自返回后都要恢复前缀。

设 Cₙ 为第 n 个卡塔兰数，即合法串数。时间和输出空间均为 O(n·Cₙ)，前缀与递归栈另占 O(n) 空间。

## 伪代码

```text
若 n ≤ 0，返回空列表；否则从空串和两个零计数开始
生成(已放左数, 已放右数)：
    若右括号已放 n 个，保存当前串并返回
    若左括号还没放满：
        追加 '('，左数加 1 递归，回来后删掉它
    若右数小于左数：
        追加 ')'，右数加 1 递归，回来后删掉它
返回全部合法串
```

## Solution

```java
import java.util.*;

class Solution {
    public List<String> validParentheses(int n) {
        List<String> result = new ArrayList<>();
        if (n > 0) build(n, 0, 0, new StringBuilder(), result);
        return result;
    }

    private void build(int n, int open, int close, StringBuilder path, List<String> result) {
        if (close == n) {
            result.add(path.toString());
            return;
        }
        if (open < n) {
            path.append('(');
            build(n, open + 1, close, path, result);
            path.setLength(path.length() - 1);
        }
        if (close < open) {
            path.append(')');
            build(n, open, close + 1, path, result);
            path.setLength(path.length() - 1);
        }
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public List<String> validParentheses(int n) {
      // Write your solution here
      List<String> res = new ArrayList<>();
      if(n == 0) return res;
  
      dfs(res, new StringBuilder(), n, n);
  
      return res;
    }
  
    public void dfs(List<String> res, StringBuilder sb, int left, int right){
      if(left == 0 && right == 0){
        res.add(sb.toString());
        return;
      } else if (left < 0 || right < 0){
        return;
      }
  
      sb.append("(");
      dfs(res, sb, left - 1, right);
      sb.deleteCharAt(sb.length() - 1);
  
      if(left < right){                         // 不能一对一的那个left 还没出现 right 就先出现了
        sb.append(")");
        dfs(res, sb, left, right - 1);
        sb.deleteCharAt(sb.length() - 1);
      }
    }
  }
  
public class Solution {
  public List<String> validParentheses(int n) {
    List<String> res = new ArrayList<>()

    if(n == 0) return res;

    dfs(res, new StringBuilder(), n, n);

    return res;
  }

  public void dfs (List<String> res, StringBuilder sb, int left, int right){
    if(left == 0 && right == 0) {
      res.add(sb.toString());
      return;
    }

    if(left > 0) {
      sb.append("(")
      dfs(res, sb, left - 1, right);
      sb.deleteCharAt(sb.length() - 1);
    }

    if(right > 0 && left < right) {
      sb.append(")");
      dfs(res, sb, left, right - 1)
      sb.deleteCharAt(sb.length() - 1);
    }
  }
}
```
