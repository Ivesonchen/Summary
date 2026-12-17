# Combination Sum I

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |
| Group | 2 - Medium |

## Problem

time: O(n!)
space: O(n!)

给一串数字candidates (no duplicates), 和一个target.

找到所有unique的 组合(combination) int[], 要求每个combination的和 = target.

注意: 同一个candidate integer, 可以用任意多次.

#### DFS, Backtracking
- 考虑input: 没有duplicate, 不需要sort
- 考虑重复使用的规则: 可以重复使用, 那么for loop里面dfs的时候, 使用curr index i
- the result is trivial, save success list into result.

##### Time complexity for Combination (reuse-candidate)
- at each level dfs, we have the index as starting point:
- if we are at `index=0, we can have n child dfs() options via for loop`;
- if at `index=1, we will have (n-1) dfs options via for loop`.
- Consider it as the `pick/not-pick` problem, where the difference is you can pick `x` times at each index rather than only 2 times.
- Overall, we will multiply the # of possibilities: n * (n - 1) * (n - 2) ... * 1 = n! => `O(n!)`

##### Combination DFS 思想
- 在每个index上面都要面临: `pick/not pick的选择`, 用for loop over index + backtracking 实现 picks.
- 每次pick以后, 就生成一条新的routine, from this index
- 下一个level的dfs从这个index开始, 对后面(或者当下/if allow index reuse) 进行同样的 pick/not pick 的选择
- 注意1: 每个level dfs 里面, for loop 里会有 end condition: 就不必要dfs下去了.
- 注意2: Backtracking在success case && dfs case 后都要做, 因为backtrack 是为了之前上一层dfs.

## 推荐算法

**按非降顺序选正整数，选完仍从当前下标开始**

每层决定再用哪个候选数补足差额。选了下标 i 后继续从 i 搜索，既能重复用它，又不会把 2、3 和 3、2 当成不同组合。排序后遇到大于差额的数就能停止。这种无限复用的搜索要求候选数为正，否则差额可能永远不减。

设 n 为候选数个数，D 为目标值除以最小候选数的下取整，P 为访问的前缀数，S 为答案中的元素总数。候选值互异时，时间 O(n log(n+1)+P+S)，副本、路径和递归栈占 O(n+D) 额外空间，输出占 O(S) 空间。

## 伪代码

```text
若候选数组缺失、为空或目标不为正，返回空列表
将副本排序，若有非正候选数则报错
从下标 0 和完整目标开始凑数
凑数(起点, 差额)：
    若差额为 0，保存路径副本并返回
    从起点往后选下标 i，遇到大于差额的数就结束本层
        追加候选值 x，调用凑数(i, 差额−x)
        移除路径末尾的 x，再试下一个候选
返回所有组合
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        if (candidates == null || candidates.length == 0 || target <= 0) return result;
        int[] a = candidates.clone();
        Arrays.sort(a);
        if (a[0] <= 0) throw new IllegalArgumentException("Candidates must be positive");
        search(a, 0, target, new ArrayList<>(), result);
        return result;
    }

    private void search(int[] a, int start, int remaining, List<Integer> path,
                        List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i < a.length; i++) {
            if (a[i] > remaining) break;
            path.add(a[i]);
            search(a, i, remaining - a[i], path, result);
            path.remove(path.size() - 1);
        }
    }
}
```

## 原有笔记与解法

### 原始笔记

- one item can be picked for multiple times:
- use dfs, for loop to aggregate candidates
- do target - val to track, and when target == 0, that’s a solution
- dfs(curr index i), instead of (i + 1): allows reuse of item

### 原始代码（仅供对照）

```java
class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        if (validate(candidates, target)) return result;

        dfs(result, new ArrayList<>(), candidates, 0, target);
        return result;
    }

    // for loop, where dfs is performed
    private void dfs(List<List<Integer>> result, List<Integer> list, int[] candidates, int index, int target) {
        for (int i = index; i < candidates.length; i++) {
            int value = candidates[i];
            list.add(value);
            if (target == value) result.add(new ArrayList<>(list)); // one closure
            else if (target - value > 0) dfs(result, list, candidates, i, target - value);
            list.remove(list.size() - 1); // backtrack
        }
    }

    private boolean validate(int[] candidates, int target) {
        return candidates == null || candidates.length == 0 || target <= 0;
    }
}

/**
 * more clear dfs template 
 * 
  public void dfs(List<List<Integer>> res, List<Integer> list, int index, int[] candidates, int target){
    if(target == 0){
      res.add(new ArrayList<>(list));
      return;
    }

    ?? else if(target < 0) return;  another option

    for(int i = index; i < candidates.length; i++){
      if(target - candidates[i] < 0) continue; 
      list.add(candidates[i]);
      dfs(res, list, i, candidates, target - candidates[i]);
      list.remove(list.size() - 1);
    }
  }
 */

/**
 *      1  2  3  4  5
        i
        i->
           i->
 */
```
