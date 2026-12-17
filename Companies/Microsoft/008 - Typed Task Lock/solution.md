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

## 推荐算法

**用同一监视器保护当前任务类型和持有者数量**

同类任务可以并行，只有检查和更新锁状态时才需要互斥。异类任务等待时要释放监视器，让持有者有机会退出。唤醒并不保证轮到自己，所以每次醒来都要重新判断类型，题目不要求两类之间公平。

有 w 个等待线程。无竞争时获取和普通释放时间 O(1)，最后一次释放唤醒全部线程需 O(w + 1) 时间，实际等待时长无固定上界。锁自身空间 O(1)，等待线程记录占 O(w) 空间。

## 伪代码

```text
初始化时没有持有类型，运行数为 0
申请时检查任务类型是 gen 或 score，再进入监视器
    只要锁正由另一类型持有，就释放监视器并等待，醒来重新检查
    若等待被中断，恢复线程的中断标记并抛出 IllegalStateException
    若锁空闲就登记本次类型，将运行数加一后退出监视器
任务在线程中运行，结束后进入同一监视器释放
    若没有持有者或类型不符就报错，否则将运行数减一
    只有最后一个持有者退出时才清空类型并唤醒全部等待线程
```

## Solution

```java
import java.util.*;
import java.util.concurrent.*;

class SampleTask {
    int taskId;
    String taskType;
    int duration;

    SampleTask(int taskId, String taskType, int duration) {
        this.taskId = taskId;
        this.taskType = taskType;
        this.duration = duration;
    }
}

class TaskRunStats {
    private final Map<String, Integer> activeCount;
    private final Map<String, Boolean> sameTypeOverlap;
    private int startedCount;
    private int finishedCount;
    private boolean mixedOverlap;
    private boolean interrupted;

    TaskRunStats() {
        this.activeCount = new HashMap<>();
        this.sameTypeOverlap = new HashMap<>();
        this.startedCount = 0;
        this.finishedCount = 0;
        this.mixedOverlap = false;
        this.interrupted = false;
    }

    public synchronized void enter(SampleTask task) {
        int sameActive = getActiveCount(task.taskType);
        int otherActive = 0;

        // Sum active tasks of every other type to detect a forbidden mix
        for (String type : activeCount.keySet()) {
            if (!type.equals(task.taskType)) {
                otherActive = otherActive + activeCount.get(type);
            }
        }

        if (sameActive > 0) {
            sameTypeOverlap.put(task.taskType, true);
        }

        if (otherActive > 0) {
            mixedOverlap = true;
        }

        activeCount.put(task.taskType, sameActive + 1);
        startedCount = startedCount + 1;
    }

    public synchronized void exit(SampleTask task) {
        int count = getActiveCount(task.taskType);

        if (count <= 1) {
            activeCount.remove(task.taskType);
        } else {
            activeCount.put(task.taskType, count - 1);
        }

        finishedCount = finishedCount + 1;
    }

    public synchronized void markInterrupted() {
        interrupted = true;
    }

    public synchronized boolean hasMixedOverlap() {
        return mixedOverlap;
    }

    public synchronized boolean hasSameTypeOverlap(String taskType) {
        if (!sameTypeOverlap.containsKey(taskType)) {
            return false;
        }

        return sameTypeOverlap.get(taskType);
    }

    public synchronized boolean allCompleted(int totalTasks) {
        return startedCount == totalTasks && finishedCount == totalTasks && !interrupted;
    }

    public synchronized int getStartedCount() {
        return startedCount;
    }

    private int getActiveCount(String taskType) {
        if (!activeCount.containsKey(taskType)) {
            return 0;
        }

        return activeCount.get(taskType);
    }
}

class MutexTaskLock {
    private static final int TEST_UNIT_MILLIS = 100;
    private static final int ARRIVAL_STAGGER_MILLIS = TEST_UNIT_MILLIS / 2;

    private final Object monitor;
    private String currentType;
    private int runningCount;

    public MutexTaskLock() {
        this.monitor = new Object();
        this.currentType = null;
        this.runningCount = 0;
    }

    public void acquire(SampleTask task) {
        validateTask(task);

        synchronized (monitor) {
            // Block while a different task type currently holds the lock
            while (currentType != null && !currentType.equals(task.taskType)) {
                try {
                    monitor.wait();
                } catch (InterruptedException error) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException("Thread interrupted while waiting for task lock");
                }
            }

            // Claim the type when this task is the first holder
            if (currentType == null) {
                currentType = task.taskType;
            }

            runningCount = runningCount + 1;
        }
    }

    public void release(SampleTask task) {
        validateTask(task);

        synchronized (monitor) {
            // Release one holder of the current task type.
            if (runningCount == 0 || currentType == null || !currentType.equals(task.taskType)) {
                throw new IllegalArgumentException("Task does not hold the lock");
            }

            runningCount = runningCount - 1;

            // Free the lock and wake all waiters once the last holder leaves
            if (runningCount == 0) {
                currentType = null;
                monitor.notifyAll();
            }
        }
    }

    private void validateTask(SampleTask task) {
        if (task == null) {
            throw new IllegalArgumentException("Task must not be null");
        }

        if (!"gen".equals(task.taskType) && !"score".equals(task.taskType)) {
            throw new IllegalArgumentException("Task type must be gen or score");
        }
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");
        MutexTaskLock lock = new MutexTaskLock();
        List<SampleTask> tasks = new ArrayList<>();
        tasks.add(new SampleTask(3, "gen", 2));
        tasks.add(new SampleTask(4, "gen", 1));
        tasks.add(new SampleTask(5, "score", 2));
        tasks.add(new SampleTask(6, "score", 1));
        tasks.add(new SampleTask(7, "gen", 1));

        TaskRunStats stats = runTasks(tasks, lock);
        System.out.println(stats.allCompleted(tasks.size())); // Expected: true
        System.out.println(stats.hasMixedOverlap()); // Expected: false
        System.out.println(stats.hasSameTypeOverlap("gen")); // Expected: true
        System.out.println(stats.hasSameTypeOverlap("score")); // Expected: true
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");
        MutexTaskLock lock = new MutexTaskLock();
        List<SampleTask> tasks = new ArrayList<>();
        tasks.add(new SampleTask(1, "gen", 3));
        tasks.add(new SampleTask(2, "score", 1));
        tasks.add(new SampleTask(3, "gen", 1));
        tasks.add(new SampleTask(4, "score", 1));

        List<Integer> arrivalDelaysMillis = new ArrayList<>();
        arrivalDelaysMillis.add(0);
        arrivalDelaysMillis.add(1 * ARRIVAL_STAGGER_MILLIS);
        arrivalDelaysMillis.add(2 * ARRIVAL_STAGGER_MILLIS);
        arrivalDelaysMillis.add(3 * ARRIVAL_STAGGER_MILLIS);

        TaskRunStats stats = runTasksStaggered(tasks, arrivalDelaysMillis, lock);
        System.out.println(stats.allCompleted(tasks.size())); // Expected: true
        System.out.println(stats.getStartedCount()); // Expected: 4
        System.out.println(stats.hasMixedOverlap()); // Expected: false
        System.out.println(stats.hasSameTypeOverlap("gen")); // Expected: true
        System.out.println(stats.hasSameTypeOverlap("score")); // Expected: true
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");
        MutexTaskLock lock = new MutexTaskLock();
        List<SampleTask> tasks = new ArrayList<>();
        tasks.add(new SampleTask(1, "score", 2));
        tasks.add(new SampleTask(2, "score", 2));
        tasks.add(new SampleTask(3, "score", 1));

        TaskRunStats stats = runTasks(tasks, lock);
        System.out.println(stats.allCompleted(tasks.size())); // Expected: true
        System.out.println(stats.hasMixedOverlap()); // Expected: false
        System.out.println(stats.hasSameTypeOverlap("score")); // Expected: true
    }

    private static void test4() {
        System.out.println("===== Test 4 =====");
        MutexTaskLock lock = new MutexTaskLock();
        List<SampleTask> scoreTasks = new ArrayList<>();
        scoreTasks.add(new SampleTask(1, "score", 1));
        scoreTasks.add(new SampleTask(2, "score", 1));

        List<SampleTask> genTasks = new ArrayList<>();
        genTasks.add(new SampleTask(3, "gen", 1));
        genTasks.add(new SampleTask(4, "gen", 1));

        TaskRunStats firstStats = runTasks(scoreTasks, lock);
        TaskRunStats secondStats = runTasks(genTasks, lock);
        System.out.println(firstStats.allCompleted(scoreTasks.size())); // Expected: true
        System.out.println(secondStats.allCompleted(genTasks.size())); // Expected: true
        System.out.println(firstStats.hasMixedOverlap() || secondStats.hasMixedOverlap()); // Expected: false
        System.out.println(secondStats.hasSameTypeOverlap("gen")); // Expected: true
    }

    private static void test5() {
        System.out.println("===== Test 5 =====");
        MutexTaskLock lock = new MutexTaskLock();
        List<SampleTask> tasks = new ArrayList<>();
        tasks.add(new SampleTask(1, "gen", 0));

        TaskRunStats stats = runTasks(tasks, lock);
        System.out.println(stats.allCompleted(tasks.size())); // Expected: true
        System.out.println(stats.hasMixedOverlap()); // Expected: false
        System.out.println(stats.hasSameTypeOverlap("gen")); // Expected: false
    }

    private static TaskRunStats runTasks(List<SampleTask> tasks, MutexTaskLock lock) {
        if (tasks == null || lock == null) {
            throw new IllegalArgumentException("Tasks and lock must not be null");
        }

        List<Integer> arrivalDelaysMillis = new ArrayList<>();
        for (int i = 0; i < tasks.size(); i++) {
            arrivalDelaysMillis.add(0);
        }

        return runTasksStaggered(tasks, arrivalDelaysMillis, lock);
    }

    private static TaskRunStats runTasksStaggered(List<SampleTask> tasks, List<Integer> arrivalDelaysMillis,
            MutexTaskLock lock) {
        if (tasks == null || arrivalDelaysMillis == null || tasks.size() != arrivalDelaysMillis.size()
                || lock == null) {
            throw new IllegalArgumentException("Tasks, arrival delays, and lock must not be null or mismatched");
        }

        TaskRunStats stats = new TaskRunStats();
        CountDownLatch ready = new CountDownLatch(tasks.size());
        CountDownLatch start = new CountDownLatch(1);
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < tasks.size(); i++) {
            SampleTask task = tasks.get(i);
            int arrivalDelayMillis = arrivalDelaysMillis.get(i);

            Thread thread = new Thread(() -> {
                ready.countDown();

                try {
                    start.await();
                    Thread.sleep(arrivalDelayMillis);
                    runTask(task, lock, stats);
                } catch (InterruptedException error) {
                    stats.markInterrupted();
                    Thread.currentThread().interrupt();
                }
            });
            threads.add(thread);
        }

        for (Thread thread : threads) {
            thread.start();
        }

        try {
            ready.await();
        } catch (InterruptedException error) {
            stats.markInterrupted();
            Thread.currentThread().interrupt();
        }

        start.countDown();

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException error) {
                stats.markInterrupted();
                Thread.currentThread().interrupt();
            }
        }

        return stats;
    }

    private static void runTask(SampleTask task, MutexTaskLock lock, TaskRunStats stats) throws InterruptedException {
        boolean acquired = false;
        boolean entered = false;

        try {
            lock.acquire(task);
            acquired = true;
            stats.enter(task);
            entered = true;
            Thread.sleep((long) task.duration * TEST_UNIT_MILLIS);
        } finally {
            if (entered) {
                stats.exit(task);
            }

            if (acquired) {
                lock.release(task);
            }
        }
    }
}
```
