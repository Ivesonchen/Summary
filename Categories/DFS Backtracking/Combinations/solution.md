# Combinations

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |
| Group | 1 - Basic |

## Problem

Given two integers n and k, return all possible combinations of k numbers out of 1 ... n.

#### DFS, Backtracking
- for loop, recursive (dfs).
- 每个item用一次, 下一个level dfs(index + 1)
- Combination DFS. 画个图想想. 每次从1~n里面pick一个数字i
- 因为下一层不能重新回去 [0~i]选，所以下一层recursive要从i+1开始选。

## 推荐算法

**按递增顺序选 k 个数，给剩余位置留够候选**

每层选定组合中的下一个数 x，下一层只看比 x 大的数。若还需选 r 个数，连 x 自己在内至少要有 r 个候选，所以 x 最大只能到 n−r+1。这样每条保留下来的路径都能补成完整组合。

令 U = C(n,k)。每个答案经过 k 层，含复制的时间和输出空间均为 O((k+1)U)，路径和调用栈另占 O(k+1) 空间。

## 伪代码

```text
若 n ≤ 0 或 k 不在 0 到 n 之间，返回空列表
从数字 1 开始，还需选 k 个数
选择(起点, r)：
    若 r 为 0，保存路径副本并返回
    枚举从起点到 n−r+1 的每个数 x：
        加入 x，调用选择(x+1, r−1)
        删去末尾的 x，改试更大的数
返回全部组合
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        if (n <= 0 || k < 0 || k > n) return result;
        choose(1, n, k, new ArrayList<>(), result);
        return result;
    }

    private void choose(int start, int n, int remaining, List<Integer> path,
                        List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int x = start; x <= n - remaining + 1; x++) {
            path.add(x);
            choose(x + 1, n, remaining - 1, path, result);
            path.remove(path.size() - 1);
        }
    }
}
```

## 原有笔记与解法

### 原始笔记

Given two integers n and k, return all possible combinations of k numbers out of 1 ... n.

**Example**

- Input: n = 4, k = 2

**Output**

```text
[
  [2,4],
  [3,4],
  [2,3],
  [1,2],
  [1,3],
  [1,4],
]
```

dfs, for loop, track index, track size of list. once size met, add to result, also no need to further dfs. dfs: result,list, index, k, n

### 原始代码（仅供对照）

```java
public class Solution {
    public List<List<Integer>> combine(int n, int k) {
      // Write your solution here
      List<List<Integer>> res = new ArrayList<>();
      List<Integer> list = new ArrayList<>();
      if(n <= 0) return res;
      if(k <= 0){
        res.add(list);
        return res;
      }
      dfs(res, list, 1, n, k);
  
      return res;
    }
  
    public void dfs(List<List<Integer>> res, List<Integer> list, int depth, int n, int k){
      if(k == 0) {
        res.add(new ArrayList<>(list));
        return;
      }
  
      for(int i = depth; i <= n; i ++){
        list.add(i);
        dfs(res, list, i + 1, n, k - 1);
        list.remove(list.size() - 1);
      }
    }
}

// 利用depth + 1  做成 不回头的选组合  所以不出现 [1, 3] 和 [3, 1] 这种重复的组合
// 另一种 backtracking 的方法
public void dfs(List<List<Integer>> res, List<Integer> list, int depth, int n, int k){
    if(list.size() == k){
        res.add(new ArrayList<>(list));
        return;
    }

    if(depth > n) return;// 在 depth 增加之前 给停掉 (不能提高到 check size 之前, 因为需要 check size 这个动作来作为 叶子节点 处理list结果)

    // 选这个数字
    list.add(depth);
    dfs(res, list, depth + 1, n, k);
    list.remove(list.size() - 1);

    // 不选这个数字
    dfs(res, list, depth + 1, n, k);
}
```
