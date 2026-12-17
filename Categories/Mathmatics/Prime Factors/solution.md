# Prime Factors

| Field | Value |
| --- | --- |
| Category | Mathmatics |
| Group | 1 - Basic |

## Problem

Each positive integer larger than 1 is the production of several prime numbers. Return the list of prime factors in ascending order.

**Assumptions**

- The given number is >= 2.

**Examples**

```text
12 = 2 * 2 * 3, return [2, 2, 3]
5 = 5, return [5]
```

## 推荐算法

**从小到大试除，每找到一个因子就除尽它**

先除尽 2，再只试奇数。小因子已经全部移除，所以接下来能整除的候选数一定是质数。若试到剩余数的平方根还没有新因子，剩余数只要大于 1 就是最后一个质因子。

原数为 N，时间 O(√N)，除返回列表外额外空间 O(1)，返回列表最多占 O(log N) 空间。

## 伪代码

```text
结果列表初始为空，剩余数取原数
只要剩余数是偶数，记录一个 2，并把剩余数除以 2
从 3 起依次尝试奇数 p，直到 p 的平方大于剩余数：
	只要 p 仍能整除剩余数：
		记录一次 p，再把剩余数除以 p
若最后还剩一个大于 1 的数，把它也加入列表
返回升序列表，重复因子不合并
```

## Solution

```java
import java.util.*;

class Solution {
	public List<Integer> factors(int target) {
		List<Integer> result = new ArrayList<>();
		while (target % 2 == 0) {
			result.add(2);
			target /= 2;
		}
		for (int p = 3; (long) p * p <= target; p += 2) {
			while (target % p == 0) {
				result.add(p);
				target /= p;
			}
		}
		if (target > 1) result.add(target);
		return result;
	}
}
```

## 原有笔记与解法

### 原始笔记

hmm  kinda silly

### 原始代码（仅供对照）

```java
public class Solution {
    public List<Integer> factors(int target) {
      // Write your solution here
  
      List<Integer> res = new ArrayList<>();
  
      while(target % 2 == 0) {
        res.add(2);
        target /= 2;
      }
  
      for(int i = 3; i <= Math.sqrt(target); i++){
        while(target % i == 0){
          res.add(i);
          target /= i;
        } 
      }
  
      if(target > 2){
        res.add(target);
      }
  
      return res;
    }
  }
```
