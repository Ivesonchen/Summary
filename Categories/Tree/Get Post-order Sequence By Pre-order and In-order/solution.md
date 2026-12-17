# Get Post-order Sequence By Pre-order and In-order

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 4 - Advanced |

## Problem

Given Inorder and Preorder traversals of a binary tree, get the Postorder traversal without reconstructing a binary tree.

**Assumptions**

- The given Inorder and Preorder traversals are guaranteed to be valid.

**Examples**

**Input**

```text
Inorder traversal in[] = {4, 2, 5, 1, 3, 6}
Preorder traversal pre[] = {1, 2, 4, 5, 3, 6}
```

**Output**

```text
Postorder traversal is {4, 5, 2, 6, 3, 1}
```

## 推荐算法

**按中序分段确定左右范围，按左、右、根直接写后序**

前序首项是根，中序里根左侧的长度决定前序如何分段。只记录分界下标，无需建节点。题目保证遍历合法，但没有排除重复值。若同一个根值有多个位置，就从左到右选第一个能让两段都成立的位置，给出一种相容的后序。

无重复值时平均时间和空间均为 O(n)。有重复时至多 O(n³) 个不同的区间组合，每个尝试至多 n 个分界，哈希操作按均摊常数计，时间上界 O(n⁴)，缓存空间 O(n³)。递归栈和输出各至多 O(n)。

## 伪代码

```text
把每个值在中序中出现的下标按升序记下，准备一张分界表
确定分界(前序起点 p, 中序起点 i, 长度 n)：
    空段返回成功，查过的段直接复用成功或失败记录
    依次尝试前序首值在当前中序段内出现的位置 m：
        左长 ← m − i，右长 ← n − 左长 − 1
        左段从 (p + 1, i) 开始，右段从 (p + 1 + 左长, m + 1) 开始
        若两段都能确定分界，记下 m 并返回成功
    记下失败并返回失败
为全序列确定分界；若无解则报错
按记录的分界递归写出每一段：空段跳过，先写左段，再写右段，最后写前序首值
返回写好的后序数组
```

## Solution

```java
import java.util.*;

class Solution {
	private record Part(int pre, int in, int size) {
		Part left(int mid) {
			return new Part(pre + 1, in, mid - in);
		}

		Part right(int mid) {
			int skip = mid - in + 1;
			return new Part(pre + skip, mid + 1, size - skip);
		}
	}

	public int[] postOrder(int[] pre, int[] in) {
		Map<Integer, List<Integer>> positions = new HashMap<>();
		for (int i = 0; i < in.length; i++) {
			positions.computeIfAbsent(in[i], x -> new ArrayList<>()).add(i);
		}
		Part all = new Part(0, 0, in.length);
		Map<Part, Integer> split = new HashMap<>();
		if (!resolve(all, pre, positions, split)) throw new IllegalArgumentException();
		int[] post = new int[in.length];
		write(all, pre, split, post, 0);
		return post;
	}

	private boolean resolve(Part part, int[] pre, Map<Integer, List<Integer>> positions,
	                        Map<Part, Integer> split) {
		if (part.size() == 0) return true;
		Integer known = split.get(part);
		if (known != null) return known >= 0;
		for (int mid : positions.getOrDefault(pre[part.pre()], List.of())) {
			if (mid < part.in() || mid >= part.in() + part.size()) continue;
			if (resolve(part.left(mid), pre, positions, split)
					&& resolve(part.right(mid), pre, positions, split)) {
				split.put(part, mid);
				return true;
			}
		}
		split.put(part, -1);
		return false;
	}

	private void write(Part part, int[] pre, Map<Part, Integer> split, int[] post, int out) {
		if (part.size() == 0) return;
		int mid = split.get(part);
		Part left = part.left(mid);
		write(left, pre, split, post, out);
		write(part.right(mid), pre, split, post, out + left.size());
		post[out + part.size() - 1] = pre[part.pre()];
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
    public int[] postOrder(int[] pre, int[] in) {
      // Write your solution here
      Map<Integer, Integer> map = new HashMap<>();
  
      for(int i = 0; i < in.length; i++){
        map.put(in[i], i);
      }
  
      List<Integer> res = new ArrayList<>();
      // int[] preIndex = new int[1];
      helper(0, in.length - 1, pre, new int[1] , map, res);
  
      int[] resArray = new int[in.length];
  
      for(int i = 0; i < in.length; i++){
        resArray[i] = res.get(i);
      }
      return resArray;
    }
  
    public void helper(int start, int end, int[] preorder, int[] preIndex, Map<Integer, Integer> map, List<Integer> res){
      if(start > end) return;
      if(preIndex[0] >= preorder.length) return;
  
      int value = preorder[preIndex[0]++];
  
    //   if(start == end) {
    //     res.add(value);
    //     return;
    //   }
  
      int i = map.get(value);
  
      helper(start, i - 1, preorder, preIndex, map, res);
      helper(i + 1, end, preorder, preIndex, map, res);
  
      res.add(value);
    }
  }
```
