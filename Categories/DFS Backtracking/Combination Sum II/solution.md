# Combination Sum II

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |
| Group | 2 - Medium |

## Problem

给一串数字candidates (can have duplicates), 和一个target.

找到所有unique的 组合(combination) int[], 要求每个combination的和 = target.

注意: 同一个candidate integer, 只可以用一次.

#### DFS, Backtracking
- when the input has duplicates, and want to skip redundant items?
- 1. sort. 2. in for loop, skip same neighbor.
- 考虑input: 有duplicate, 必须sort
- 考虑重复使用的规则: 不可以重复使用
- 1. for loop里面dfs的时候, 使用curr index + 1
- 2. for loop里面, 同一个level, 同一个数字, 不能重复使用: `(i > index && candidates[i] == candidates[i - 1]) continue`
- 因为在同一个level里面重复的数字在下一个dfs level里面是会被考虑到的, 这里必须skip (这个就记住吧)
- the result is trivial, save success list into result.

##### Time complexity
- Which one?
- Time: every level has 1 less element to choose, worst case is: cannot find any solution over all combinations: O(m!)
- Time: Same as `subsetII`, pick/not=pick an item as we go, no reuse of item. Worst case: all unique items in the set. O(2^n)

## 推荐算法

**按下标向后选一次，在同一层跳过相同的候选值**

这里每个位置只能用一次，所以选完 i 必须从 i+1 继续。排序后，一层里只用最靠前的那个 1 开始分支，避免重复组合。进入下一层后，剩下的 1 又能选，因此不会漏掉 [1,1,6]。

设候选数有 n 个，答案总长度为 S。每个位置最多选一次，时间上界 O(n·2^n)，含排序和复制。数组副本、路径和递归栈共占 O(n) 额外空间，结果占 O(S) 空间。

## 伪代码

```text
若数组缺失、为空或目标值不为正，沿用原约定返回空列表
把数组副本排序，调用搜索(0, 目标值)
搜索(起点, 还需的和)：
    若还需的和为 0，保存当前组合副本并返回
    从起点往后检查每个下标 i：
        若当前值太大，结束循环
        若 i 不是本层起点且值等于前一个值，跳过
        选入当前值，搜索(i+1, 还需的和−当前值)
        取消这次选择
返回不重复的组合
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        if (candidates == null || candidates.length == 0 || target <= 0) return result;
        int[] a = candidates.clone();
        Arrays.sort(a);
        search(a, 0, target, new ArrayList<>(), result);
        return result;
    }

    private void search(int[] a, int start, long remaining, List<Integer> path,
                        List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i < a.length; i++) {
            if (a[i] > remaining) break;
            if (i > start && a[i] == a[i - 1]) continue;
            path.add(a[i]);
            search(a, i + 1, remaining - a[i], path, result);
            path.remove(path.size() - 1);
        }
    }
}
```

## 原有笔记与解法

### 原始笔记

Given a collection of candidate numbers (candidates) and a target number (target), find all unique combinations in candidates where the candidate numbers sums to target. Each number in candidates may only be used once in the combination.

**Note**

- All numbers (including target) will be positive integers.
- The solution set must not contain duplicate combinations.
- Example 1:

```text
Input: candidates = [10,1,2,7,6,1,5], target = 8,
```

- A solution set is:

```text
[
  [1, 7],
  [1, 2, 5],
  [2, 6],
  [1, 1, 6]
]
```

- Example 2:

```text
Input: candidates = [2,5,2,1,2], target = 5,
```

- A solution set is:

```text
[
  [1,2,2],
  [5]
]
```

- one item can be picked once. the input candidates may have duplicates.
- IMPORTANT: 1. sort.  2. Skip adjacent item in for loop
- use dfs, for loop to aggregate candidates
- do target - val to track, and when target == 0, that’s a solution
- dfs(curr index i), instead of (i + 1): allows reuse of item

### 原始代码（仅供对照）

```java
class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        if (validate(candidates, target)) return result;

        Arrays.sort(candidates); // critical to skip duplicates
        dfs(result, new ArrayList<>(), candidates, 0, target);
        return result;
    }

    private void dfs(List<List<Integer>> result, List<Integer> list, int[] candidates, int index, int target) {
        // for loop, where dfs is performed
        for (int i = index; i < candidates.length; i++) {
            // ensures at same for loop round, the same item (sorted && neighbor) won't be picked 2 times
            if (i > index && candidates[i] == candidates[i - 1]) continue;

            int value = candidates[i];
            list.add(value);
            if (target == value) result.add(new ArrayList<>(list));
            else if (target - value > 0) dfs(result, list, candidates, i + 1, target - value);
            list.remove(list.size() - 1); // backtrack
        }
    }

    private boolean validate(int[] candidates, int target) {
        return candidates == null || candidates.length == 0 || target <= 0;
    }
}

/**
 * another more clear option
public void dfs(List<List<Integer>> res, List<Integer> list, int index, int[] num, int target){
    if(target == 0){
      res.add(new ArrayList<>(list));
      return;
    } else if(target < 0){
      return;
    }

    for(int i = index; i < num.length; i++){
      if(i > index && num[i] == num[i - 1]) continue;
      list.add(num[i]);
      dfs(res, list, i + 1, num, target - num[i]);
      list.remove(list.size() - 1);
    }
  }
 */
```
