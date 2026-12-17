# Nested Set Equality

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | HARD |
| Topics | RECURSION, SORTING |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/680982d9cbb5948f87732b45/practice?questionId=680984a8cbb5948f87732b46 |

## Problem

Given two nested sets represented as lists, determine whether they are equal regardless of element order at any level. Each element of the list is either:

- An atomic string, or
- Another nested list following the same rules recursively.

Two nested sets are **equal** if they contain exactly the same atomic strings and nested subsets, with identical nesting structure, ignoring the ordering of elements within any list.

**Constraints:**
- The total number of atomic and nested elements across both inputs is up to 10⁴.
- Element order in any list does not affect equality.
- Duplicate elements, if present, must be matched appropriately.
- Both inputs may be empty.

**Example 1:**
> **Input:** nestedSet1 = ["a", ["b", ["c"], "d"]], nestedSet2 = [["d", "b", ["c"]], "a"]
> **Output:** true
> **Explanation:** Both sets have one atomic element "a" and one nested subset. The nested subsets ["b", ["c"], "d"] and ["d", "b", ["c"]] can be reordered to match in normalized form. Since their normalized forms are identical, the sets are considered equal.

**Example 2:**
> **Input:** nestedSet1 = ["a", ["b", ["c"]]], nestedSet2 = ["a", ["b", "c"]]
**Output:** false

**Example 3:**
> **Input:** nestedSet1 = [],  nestedSet2 = []
**Output:** true

## 推荐算法

**自底向上给字符串和排序后的子列表编号，保留每层的重复次数**

每层忽略顺序，但不能丢掉重复项或括号层次。两个输入共用一套编号，字符串用负数，列表用正数。列表的每个孩子都贡献一个编号，排序后完全相同才共用列表编号。这样即使字符串本身含引号或逗号也不会歧义。

设两边共有 n 个元素，字符串总长 S。各层排序的平均总时间连同哈希查找为 O(S+n log(n+1)+1)，显式栈、编号表和子编号列表的额外空间 O(n+1)，原字符串按引用保存。

## 伪代码

```text
建立字符串编号表和列表编号表，两边共用
分别求两个最外层列表的编号，先把外层的遍历位置和空编号列表压栈
    若栈顶还有孩子，取出下一个孩子
        字符串沿用已有负编号或领取新负编号，把编号追加到这一层
        遇到子列表就压入新的一层，先处理其内部
    本层孩子耗尽时，弹出该层，排序所有子编号，重复项不删
        用完整的有序编号列表查找或分配正编号
        若还有父层，把正编号交给父层；否则得到这一边的根编号
返回两个根编号是否相等
```

## Solution

```java
import java.util.*;

class NestedString {
    private final String str;
    private final List<NestedString> list;

    public NestedString(String str) { this.str = str; this.list = null; }
    public NestedString(List<NestedString> list) { this.str = null; this.list = list; }
    public boolean isString() { return str != null; }
    public String getString() { return str; }
    public List<NestedString> getList() { return list; }

    public static NestedString createNestedList(Object... elements) {
        List<NestedString> items = new ArrayList<>();
        for (Object element : elements) {
            if (element instanceof String s) items.add(new NestedString(s));
            else if (element instanceof NestedString n) items.add(n);
        }
        return new NestedString(items);
    }
}

public class Solution {
    private static class Level {
        final Iterator<NestedString> remaining;
        final List<Integer> ids = new ArrayList<>();

        Level(List<NestedString> items) { remaining = items.iterator(); }
    }

    public boolean setEquals(List<NestedString> nestedSet1, List<NestedString> nestedSet2) {
        Map<String, Integer> atoms = new HashMap<>();
        Map<List<Integer>, Integer> groups = new HashMap<>();
        return identify(nestedSet1, atoms, groups) == identify(nestedSet2, atoms, groups);
    }

    private int identify(List<NestedString> root, Map<String, Integer> atoms,
                         Map<List<Integer>, Integer> groups) {
        Deque<Level> stack = new ArrayDeque<>();
        stack.push(new Level(root));
        while (true) {
            Level level = stack.peek();
            if (level.remaining.hasNext()) {
                NestedString child = level.remaining.next();
                if (child.isString()) {
                    level.ids.add(atoms.computeIfAbsent(child.getString(), s -> -1 - atoms.size()));
                } else {
                    stack.push(new Level(child.getList()));
                }
            } else {
                stack.pop();
                Collections.sort(level.ids);
                int id = groups.computeIfAbsent(level.ids, items -> groups.size() + 1);
                if (stack.isEmpty()) return id;
                stack.peek().ids.add(id);
            }
        }
    }
}
```

## Test cases

**Case 1**

```
Input:    arg0 = ["a", "[b,[c],d]"]
Input:    arg1 = ["[d,b,[c]]", "a"]
Expected: true
```

**Case 2**

```
Input:    arg0 = ["a", "[b,[c]]"]
Input:    arg1 = ["a", "[b,c]"]
Expected: false
```

**Case 3**

```
Input:    arg0 = []
Input:    arg1 = []
Expected: true
```

**Case 4**

```
Input:    arg0 = ["x", "x", "[y,z,z]", "[[a]]"]
Input:    arg1 = ["[[a]]", "x", "[z,y,z]", "x"]
Expected: true
```

**Case 5**

```
Input:    arg0 = ["a", "[b,c]", "d"]
Input:    arg1 = ["a", "[b,x]", "d"]
Expected: false
```
