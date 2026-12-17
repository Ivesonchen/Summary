# 4 Sum

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 4 - Advanced |

## Problem

Determine if there exists a set of four elements in a given array that sum to the given target number.

**Assumptions**

- The given array is not null and has length of at least 4

**Examples**

```text
A = {1, 2, 2, 3, 4}, target = 9, return true(1 + 2 + 2 + 4 = 9)

A = {1, 2, 2, 3, 4}, target = 12, return false
```

## 推荐算法

**按第三个下标划分两对数，查前缀两数和**

把四个位置写成 i < j < k < l。每次推进 k，只把新出现的、以 k − 1 结尾的两数和加入集合。这样查询后两数还缺多少时，集合里的每一对都在 k 左边，不必另查下标是否重复。

时间平均 O(n²)，最坏需要 O(n²) 额外空间保存不同的两数和。

## 伪代码

```text
存放左侧两数和的集合 ← 空集合
让第三个下标 k 从 2 到 n − 2：
    令 j ← k − 1
    对每个 i < j，把 数组[i] + 数组[j] 加入集合
    对 k 右侧的每个下标 l：
        所缺的和 ← target − 数组[k] − 数组[l]
        如果集合中存在这个和，返回真
无法拼出四个不同位置，返回假
```

## Solution

```java
import java.util.*;

class Solution {
    public boolean exist(int[] array, int target) {
        Set<Long> pairSums = new HashSet<>();
        for (int k = 2; k < array.length - 1; k++) {
            int j = k - 1;
            for (int i = 0; i < j; i++) {
                pairSums.add((long) array[i] + array[j]);
            }
            for (int last = k + 1; last < array.length; last++) {
                long need = (long) target - array[k] - array[last];
                if (pairSums.contains(need)) return true;
            }
        }
        return false;
    }
}
```

## 原有笔记与解法

### 原始笔记

Option 1: 四指针的做法， 变种于3sum的三指针的做法

```text
先排序 然后左右夹逼    O(N^3)
```

如果返回的是 排列结果的话， 注意要不要去重

Tao-Lu

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean exist(int[] array, int target) {
      // Write your solution here  
      Arrays.sort(array);
  
      for(int i = 0; i < array.length - 3; i++){
        for(int j = i + 1; j < array.length - 2; j++){
          int k = j + 1;
          int l = array.length - 1;
  
          while(k < l){
            int sum = array[i] + array[j] + array[k] + array[l];
            if(sum > target){
              l--;
            } else if (sum < target){
              k++;
            } else {
                return true;
            }
          }
        }
      }
      return false;
    }
  }
  

// 这里是一个 返回排列组合的方法
// Tao-Lu
// Time Complexity: O(n^3)，Space Complexity: O(1)
public class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums.length < 4) return result;
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 3; ++i) {
            if (i > 0 && nums[i] == nums[i-1]) continue;
            for (int j = i + 1; j < nums.length - 2; ++j) {
                if (j > i+1 && nums[j] == nums[j-1]) continue;
                int k = j + 1;
                int l = nums.length - 1;
                while (k < l) {
                    final int sum = nums[i] + nums[j] + nums[k] + nums[l];
                    if (sum < target) {
                        ++k;
                        while(nums[k] == nums[k-1] && k < l) ++k;
                    } else if (sum > target) {
                        --l;
                        while(nums[l] == nums[l+1] && k < l) --l;
                    } else {
                        result.add(Arrays.asList(nums[i], nums[j], nums[k], nums[l]));
                        ++k;
                        --l;
                        while(nums[k] == nums[k-1] && k < l) ++k;
                        while(nums[l] == nums[l+1] && k < l) --l;
                    }
                }
            }
        }
        return result;
    }
}
```
