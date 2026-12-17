# Factor Combinations

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |
| Group | 2 - Medium |

## Problem

Given an integer number, return all possible combinations of the factors that can multiply to the target number.

**Example**

- Give A = 24

- since 24 = 2 x 2 x 2 x 3

```text
              = 2 x 2 x 6

              = 2 x 3 x 4

              = 2 x 12

              = 3 x 8

              = 4 x 6
```

- your solution should return

```text
{ { 2, 2, 2, 3 }, { 2, 2, 6 }, { 2, 3, 4 }, { 2, 12 }, { 3, 8 }, { 4, 6 } }
```

- note: duplicate combination is not allowed.

## 推荐算法

**枚举较小的因子，保存因子对后再拆商**

把因子按非降顺序排列。若剩余乘积 m 还能拆成至少两个因子，最小因子不会超过 √m。每找到一个因子 d，先用 d 和 m÷d 补完一组答案，再尝试把商拆得更细。下一层从 d 开始，允许重复因子，但不会生成顺序颠倒的组合。

设目标为 N，答案有 U 组，总长度为 S。每次成功拆分产生一组答案，时间上界 O((U+1)√N+S)，路径和递归栈占 O(log(N+1)) 额外空间，输出占 O(S) 空间。

## 伪代码

```text
从空路径开始，调用拆分(目标, 2)
拆分(m, 最小因子)：
    枚举从最小因子到 √m 的整数 d：
        若 d 不能整除 m，跳过
        依次加入 d 和商 m÷d，保存路径副本
        移除商，保留 d，调用拆分(m÷d, d)
        返回后移除 d
返回所有至少含两个因子的组合
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<Integer>> combinations(int target) {
        List<List<Integer>> result = new ArrayList<>();
        split(target, 2, new ArrayList<>(), result);
        return result;
    }

    private void split(int m, int start, List<Integer> path, List<List<Integer>> result) {
        for (int d = start; d <= m / d; d++) {
            if (m % d != 0) continue;
            path.add(d);
            path.add(m / d);
            result.add(new ArrayList<>(path));
            path.remove(path.size() - 1);
            split(m / d, d, path, result);
            path.remove(path.size() - 1);
        }
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public List<List<Integer>> combinations(int target) {
      // Write your solution here
      List<List<Integer>> res = new ArrayList<>();
  
      dfs(res, new ArrayList<>(), target, 2);
  
      return res;
    }
  
    public void dfs(List<List<Integer>> res, List<Integer> list, int target, int start){
      if(target == 1 && list.size() > 1){       //size > 1   确保了 不存在 [24] 这样的单个factor 的情况
        res.add(new ArrayList<>(list));
        return;
      }
  
      for(int i = start; i <= target; i++){     // 这里必须包含上target  因为target 在缩小  有可能 新的 start 直接等于 target
        if(target % i != 0) continue;
  
        list.add(i);
        dfs(res, list, target / i, i);          //  这里 target / i 变为新的 target i 变为新的start [1]
        list.remove(list.size() - 1);
      }
    }
  }

  /**
   * 
   * [1]  2 2 2 3  可以      2 3 2 2 是不需要出现的   发现结果都 是 非递减 序列
   */
```
