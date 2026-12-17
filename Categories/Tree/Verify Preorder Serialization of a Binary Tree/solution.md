# Verify Preorder Serialization of a Binary Tree

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 4 - Advanced |

## Problem

One way to serialize a binary tree is to use pre-order traversal.
When we encounter a non-null node, we record the node's value.
If it is a null node, we record using a sentinel value such as #.

      9
    /   \
   3     2
  / \   / \
 4   1  #  6
/ \ / \   / \
# # # #   # #
For example, the above binary tree can be serialized to the string "9,3,4,#,#,1,#,#,2,#,6,#,#",
where # represents a null node.

Given a string of comma separated values, verify whether it is a correct preorder traversal serialization of a binary tree.
Find an algorithm without reconstructing the tree.

Each comma separated value in the string must be either an integer or a character '#' representing null pointer.

You may assume that the input format is always valid,
for example it could never contain two consecutive commas such as "1,,3".

Example 1:
"9,3,4,#,#,1,#,#,2,#,6,#,#"
Return true

#

Example 2:
"1,#"
Return false

Example 3:
"9,#,#,1"
Return false

## 推荐算法

**从一个根位置开始，统计还有多少位置待填**

每个记号都要占用一个位置。整数节点又提供左右两个位置，空标记 # 不提供。若序列还没读完就没有位置，说明多了节点。若读完还剩位置，说明少了节点。题目保证记号格式合法，不必转换整数或建树。

设 L 为字符串长度。时间 O(L)，直接扫描逗号分隔的各项，额外空间 O(1)。

## 伪代码

```text
若输入为空，返回假
待填位置 ← 1
从左到右逐项扫描，负号和多位数字都属于同一项：
    若待填位置已经为 0，返回假
    当前项占一个位置，待填位置减一
    若当前项不是 #，再加两个孩子位置
    跳过本项剩余字符和分隔逗号
返回待填位置是否恰好为 0
```

## Solution

```java
class Solution {
	public boolean isValidSerialization(String preorder) {
		if (preorder == null || preorder.isEmpty()) return false;
		int slots = 1;
		int i = 0;
		while (i < preorder.length()) {
			if (slots == 0) return false;
			slots--;
			if (preorder.charAt(i) != '#') slots += 2;
			while (i < preorder.length() && preorder.charAt(i) != ',') i++;
			i++;
		}
		return slots == 0;
	}
}
```

## 原有笔记与解法

### 原始笔记

using a stack, scan left to right case 1: we see a number, just push it to the stack case 2: we see #, check if the top of stack is also # if so, pop #, pop the number in a while loop, until top of stack is not # if not, push it to stack in the end, check if stack size is 1, and stack top is #

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean isValidSerialization(String preorder) {
      // Write your solution here
      if(preorder == null) return false;
  
      Stack<String> st = new Stack<>();
  
      String[] strs = preorder.split(",");
  
      for(int pos = 0; pos < strs.length; pos++){
        String cur = strs[pos];
        while(cur.equals("#") && !st.isEmpty() && st.peek().equals(cur)){ // 一次删除两个 （删除一个小树）
          st.pop();
          if(st.isEmpty()) return false;
  
          st.pop();
        }
        st.push(cur);
      }
      return st.size() == 1 && st.peek().equals("#");
    }
  }

/**
    Some used stack. Some used the depth of a stack. Here I use a different perspective. 
    In a binary tree, if we consider null as leaves, 
    then all non-null node provides 2 outdegree and 1 indegree (2 children and 1 parent), except root
         all null node provides 0 outdegree and 1 indegree (0 child and 1 parent).
    Suppose we try to build this tree. 
    
    During building, we record the difference between out degree and in degree diff = outdegree - indegree. 
    When the next node comes, we then decrease diff by 1, because the node provides an in degree. 
    If the node is not null, we increase diff by 2, because it provides two out degrees. 
    If a serialization is correct, diff should never be negative and diff will be zero when finished.
 */
  public boolean isValidSerialization(String preorder) {
    String[] nodes = preorder.split(",");
    int diff = 1;
    for (String node: nodes) {
        if (--diff < 0) return false;
        if (!node.equals("#")) diff += 2;
    }
    return diff == 0;
}
```
