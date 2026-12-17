# Subsets II

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |
| Group | 1 - Basic |

## Problem

tags: Array, Backtracking, DFS, BFS
time: O(2^n)
sapce: O(2^n)

给一串integers(may have duplicates), 找到所有可能的subset. result里面不能有重复.

#### DFS
- DFS, 找准需要pass along的几个数据结构. 先`sort input`, 然后DFS
- Using for loop approach: 每个dfs call是一种可能性，直接add into result.
- 为了除去duplicated result, skip used item at current level: `if (i > depth && nums[i] == nums[i - 1]) continue;`
- sort O(nlogn), subset: O(2^n)
- space O(2^n), save results

## 推荐算法

**排序后枚举下一个元素，只跳过同层的重复值**

每个前缀本身就是一个子集。排序后，同一层用第一个 2 开头就能覆盖用第二个 2 开头的所有选择，所以略过后者。但下一层可以再选一个 2，否则会漏掉 [2,2]。判断重复时要和这一层的起点比较。

设有 n 个数，U 个不同子集。时间 O(n log(n+1)+nU)，含复制结果。排序副本、路径和递归栈共占 O(n) 额外空间，输出占 O((n+1)U) 空间。

## 伪代码

```text
若数组为 null 或为空，按原接口返回空列表
将数组副本排序，从起点 0 和空路径开始
枚举(起点)：
    保存当前路径的副本，允许就此结束
    从起点到末尾依次尝试下标 i：
        若 i 大于起点且当前值与前一个值相同，跳过
        追加当前值，从 i+1 继续枚举
        返回后删掉路径的最后一个值
返回所有不重复的子集
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length == 0) return result;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        enumerate(sorted, 0, new ArrayList<>(), result);
        return result;
    }

    private void enumerate(int[] a, int start, List<Integer> path, List<List<Integer>> result) {
        result.add(new ArrayList<>(path));
        for (int i = start; i < a.length; i++) {
            if (i > start && a[i] == a[i - 1]) continue;
            path.add(a[i]);
            enumerate(a, i + 1, path, result);
            path.remove(path.size() - 1);
        }
    }
}
```

## 原有笔记与解法

### 原始笔记

Thoughts:
- have to sort the list, in order to skip items
- using the for loop approach: pick ONE item from the list at a time, with index i, then dfs with i + 1
- skip case: if we've picked an item for once at (i - 1), then in this particular for loop, we should not pick the same item
- thought, important: it can be picked in the next level of dfs
- subset, either take or not take : 2^n space, 2^n time

### 原始代码（仅供对照）

```java
class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length == 0) return result; // edge case

        Arrays.sort(nums);
        List<Integer> list = new ArrayList<>();

        // dfs with depth = 0
        result.add(new ArrayList<>(list));
        dfs(result, list, nums, 0);    
        return result;
    }

    private void dfs(List<List<Integer>> result, List<Integer> list, int[] nums, int depth) {
        for (int i = depth; i < nums.length; i++) {
            if (i > depth && nums[i] == nums[i - 1]) continue; // IMPORTANT, skip duplicate: i > depth && nums[i] == nums[i - 1]
            list.add(nums[i]);
            result.add(new ArrayList<>(list));
            dfs(result, list, nums, i + 1);
            list.remove(list.size() - 1);
        }
    }
}

/**
 * [1, 2, 2]           选 1, 2(1)     和 选  1, 2(2)  是一样的    在dfs树上 就要相应的剪枝 by checking nums[i] == nums[i - 1]
 */

//sort 很关键        然后通过比对 nums[i] 和 nums[i - 1]  排除重复的值 (跳过i指针的重复值   因为没有用处)

// 1 2 2 2 3       2 2 2 3  和 2 2 3  subset的结果  前者覆盖了后者
```
