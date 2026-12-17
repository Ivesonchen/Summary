# Find IPv4 Addresses in Nested Files

| Field | Value |
| --- | --- |
| Company | Verkada |
| Difficulty | MEDIUM |
| Topics | STRING, DEPTH_FIRST_SEARCH |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/verkada/coding-questions/6a0b74f4c84b6e8a3be18c82/practice?questionId=6a0b74fac84b6e8a3be18c83 |

## Problem

You are given `root`, the non-null root node of an in-memory filesystem tree. Each node is either a directory or a file.

Your task is to traverse the entire filesystem tree, scan the text lines stored in every file node, and extract all valid IPv4 addresses. Return the **unique** IPv4 addresses sorted in **lexicographic order**.

Each node is defined as:

```java
class Node {
    String name;
    boolean isFile;
    List<String> lines;
    List<Node> children;
}
```

* If `isFile == true`, the node represents a file. Its `lines` list contains the file content, and its `children` list is empty.
* If `isFile == false`, the node represents a directory. Its `children` list contains its child nodes, and its `lines` list is empty.
* The `name` field is only descriptive and does not affect the result.

An IPv4 address has the format `A.B.C.D`, where each of the four components is an integer from `0` to `255`.

A component must not contain leading zeros unless the component is exactly `"0"`. For example, `"0"` is valid, but `"00"` and `"01"` are not.

An IPv4 address may appear inside a longer line of text and should still be extracted. However, it must not be part of a longer numeric-dot sequence. Therefore, for a matched IP address:

* The character immediately before it, if present, must be neither a digit nor `'.'`.
* The character immediately after it, if present, must be neither a digit nor `'.'`.

**Constraints:**
- Total number of nodes in the tree is at most 10<sup>4</sup>.
- Each IPv4 address is fully contained within a single line.
- Each line has at most 10<sup>3</sup> characters; total characters across all files at most 10<sup>6</sup>.

**Example:**
> **Input:**
> Filesystem Structure:
>   ```
>   root (dir)
>   ├── a.txt (file)
>   └── sub (dir)
>       └── b.txt (file)
>   ```
> "a.txt" lines: ["server at 192.168.1.1 is up", "backup 10.0.0.1", "bad address: 256.1.1.1"]
> "b.txt" lines: ["192.168.1.1 again", "10.255.255.255", "incomplete: 1.2.3"]
>
> **Output:** ["10.0.0.1", "10.255.255.255", "192.168.1.1"]
>
> **Explanation:** Both files are scanned. "192.168.1.1" appears in both but is included only once. "256.1.1.1" is rejected because 256 > 255. "1.2.3" is rejected because it has only three octets. The remaining valid IPs are sorted lexicographically.

## 推荐算法

**显式栈遍历内存树，逐行解析四段数字并用有序集合去重**

仅检查四段数值还不够，例如更长的点分数字串也可能含有四个合格片段。必须同时检查两端相邻字符，排除截取出来的地址。地址长度有上限，每个起点只需向前检查常数个字符。

节点数 n，文本含行边界共 L 个字符，合格出现 h 次，不同地址有 u 个。时间 O(n + L + h log(u + 1))，栈和结果集合空间 O(n + u)。

## 伪代码

```text
将给定内存树的根压栈，准备按字符串字典序排列的去重集合
每次弹出一个节点，目录就把孩子压栈，文件则逐行扫描内容
    遇到数字时，尝试从此处连续解析四段，每两段之间恰好一个点
        每段读 1 至 3 位，值不能超过 255，多位数不能以 0 开头
    若解析失败，换到下一个字符继续
    若串前或串后的紧邻字符是数字或点，放弃这次匹配
    否则将完整地址加入集合，跳过已经读完的地址
遍历完所有节点，按集合顺序返回列表
```

## Solution

```java
import java.util.*;

class Node {
    String name;
    boolean isFile;
    List<String> lines;
    List<Node> children;

    Node(String name, boolean isFile) {
        this.name = name;
        this.isFile = isFile;
        this.lines = new ArrayList<>();
        this.children = new ArrayList<>();
    }
}

class Solution {
    public List<String> findValidIpAddresses(Node root) {
        Set<String> unique = new TreeSet<>();
        collect(root, unique);
        return new ArrayList<>(unique);
    }


    private void collect(Node root, Set<String> unique) {
        if (root == null) {
            return;
        }

        Deque<Node> stack = new ArrayDeque<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            Node node = stack.pop();
            if (node == null) {
                continue;
            }

            if (node.isFile) {
                for (String line : node.lines) {
                    scanLine(line, unique);
                }
                continue;
            }

            for (Node child : node.children) {
                stack.push(child);
            }
        }
    }

    private void scanLine(String line, Set<String> unique) {
        for (int i = 0; i < line.length(); i++) {
            if (!Character.isDigit(line.charAt(i))) {
                continue;
            }

            int end = parseIpv4End(line, i);
            if (end == -1) {
                continue;
            }

            if (hasValidBoundary(line, i, end)) {
                unique.add(line.substring(i, end));
                i = end - 1;
            }
        }
    }

    // Returns the exclusive end index of a valid IPv4 starting at start, or -1 if none.
    private int parseIpv4End(String line, int start) {
        int index = start;

        for (int part = 0; part < 4; part++) {
            int partStart = index;
            int value = 0;

            while (index < line.length()
                && Character.isDigit(line.charAt(index))
                && index - partStart < 3) {
                value = value * 10 + (line.charAt(index) - '0');
                index++;
            }

            int len = index - partStart;
            if (len == 0) {
                return -1;
            }

            if (len > 1 && line.charAt(partStart) == '0') {
                return -1;
            }

            if (value > 255) {
                return -1;
            }

            if (part < 3) {
                if (index >= line.length() || line.charAt(index) != '.') {
                    return -1;
                }
                index++;
            }
        }

        return index;
    }

    // Reject matches embedded in a longer numeric-dot run.
    private boolean hasValidBoundary(String line, int start, int end) {
        if (start > 0) {
            char before = line.charAt(start - 1);
            if (Character.isDigit(before) || before == '.') {
                return false;
            }
        }

        if (end < line.length()) {
            char after = line.charAt(end);
            if (Character.isDigit(after) || after == '.') {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
        test7();
        test8();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");

        Node root = dir("root",
            file("a.txt",
                "server at 192.168.1.1 is up",
                "backup 10.0.0.1",
                "bad address: 256.1.1.1"
            ),
            dir("sub",
                file("b.txt",
                    "192.168.1.1 again",
                    "10.255.255.255",
                    "incomplete: 1.2.3"
                )
            )
        );

        Solution sol = new Solution();
        System.out.println(sol.findValidIpAddresses(root));
        // Expected: [10.0.0.1, 10.255.255.255, 192.168.1.1]
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");

        Node root = file("only.txt",
            "Server [10.0.0.1]:8080 reaches 0.0.0.0 and 255.255.255.255, but 256.0.0.1 and 192.168.001.1 are bad",
            "Compare lex order: 9.0.0.1, 2.0.0.1, and 10.0.0.1 again!"
        );

        Solution sol = new Solution();
        System.out.println(sol.findValidIpAddresses(root));
        // Expected: [0.0.0.0, 10.0.0.1, 2.0.0.1, 255.255.255.255, 9.0.0.1]
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");

        Node root = file("boundary.txt",
            "192.168.1.1.5",
            "999.192.168.1.1",
            "192.168.1.1a",
            "abc192.168.1.1xyz",
            "10.0.0.10",
            "Host: 172.16.0.1 port:8080"
        );

        Solution sol = new Solution();
        System.out.println(sol.findValidIpAddresses(root));
        // Expected: [10.0.0.10, 172.16.0.1, 192.168.1.1]
    }

    private static void test4() {
        System.out.println("===== Test 4 =====");

        Node root = file("mixed-invalid.txt",
            "bad zeros: 01.2.3.4 1.02.3.4 1.2.003.4 1.2.3.04, but valid zeros: 0.0.0.0 and 10.0.0.1",
            "bad ranges: 256.1.1.1 1.256.1.1 1.1.256.1 1.1.1.256, but valid edge: 255.255.255.255"
        );

        Solution sol = new Solution();
        System.out.println(sol.findValidIpAddresses(root));
        // Expected: [0.0.0.0, 10.0.0.1, 255.255.255.255]
    }

    private static void test5() {
        System.out.println("===== Test 5 =====");

        Node root = dir("root",
            dir("empty-dir"),
            file("empty-file.txt"),
            file("blank.txt", "", "   ", "\t"),
            file("notes.txt",
                "no addresses here",
                "just text and symbols !@#$",
                "partial 1.2.3"
            )
        );

        Solution sol = new Solution();
        System.out.println(sol.findValidIpAddresses(root));
        // Expected: []
    }

    private static void test6() {
        System.out.println("===== Test 6 =====");

        Node root = dir("root",
            dir("logs",
                file("app.log",
                    "client 172.16.0.1 connected",
                    "bad 300.1.1.1"
                )
            ),
            dir("configs",
                file("prod.conf",
                    "dns=8.8.8.8",
                    "backup=8.8.4.4"
                )
            ),
            dir("archive",
                file("old.txt",
                    "no valid ip",
                    "999.999.999.999"
                )
            ),
            file("root.txt",
                "root sees 172.16.0.1 again"
            )
        );

        Solution sol = new Solution();
        System.out.println(sol.findValidIpAddresses(root));
        // Expected: [172.16.0.1, 8.8.4.4, 8.8.8.8]
    }

    private static void test7() {
        System.out.println("===== Test 7 =====");

        Node root = dir("L1",
            file("top.txt",
                "top has 10.10.10.10 and bad 10.010.10.10"
            ),
            dir("L2",
                file("mid.txt",
                    "mid repeats 10.10.10.10 and adds 172.16.0.1"
                ),
                dir("L3",
                    dir("L4",
                        file("deep.txt",
                            "deep has 8.8.4.4 and invalid 8.8.8.8.8"
                        )
                    )
                )
            )
        );

        Solution sol = new Solution();
        System.out.println(sol.findValidIpAddresses(root));
        // Expected: [10.10.10.10, 172.16.0.1, 8.8.4.4]
    }

    private static void test8() {
        System.out.println("===== Test 8 =====");

        Node root = file("numeric-dot.txt",
            "bad 1.2.3.4.5 bad",
            "bad 999.1.2.3 bad",
            "bad 1.2.3.999 bad",
            "bad 1111.2.3.4 bad",
            "good x1.2.3.4y good",
            "good 5.6.7.8,"
        );

        Solution sol = new Solution();
        System.out.println(sol.findValidIpAddresses(root));
        // Expected: [1.2.3.4, 5.6.7.8]
    }

    private static Node file(String name, String... lines) {
        Node node = new Node(name, true);
        node.lines = new ArrayList<>(Arrays.asList(lines));
        return node;
    }

    private static Node dir(String name, Node... children) {
        Node node = new Node(name, false);
        node.children = new ArrayList<>(Arrays.asList(children));
        return node;
    }
}
```
