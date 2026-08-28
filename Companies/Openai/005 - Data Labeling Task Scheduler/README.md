# Data Labeling Task Scheduler

| Field | Value |
| --- | --- |
| Company | Openai |
| Difficulty | HARD |
| Topics | GREEDY |
| Interview stage | ONSITE, SCREENING |
| Frequency | 4 |
| Source | https://www.hack2hire.com/question-bank/companies/openai/coding-questions/69fc0e7f574d87bc49005a3c/practice?questionId=69fc0ee4574d87bc49005a3d |

## Problem

A data labeling platform manages tasks, human annotators, and AI models. Each entity is represented by a 1-indexed string ID.

You are given integers `totalTask`, `totalModel`, `totalHuman`, and `k`:

* Tasks are labeled `"t1"`, `"t2"`, ..., `"t{totalTask}"`.
* Models are labeled `"m1"`, `"m2"`, ..., `"m{totalModel}"`.
* Human annotators are labeled `"h1"`, `"h2"`, ..., `"h{totalHuman}"`.

An assignment is represented as `[task, model, human]`, meaning the specified human annotates the specified task using the specified model. A task may appear in multiple assignments, meaning the same task can be annotated by multiple humans and paired with multiple models. 

Return **any valid schedule** as a list of assignments such that:

* Each human appears in at least `k` assignments.
* The same human cannot annotate the same task more than once.
* Every assignment uses valid task, model, and human IDs within the given ranges.

If no valid schedule exists, return an empty list.

**Constraints:**
- 1 ≤ `totalTask`, `totalModel`, `totalHuman` ≤ 100
- 0 ≤ `k` ≤ `totalTask`

**Example 1:**

> **Input:** totalTask = 3, totalModel = 1, totalHuman = 2, k = 2
> **Output:** [["t1", "m1", "h1"], ["t2", "m1", "h2"], ["t2", "m1", "h1"], ["t3", "m1", "h2"]]
> **Explanation:** This is one of the possible answers. Each human annotates 2 distinct tasks: "h1" works on "t1" and "t2", while "h2" works on "t2" and "t3". Neither human annotates the same task twice, and both satisfy the minimum requirement of k = 2 assignments.

**Example 2:**

> **Input:** totalTask = 1, totalModel = 1, totalHuman = 1, k = 1
> **Output:** [["t1", "m1", "h1"]]

**Example 3:**

> **Input:** totalTask = 2, totalModel = 3, totalHuman = 3, k = 2
> **Output:** [["t1", "m1", "h1"], ["t2", "m1", "h2"], ["t1", "m1", "h3"], ["t2", "m1", "h1"], ["t1", "m1", "h2"], ["t2", "m1", "h3"]]
