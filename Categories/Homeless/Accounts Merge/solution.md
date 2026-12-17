# Accounts Merge

| Field | Value |
| --- | --- |
| Category | Homeless |
| Source | <https://github.com/grandyang/leetcode/issues/721> |

## Problem

```text
accounts = [["John", "johnsmith@mail.com", "john00@mail.com"], ["John", "johnnybravo@mail.com"], ["John", "johnsmith@mail.com", "john_newyork@mail.com"], ["Mary", "mary@mail.com"]]
Output: [["John", 'john00@mail.com', 'john_newyork@mail.com', 'johnsmith@mail.com'],  ["John", "johnnybravo@mail.com"], ["Mary", "mary@mail.com"]]
```

**Explanation**

- The first and third John's are the same person as they have the common email "johnsmith@mail.com".
- The second John and Mary are different people as none of their email addresses are used by other accounts.

```text
We could return these lists in any order, for example the answer [['Mary', 'mary@mail.com'], ['John', 'johnnybravo@mail.com'],
['John', 'john00@mail.com', 'john_newyork@mail.com', 'johnsmith@mail.com']] would still be accepted.
```

## 推荐算法

**按邮箱连边，再找连通分量**

同名不代表同一个人，真正的证据是共享邮箱。把一条记录中的邮箱都连到它的第一个邮箱，就能保留所有间接联系，不必把邮箱两两连接。每次从未访问的邮箱出发，整片连通区域就是一个人的邮箱集合。

设 m 为邮箱出现次数，u 为不同邮箱数。按一次字符串比较为单位，平均时间 O(m + u log u)，空间 O(m + u)。

## 伪代码

```text
建立「邮箱 → 姓名」和「邮箱 → 相邻邮箱」两张表
对每个账户，把首个邮箱与其余邮箱双向连接；单个邮箱也要建点
对每个尚未归组的邮箱：
    标记它并放入队列，新建本组清单
    只要队列非空，取出队首邮箱加到清单中
        把它尚未归组的邻居标记并入队
    将本组邮箱按字典序排列，在最前面放上姓名
返回所有账户清单
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        Map<String, String> owner = new HashMap<>();
        Map<String, List<String>> graph = new HashMap<>();
        for (List<String> account : accounts) {
            String first = account.get(1);
            for (int i = 1; i < account.size(); i++) {
                String email = account.get(i);
                owner.put(email, account.get(0));
                graph.computeIfAbsent(email, key -> new ArrayList<>());
                if (i > 1) {
                    graph.get(first).add(email);
                    graph.get(email).add(first);
                }
            }
        }
        List<List<String>> result = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        for (String start : graph.keySet()) {
            if (!seen.add(start)) continue;
            Queue<String> queue = new ArrayDeque<>();
            queue.add(start);
            List<String> group = new ArrayList<>();
            while (!queue.isEmpty()) {
                String email = queue.remove();
                group.add(email);
                for (String next : graph.get(email)) {
                    if (seen.add(next)) queue.add(next);
                }
            }
            Collections.sort(group);
            group.add(0, owner.get(start));
            result.add(group);
        }
        return result;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {

}
```
