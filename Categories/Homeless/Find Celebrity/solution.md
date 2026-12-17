# Find Celebrity

| Field | Value |
| --- | --- |
| Category | Homeless |

## Problem

You are given a helper function bool knows(a, b) which tells you whether A knows B. Implement a function int findCelebrity(n). There will be exactly one celebrity if he/she is in the party. Return the celebrity's label if there is a celebrity in the party. If there is no celebrity, return -1.

## 推荐算法

**用一次询问淘汰一个人，再验证唯一候选**

名人必须不认识其他人，却被其他人认识。若 A 认识 B，则 A 不是名人；否则 B 不是名人。这样一轮就能排除 n − 1 人。剩下的人只是候选，仍要验证两个方向。示例用抽象方法表示题目提供的 knows 接口。

时间 O(n)，最多调用 knows 共 3(n − 1) 次，额外空间 O(1)。

## 伪代码

```text
没有人时返回 −1，否则从 0 号候选人开始
依次让候选人与下一个人 i 比较：
    候选人若认识 i，就改由 i 担任候选人；否则淘汰 i
再次检查除候选人以外的每个人：
    若候选人认识对方，或对方不认识候选人，返回 −1
所有条件都成立时，返回候选人的编号
```

## Solution

```java
abstract class Relation {
    abstract boolean knows(int a, int b);
}

abstract class Solution extends Relation {
    public int findCelebrity(int n) {
        if (n == 0) return -1;
        int candidate = 0;
        for (int i = 1; i < n; i++) {
            if (knows(candidate, i)) candidate = i;
        }
        for (int i = 0; i < n; i++) {
            if (i == candidate) continue;
            if (knows(candidate, i) || !knows(i, candidate)) return -1;
        }
        return candidate;
    }
}
```

## 原有笔记与解法

### 原始笔记

The knows API is defined in the parent class Relation.

```text
      boolean knows(int a, int b);
```

### 原始代码（仅供对照）

```java
public class Solution extends Relation {
    
        private int numberOfPeople;
        
        public int findCelebrity(int n) {
            numberOfPeople = n;
            for(int i = 0; i < n; i++) {
                if(isCelebrity(i)) {
                    return i;
                }
            }
            return -1;
        }
        
        public boolean isCelebrity(int i) {
            for(int j = 0; j < numberOfPeople; j++) {
                if(i == j) continue;
                if(knows(i, j) || !knows(j, i)) {
                    return false;
                }
            }
            return true;
        }
    }
```
