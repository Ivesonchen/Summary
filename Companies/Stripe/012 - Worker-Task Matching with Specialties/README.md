# Worker-Task Matching with Specialties

| Field | Value |
| --- | --- |
| Company | Stripe |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/stripe/coding-questions/697a5a4e2ae9e181e44b7b95/practice?questionId=697a5a552ae9e181e44b7b96 |

## Problem

You are designing a system to distribute a sequence of tasks among several workers, aiming to **minimize the workload difference** between them. The input consists of a list of worker names and a list of tasks, where each task is defined by a unique integer `id` and a positive integer `duration`.

Tasks are to be assigned sequentially, one at a time, in the given order. For each task, assign it to the worker whose **current total workload** (the sum of durations for all previously assigned tasks) is the **lowest** among all workers. If more than one worker has the minimum workload, choose the worker with the **lexicographically smallest** name.

Return a list of assignment strings in the format `"<task_id>:<worker_name>"`. The order of the returned list can be arbitrary.

**Constraints:**

* 1 ≤ `workers.length` ≤ 1000
* 1 ≤ `tasks.length` ≤ 1000
* 1 ≤ `duration` ≤ 1000
* All worker names are unique, non-empty strings containing only lowercase English letters.

**Example:**

> **Input:**
> workers = ["alice", "bob", "carol"],
> tasks =
> [
>   { "id": 1, "duration": 4 },
>   { "id": 2, "duration": 2 },
>   { "id": 3, "duration": 7 },
>   { "id": 4, "duration": 1 }
> ]
> **Output:** ["1:alice", "2:bob", "3:carol", "4:bob"]
> **Explanation:**
> * Task 1 is assigned to "alice" because all workers start with workload 0, and "alice" is lexicographically smallest.
> * Task 2 is assigned to "bob" because "bob" and "carol" both have workload 0, and "bob" is lexicographically smaller.
> * Task 3 is assigned to "carol" because she has the minimum workload 0.
> * Task 4 is assigned to "bob" because after previous assignments, "bob" has the lowest workload among all workers.
