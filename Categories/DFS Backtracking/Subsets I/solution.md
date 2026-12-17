# Subsets I

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |
| Group | 1 - Basic |
| Source | <https://assets.leetcode.com/static_assets/discuss/uploads/files/1503221799085-78.subsets-resized.png> |

## Problem

tags: Array, Backtracking, DFS, BFS, Bit Manipulation
time: O(2^n)
space: O(2^n)

给一串unique integers, 找到所有可能的subset. result里面不能有重复.

#### DFS
- dfs的两种路子: 1. pick&&skip dfs, 2. for loop dfs
- 1. pick&&skip dfs: 取或者不取 + backtracking. 当level/index到底，return 一个list. Bottom-up, reach底部, 才生产第一个solution.
- 2. for loop dfs: for loop + backtracking. 确定每次都要pick
     记得：做subset的时候, 每个dfs recursive call是一种独特可能，先加进rst.
     top-bottom: 有一个solution, 就先加上.
     https://assets.leetcode.com/static_assets/discuss/uploads/files/1503221799085-78.subsets-resized.png
- Time&&space: subset means independent choice of either pick&&not pick. You pick n times: `O(2^n)`, 3ms

## 推荐算法

**让每一层只决定一个整数选不选**

整数互不重复，每个子集都唯一对应一串选或不选的决定。选完当前数去探索下一层，回来时要先删掉它，才能从相同的前缀试不选。只有决定完所有位置才复制路径，全不选的那条路径就是空集。

非空数组有 n 个数，复制 2^n 个子集共需 O(n·2^n) 时间和输出空间。路径和递归栈另占 O(n) 空间。

## 伪代码

```text
沿用原接口约定，数组为 null 或长度为 0 时返回空列表
从下标 0 和空路径开始搜索
搜索(i)：
    若 i 等于数组长度，把路径副本加入结果并返回
    把第 i 个数加入路径，搜索(i+1)
    从路径末尾删去刚加入的数
    保持不选这个数，搜索(i+1)
返回收集到的全部子集
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length == 0) return result;
        search(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private void search(int[] nums, int i, List<Integer> path, List<List<Integer>> result) {
        if (i == nums.length) {
            result.add(new ArrayList<>(path));
            return;
        }
        path.add(nums[i]);
        search(nums, i + 1, path, result);
        path.remove(path.size() - 1);
        search(nums, i + 1, path, result);
    }
}
```

## 原有笔记与解法

### 原始笔记

pick&&skip dfs, backtracking, bottom-up: reach leaf to save result

```text
StringBuilder    是可以被传入 dfs的
```

### 原始代码（仅供对照）

```java
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length == 0) return result;

        dfs(result, new ArrayList<>(), nums, 0); // dfs with depth = 0
        return result;
    }

    private void dfs(List<List<Integer>> result, List<Integer> list, int[] nums, int depth) {
        if (depth >= nums.length) { // closure case
            result.add(new ArrayList<>(list));
            return;
        }
        // pick
        list.add(nums[depth]);
        dfs(result, list, nums, depth + 1);

        // backtracking, and move to the not-pick option
        list.remove(list.size() - 1);
        dfs(result, list, nums, depth + 1);
    }
}

// for loop dfs:
// top-down, add each step as solution, as see fit
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length == 0) return result; // edge case

        List<Integer> list = new ArrayList<>();
        result.add(new ArrayList<>(list));

        // dfs with depth = 0
        dfs(result, list, nums, 0);    
        return result;
    }

    private void dfs(List<List<Integer>> result, List<Integer> list, int[] nums, int depth) {
        result.add(new ArrayList<>(list));

        for (int i = depth; i < nums.length; i++) {
            list.add(nums[i]);
            dfs(result, list, nums, i + 1);    // 注意这里是 i+1 不是 depth + 1 !!!!!!!!!!!!
            list.remove(list.size() - 1);
        }
    }
}
```
