# User Journey Paths

| Field | Value |
| --- | --- |
| Company | Whatnot |
| Difficulty | MEDIUM |
| Topics | TRIE |
| Interview stage | SCREENING, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/whatnot/coding-questions/6a2091bf8b879849ebc118ab/practice?questionId=6a2091c38b879849ebc118ad |

## Problem

*(This question is a variation of the LeetCode question [208. Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a list of user action logs `logs`, where each log entry is a list of exactly three strings: `[userId, timestamp, action]`. The `timestamp` is a numeric string used only for ordering. For each user, their actions must be processed in ascending order of the integer value of `timestamp`, not lexicographic order. Each user has distinct timestamp values.

Build a **User Journey Trie** from all users' action sequences. For each user, their sorted actions form one path in the Trie. Each Trie node represents an action at a specific depth. The count of a node is the number of distinct users whose journey passes through that exact prefix.

Return a list of strings representing the Trie, where each string represents one node with the following formatting rules:
- The root is implicit and should not be included in the output.
- Root children are at depth `0`.
- A depth-0 node is formatted as:`"<action> (<count>)"`
- A node at depth `d >= 1` is formatted with `2 * depth` dots followed by `"> "`, for example:
  - depth 1: `"..> action (count)"`
  - depth 2: `"....> action (count)"`
  - depth 3: `"......> action (count)"`

- Children under the same node must be listed in lexicographic order by action name.
- If `logs` is empty, return an empty list.

**Constraints:**

- 0 <= `logs.size()`<= `$$10^5$$`
- `logs[i].length == 3`
- `userId`, `timestamp`, and `action` are non-empty strings
- `timestamp` represents a non-negative integer

**Example 1:**

> **Input:** logs = [["100", "1000", "A"], ["300", "1150", "A"], ["200", "1200", "B"], ["100", "1200", "B"], ["100", "1300", "C"], ["200", "1400", "A"], ["300", "1500", "B"], ["300", "1550", "B"], ["100", "1560", "D"]]
> **Output:** ["A (2)", "..> B (2)", "....> B (1)", "....> C (1)", "......> D (1)", "B (1)", "..> A (1)"]
> **Explanation:** After sorting each user's logs by integer timestamp, the journeys are:
> - User "100": A -> B -> C -> D
> - User "200": B -> A
> - User "300": A -> B -> B
>
> Users "100" and "300" share the prefix A -> B, so those nodes have a count 2. Under the shared A -> B node, user "300" continues with B, while user "100" continues with C -> D. Since children are sorted lexicographically, B appears before C.
> ```
> A (2)
> ..> B (2)
> ....> C (1)
> ......> D (1)
> ....> B (1)
> B (1)
> ..> A (1)
> ```

**Example 2:**

> **Input:** logs = [["100", "1", "A"], ["101", "2", "A"], ["100", "3", "B"], ["102", "4", "B"], ["101", "5", "C"], ["100", "6", "C"], ["103", "7", "A"], ["103", "8", "B"]]
> **Output:** ["A (3)", "..> B (2)", "....> C (1)", "..> C (1)", "B (1)"]

**Example 3:**

> **Input:** logs = [["1", "300", "C"], ["1", "100", "A"], ["1", "200", "B"], ["2", "200", "X"], ["2", "100", "Y"]]
> **Output:** ["A (1)", "..> B (1)", "....> C (1)", "Y (1)", "..> X (1)"]

## 推荐算法

**按用户还原时间线，用有序前缀树统计路径人数**

每人只插入一条按时间排序的路径，所以经过某个节点的次数就是拥有该完整前缀的用户数。相同动作若属于不同前缀就不能合并。输出时用显式栈做先序遍历，长路径不会耗尽调用栈。

日志数 n，输出总字符数 L。时间戳位数与单个名称长度按有界计，建树和排序时间 O(n log(n + 1))，输出时间 O(L)，含结果空间 O(n + L)。

## 伪代码

```text
按用户分组，时间戳按非负大整数而非字符串解析
对每名用户，将记录按时间升序排列，从空根开始
    逐个沿动作名进入子节点，缺少就新建，每经过一次就把节点人数加一
将根的孩子按动作名字典序倒序压栈，深度记为 0，不输出空根
每次弹出一个节点和深度 d
    深度 0 不加前缀，其他深度先写 2d 个点，再写大于号和一个空格
    追加「动作 (人数)」组成一行
    将本节点的孩子倒序压栈，深度加一，使字典序最小的孩子先输出
返回所有行，空日志返回空列表
```

## Solution

```java
import java.math.BigInteger;
import java.util.*;

class TrieNode {
    int count;
    final TreeMap<String, TrieNode> children = new TreeMap<>();
}

class Solution {
    private record Event(BigInteger time, String action) {}
    private record Frame(String action, TrieNode node, int depth) {}

    public List<String> buildActionSummary(List<List<String>> logs) {
        Map<String, List<Event>> users = new HashMap<>();
        for (List<String> log : logs) {
            users.computeIfAbsent(log.get(0), k -> new ArrayList<>())
                 .add(new Event(new BigInteger(log.get(1)), log.get(2)));
        }
        TrieNode root = new TrieNode();
        for (List<Event> events : users.values()) {
            events.sort(Comparator.comparing(Event::time));
            TrieNode node = root;
            for (Event event : events) {
                node = node.children.computeIfAbsent(event.action(), k -> new TrieNode());
                node.count++;
            }
        }
        List<String> result = new ArrayList<>();
        Deque<Frame> stack = new ArrayDeque<>();
        pushChildren(root, 0, stack);
        while (!stack.isEmpty()) {
            Frame current = stack.pop();
            int depth = current.depth();
            String prefix = depth == 0 ? "" : ".".repeat(2 * depth) + "> ";
            result.add(prefix + current.action() + " (" + current.node().count + ")");
            pushChildren(current.node(), depth + 1, stack);
        }
        return result;
    }

    private void pushChildren(TrieNode node, int depth, Deque<Frame> stack) {
        for (var entry : node.children.descendingMap().entrySet()) {
            stack.push(new Frame(entry.getKey(), entry.getValue(), depth));
        }
    }
}
```

## Signature

```java
public List<String> buildActionSummary(List<List<String>> logs)
```

## Test cases

**Case 1**

```
Input:    logs = [["100", "1000", "A"], ["300", "1150", "A"], ["200", "1200", "B"], ["100", "1200", "B"], ["100", "1300", "C"], ["200", "1400", "A"], ["300", "1500", "B"], ["300", "1550", "B"], ["100", "1560", "D"]]
Expected: ["A (2)", "..> B (2)", "....> B (1)", "....> C (1)", "......> D (1)", "B (1)", "..> A (1)"]
```

**Case 2**

```
Input:    logs = [["100", "1", "A"], ["101", "2", "A"], ["100", "3", "B"], ["102", "4", "B"], ["101", "5", "C"], ["100", "6", "C"], ["103", "7", "A"], ["103", "8", "B"]]
Expected: ["A (3)", "..> B (2)", "....> C (1)", "..> C (1)", "B (1)"]
```

**Case 3**

```
Input:    logs = [["1", "300", "C"], ["1", "100", "A"], ["1", "200", "B"], ["2", "200", "X"], ["2", "100", "Y"]]
Expected: ["A (1)", "..> B (1)", "....> C (1)", "Y (1)", "..> X (1)"]
```

**Case 4**

```
Input:    logs = [["1", "10", "B"], ["1", "2", "A"], ["2", "1", "A"], ["2", "11", "C"]]
Expected: ["A (2)", "..> B (1)", "..> C (1)"]
```

**Case 5**

```
Input:    logs = [["1", "100", "A"], ["1", "200", "B"], ["1", "300", "B"], ["2", "100", "A"], ["2", "200", "B"]]
Expected: ["A (2)", "..> B (2)", "....> B (1)"]
```

**Case 6**

```
Input:    logs = []
Expected: []
```

**Case 7**

```
Input:    logs = [["1", "100", "X"]]
Expected: ["X (1)"]
```
