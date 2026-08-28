# Level Order Task Scheduling

| Field | Value |
| --- | --- |
| Company | Snapchat |
| Difficulty | MEDIUM |
| Topics | GRAPH |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/snapchat/coding-questions/6938fd66b03e15724c2174bb/practice?questionId=693903ffb03e15724c2174c5 |

## Problem

*(This question is a variation of the LeetCode question [210. Course Schedule II](https://leetcode.com/problems/course-schedule-ii/). If you haven't completed that question yet, it is recommended to solve it first.)*

A company is asked to efficiently schedule a set of tasks, each identified by a unique, non-empty lowercase string. Tasks have dependencies: each dependency is a pair `[fromTask, toTask]`, meaning `fromTask` must finish before `toTask` can begin.

The company has **unlimited machines** available, so at any given time, all tasks that are ready (no unmet dependencies) can be run in parallel. Your job is to determine the schedule by grouping tasks that can be executed together at each time step. The schedule should be a list of groups, where:
- Each group contains all tasks that start at the same time.
- The order of groups reflects the overall execution order (earlier groups must finish before later groups can begin).
- Within each group, tasks must be ordered in **lexicographic** order.

Return an empty list if it's not possible to finish all tasks.

**Constraints:**
- 1 ≤ `dependencies.length` ≤ 10<sup>4</sup>
- Each dependency is a pair of two non-empty lowercase strings.
- Task names are unique across all dependencies.

**Example 1:**
> **Input:** dependencies = [["a", "b"], ["c", "d"], ["e", "f"]]
> **Output:** [["a", "c", "e"], ["b", "d", "f"]]
> **Explanation:** Tasks "a", "c", and "e" do not depend on any other task, so they can all start at the same time in the first group. "b" depends on "a", "d" depends on "c", and "f" depends on "e", so all three can only be started after their respective prerequisites have completed. They form the second group and can be run together.

**Example 2:**
> **Input:** dependencies = [["a", "b"], ["c", "b"]]
> **Output:** [["a", "c"], ["b"]]

**Example 3:**
> **Input:** dependencies = [["a", "b"], ["b", "a"]]
> **Output:** []

## Signature

```java
public List<List<String>> parallelTaskOrder(List<List<String>> dependencies)
```

## Test cases

**Case 1**

```
Input:    dependencies = [["a", "b"], ["c", "d"], ["e", "f"]]
Expected: [["a", "c", "e"], ["b", "d", "f"]]
```

**Case 2**

```
Input:    dependencies = [["a", "b"], ["c", "b"]]
Expected: [["a", "c"], ["b"]]
```

**Case 3**

```
Input:    dependencies = [["a", "b"], ["b", "a"]]
Expected: []
```

**Case 4**

```
Input:    dependencies = [["a", "b"], ["b", "c"], ["a", "c"]]
Expected: [["a"], ["b"], ["c"]]
```

**Case 5**

```
Input:    dependencies = [["a", "b"], ["a", "c"], ["b", "d"], ["c", "d"], ["d", "e"]]
Expected: [["a"], ["b", "c"], ["d"], ["e"]]
```

**Case 6**

```
Input:    dependencies = [["x", "y"]]
Expected: [["x"], ["y"]]
```

**Case 7**

```
Input:    dependencies = []
Expected: []
```

**Case 8**

```
Input:    dependencies = [["a", "b"], ["b", "c"], ["c", "d"], ["d", "a"]]
Expected: []
```
