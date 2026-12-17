# Primes

| Field | Value |
| --- | --- |
| Category | Mathmatics |
| Group | 2 - Medium |

## Problem

Return the primes less than or equals to target in ascending order.

**Assumptions**

- The given target is >= 2.

**Examples**

```text
target = 3,  return [2, 3]
target = 10, return [2, 3, 5, 7]
```

## 推荐算法

**用埃拉托斯特尼筛法标出合数，按升序收集质数**

若 p 还没被标记，它就是质数。小于 p² 的正整数倍中，除 p 自身外都带有更小的质因子，之前已经标过。只从 p² 开始，每隔 p 标记一次，直到超过题目给定的上限。

上限为 N，时间 O(N log log N)，标记用 O(N) 位空间，另需 O(质数个数) 的返回空间。

## 伪代码

```text
建立空的合数标记表
从 p = 2 开始，只要 p² ≤ N 就逐个检查：
	若 p 已被标记，跳过它
	否则从 p² 到 N，每隔 p 标记一个合数，用长整数计算倍数
从 2 到 N 逐个扫描，包含 N 本身：
	若当前数没有被标记，加入质数列表
返回按升序收集的列表
```

## Solution

```java
import java.util.*;

class Solution {
	public List<Integer> primes(int target) {
		BitSet composite = new BitSet();
		for (int p = 2; (long) p * p <= target; p++) {
			if (composite.get(p)) continue;
			for (long multiple = (long) p * p; multiple <= target; multiple += p) {
				composite.set((int) multiple);
			}
		}
		List<Integer> result = new ArrayList<>();
		for (long x = 2; x <= target; x++) {
			if (!composite.get((int) x)) result.add((int) x);
		}
		return result;
	}
}
```

## 原有笔记与解法

### 原始笔记

筛子法 找质数

### 原始代码（仅供对照）

```java
public class Solution {
    public List<Integer> primes(int target) {
      // Write your solution here
  
      boolean[] arr = new boolean[target + 1];
  
      for(int i = 2; i <= target; i++){
        if(arr[i]) continue;
        int j = 2;
        while(i * j <= target){
          arr[i * j] = true;
          j++;
        }
      }
  
      List<Integer> res = new ArrayList<>();
  
      for(int i = 2; i <= target; i++){
        if(!arr[i]) res.add(i);
      }
  
      return res;
    }
  }
```
