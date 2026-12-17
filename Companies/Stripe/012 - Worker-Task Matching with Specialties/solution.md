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

## 推荐算法

**用按累计工时和姓名排序的小根堆依次派工**

分配下一项任务时，只看此前的总工时，不能先按任务时长重排。堆顶是工时最少且同分时名字最靠前的人。每次只有接单者的工时变化，更新他的记录就足够。

工人数 w，任务数 n，姓名比较按常量计。逐个建堆并派工的时间 O((w + n) log(w + 1))，堆空间 O(w)，结果空间 O(n)。

## 伪代码

```text
建立按工时升序、再按姓名字典序排列的小根堆
让每名工人以工时 0 入堆
按给定顺序处理任务
    取出堆顶工人，把「任务编号:姓名」追加到分配表
    将任务时长加到该工人的累计工时，带着新工时重新入堆
返回分配表
```

## Solution

```java
import java.util.*;

class Task {
    int id;
    int duration;
    public Task(int id, int duration) {
        this.id = id;
        this.duration = duration;
    }
}

class Entry {
    int currentWorkload;
    String workerName;
    Entry(int currentWorkload, String workerName) {
        this.currentWorkload = currentWorkload;
        this.workerName = workerName;
    }
}

public class Solution {
    public List<String> assignTasks(List<String> workers, List<Task> tasks) {
        PriorityQueue<Entry> heap = new PriorityQueue<>(
            (a, b) -> {
                if (a.currentWorkload != b.currentWorkload)
                    return Integer.compare(a.currentWorkload, b.currentWorkload);
                return a.workerName.compareTo(b.workerName);
            }
        );
        for (String worker : workers) {
            heap.offer(new Entry(0, worker));
        }

        List<String> result = new ArrayList<>();
        for (Task task : tasks) {
            Entry entry = heap.poll();
            result.add(task.id + ":" + entry.workerName);
            heap.offer(new Entry(entry.currentWorkload + task.duration, entry.workerName));
        }
        return result;
    }

    public static void test1() {
        System.out.println("===== Test 1 =====");
        Solution solution = new Solution();
        List<String> workers = Arrays.asList("alice", "bob", "carol");
        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task(1, 4));
        tasks.add(new Task(2, 2));
        tasks.add(new Task(3, 7));
        tasks.add(new Task(4, 1));
        List<String> res = solution.assignTasks(workers, tasks);
        System.out.println(res);  // Expected: [1:alice, 2:bob, 3:carol, 4:bob]
    }

    public static void test2() {
        System.out.println("===== Test 2 =====");
        Solution solution = new Solution();
        List<String> workers = Arrays.asList("alice", "bob");
        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task(1, 1));
        tasks.add(new Task(2, 1));
        tasks.add(new Task(3, 1));
        List<String> res = solution.assignTasks(workers, tasks);
        System.out.println(res);  // Expected: [1:alice, 2:bob, 3:alice]
    }

    public static void test3() {
        System.out.println("===== Test 3 =====");
        Solution solution = new Solution();
        List<String> workers = Arrays.asList("alice", "bob", "carol", "dave", "eve");
        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task(1, 10));
        tasks.add(new Task(2, 5));
        tasks.add(new Task(3, 3));
        tasks.add(new Task(4, 8));
        tasks.add(new Task(5, 2));
        tasks.add(new Task(6, 7));
        tasks.add(new Task(7, 1));
        tasks.add(new Task(8, 4));
        List<String> res = solution.assignTasks(workers, tasks);
        System.out.println(res);  // Expected: [1:alice, 2:bob, 3:carol, 4:dave, 5:eve, 6:eve, 7:carol, 8:carol]
    }

    public static void test4() {
        System.out.println("===== Test 4 =====");
        Solution solution = new Solution();
        List<String> workers = Arrays.asList("alice");
        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task(1, 5));
        tasks.add(new Task(2, 3));
        tasks.add(new Task(3, 2));
        List<String> res = solution.assignTasks(workers, tasks);
        System.out.println(res);  // Expected: [1:alice, 2:alice, 3:alice]
    }

    public static void test5() {
        System.out.println("===== Test 5 =====");
        Solution solution = new Solution();
        List<String> workers = Arrays.asList("zebra", "alice", "bob");
        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task(1, 5));
        tasks.add(new Task(2, 5));
        tasks.add(new Task(3, 5));
        List<String> res = solution.assignTasks(workers, tasks);
        System.out.println(res);  // Expected: [1:alice, 2:bob, 3:zebra]
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
    }
}
```
