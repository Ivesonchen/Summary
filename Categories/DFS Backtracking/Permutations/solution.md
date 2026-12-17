# Permutations

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |

## Problem

#### Recursive: Backtracking
- Given a remaining list: 取, 或者不取
- always iterate over full `nums[]`, use list.contains() to check if item has been added.
- Improvement: maintain list (add/remove elements) instead of 'list.contains'
- time O(n!): visit all possible outcome
- T(n) = n * T(n-1) + O(1)

## 推荐算法

**用下标标记记录当前整数排列用过的位置**

排列区分先后顺序，所以填每一位都要从头扫描，不能像组合那样只向右找。按题中互异整数的情形，每个未使用的下标都是一个选择。布尔表能常数时间判断该下标是否已在路径里，回到上一层时要同时撤销路径和标记。

n 个互异整数共有 n! 个排列。扫描候选和复制答案共需 O(n·n!) 时间，路径、标记和调用栈占 O(n) 额外空间，结果占 O(n·n!) 空间。

## 伪代码

```text
若没有输入或数组为空，按原约定返回空列表
建立空路径和全为假的使用表，开始排列
排列()：
    若路径已有 n 个数，保存副本并返回
    从 0 到 n−1 检查每个下标 i：
        若 i 在当前路径中已用，跳过
        标记 i 并追加 nums[i]，递归排列剩下的数
        删除末尾元素，解除 i 的标记
返回所有完整排列
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length == 0) return result;
        arrange(nums, new boolean[nums.length], new ArrayList<>(), result);
        return result;
    }

    private void arrange(int[] nums, boolean[] used, List<Integer> path,
                         List<List<Integer>> result) {
        if (path.size() == nums.length) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            used[i] = true;
            path.add(nums[i]);
            arrange(nums, used, path, result);
            path.remove(path.size() - 1);
            used[i] = false;
        }
    }
}
```

## 原有笔记与解法

### 原始笔记

Given a collection of distinct numbers, return all possible permutations. For example,

```text
[1,2,3] have the following permutations:
[
  [1,2,3],
  [1,3,2],
  [2,1,3],
  [2,3,1],
  [3,1,2],
  [3,2,1]
]
```

Challenge Do it without recursion Tags Expand Recursion Search

### 原始代码（仅供对照）

```java
class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<List<Integer>>();
        if (nums == null || nums.length == 0) {
            return result;
        }
        
        dfs(result, new ArrayList<>(), nums);
        return result;
    }
    
    private void dfs(List<List<Integer>> result, List<Integer> levelList, int[][] nums, int index ) {
        if (levelList.size() == nums.length) {
            result.add(new ArrayList<>(levelList));
            return;
        }
        for (int i = 0; i < nums[index].length; i++) {
            levelList.add(nums[i]);
            dfs(result, levelList, nums, index+1);
            levelList.remove(levelList.size() - 1);
        }
    }

    private void dfs(List<List<Integer>> result, List<Integer> levelList, int[] nums) {
        if (levelList.size() == nums.length) {
            result.add(new ArrayList<>(levelList));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (levelList.contains(nums[i])) continue;
            levelList.add(nums[i]);
            dfs(result, levelList, nums);
            levelList.remove(levelList.size() - 1);
        }
    }
}

/**
 *               a          b             c
 *            a  b  c     a b c         a b c
 */

 main(){
    nums[][]
    m, n
 }

dfs(nums, result, level, indexOfCurrRow){
    // add to result
    if(level.length === n) result.add(level)

    for(int i = 0; i < n, i++){
        level.add(nums[indexOfCurrRow][i]);
        dfs(result, level, nums, indexOfCurrRow+1);
        level.remove(levelList.size() - 1);
    }
}
```
