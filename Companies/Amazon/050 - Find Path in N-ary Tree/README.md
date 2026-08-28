# Find Path in N-ary Tree

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | SCREENING, ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/6772e0d9dd9437f8aa275b00/practice?questionId=6772e2e1dd9437f8aa275b01 |

## Problem

Given the root of an N-ary tree and a sequence of integers representing a path, determine whether this path exists in the tree. Each node in the tree may have multiple children, and node values are not guaranteed to be unique. A valid path must start from the root but does not need to end at a leaf node.

**Constraints:**
- The number of nodes in the tree is in the range `$$[1, 10^4]$$`
- `$$1 \leq \text{Node.val} \leq 10^5$$`
- `$$1 \leq \text{path.length} \leq 1000$$`
- The tree is a valid N-ary tree.
- The path consists of integers representing node values.

**Example 1:**
> **Input:** 
> - Tree Structure:
>   ```
>            1
>         /  |  \
>       2    3    2
>      /          / \
>     5          4   3
>   ```
> - path = [1, 2, 5]  
>
> **Output:** true
**Explanation:** The path [1, 2, 5] exists starting from the root node 1, then to child node 2, and finally to child node 5.

**Example 2:**
> **Input:** 
> - Tree Structure:
>   ```
>             1
>           /   \
>         2       3
>      / | \      / \
>     3  4  4    4   5
>     |
>     6
>   ```
> - path = [3, 5]  
>
> **Output:** false
**Explanation:** The path [3, 5] exists in the tree but it's not a valid path because it's doesn't start from the root node.
