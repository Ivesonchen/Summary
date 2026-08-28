# Typed Task Lock

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | CONCURRENCY |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6a4d6a3a60d5cca82da2fe22/practice?questionId=6a4d6a5560d5cca82da2fe23 |

## Problem

A machine-learning platform runs many short-lived jobs at the same time, each on its own thread. Every job is one of two types: a **generation** job (`"gen"`) or a **scoring** job (`"score"`). The two kinds of jobs compete for the same hardware in incompatible ways, so the platform needs a coordination rule: jobs of the **same** type may run together, but jobs of **different** types must **never** run at the same time.

Design this coordination primitive, a lock called `MutexTaskLock`. Each job wraps its work between a call to `acquire` and a call to `release`: it calls `acquire` before it starts and must be blocked there until it is safe to run, and it calls `release` once it has finished. The lock must be **thread-safe**, since many threads call `acquire` and `release` concurrently, and it must **not busy-wait** while a job is blocked.

Each job is described by a `SampleTask` with three public fields: `taskId` (a unique integer id), `taskType` (the string `"gen"` or `"score"`), and `duration` (how long the job runs, in seconds).

Implement the `MutexTaskLock` class:

- `MutexTaskLock()`
  Creates the lock in a free state.

- `void acquire(SampleTask task)`
  Blocks the calling thread until **no** job of a different type holds the lock, then registers `task` as the current holder.
  - Any number of jobs of the **same** type may hold the lock at once.
  - While at least one job of one type holds the lock, every job of the other type must wait.

- `void release(SampleTask task)`
  Marks `task` as finished and releases the holding lock. 
  - When the **last** holder of the current type releases, the lock becomes free again, and any waiting threads are unblocked so a job of either type may proceed. 
  - Each `release` call comes from the same thread that made the matching `acquire` call, with exactly one `release` per `acquire` and no invalid, duplicate, or unmatched calls.

Note: Fairness between the two types is not required. The only guarantees are mutual exclusion **between** types and concurrency **within** a type.

**Constraints:**

- `task.taskType` is always either `"gen"` or `"score"`.
- `taskId` values are unique, with 1 ≤ `taskId`.
- 0 ≤ `duration` (seconds); duration affects only how long a job holds the lock, not the locking rules.
- The number of concurrent jobs `n` satisfies 1 ≤ `n` ≤ `$$10^3$$`.
- Every `acquire` call is eventually followed by exactly one matching `release` call from the same thread.

**Example:**

> **Input:**
> ["MutexTaskLock", "acquire", "acquire", "acquire", "release", "release", "release"]
> [[], [1, "gen", 2], [2, "gen", 1], [3, "score", 2], [1, "gen", 2], [2, "gen", 1], [3, "score", 2]]
>
> **Output:**
> [null, null, null, null, null, null, null]
>
> **Explanation:** The test harness creates one thread for each task. Each thread calls `acquire(task)`, runs for `task.duration`, and then calls `release(task)`. The listed tasks may therefore try to acquire the lock concurrently, and the lock decides which tasks are allowed to run at the same time.
>
> Let t1 = new SampleTask(1, "gen", 2), t2 = new SampleTask(2, "gen", 1), and t3 = new SampleTask(3, "score", 2). One valid execution is:
> - `lock.acquire(t1);` // t1 is "gen" and the lock is free, so t1 is granted the lock immediately. Current type = "gen", holders = 1.
> - `lock.acquire(t2);` // t2 is "gen", matching the current type, so it joins without waiting. Holders = 2, so the two gen jobs run concurrently.
> - `lock.acquire(t3);` // t3 is "score", a different type, so this call blocks while any gen job holds the lock.
> - `lock.release(t1);` // One gen job finishes. Holders = 1 and the current type is still "gen", so t3 stays blocked.
> - `lock.release(t2);` // The last gen job finishes. Holders = 0, the lock becomes free, and the blocked t3 is now granted the lock. Current type = "score", holders = 1.
> - `lock.release(t3);` // The score job finishes. Holders = 0 and the lock is free again.
