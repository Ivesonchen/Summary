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
