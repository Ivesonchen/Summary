# Incremental Task Scheduler

| Field | Value |
| --- | --- |
| Company | Linkedin |
| Difficulty | HARD |
| Topics | GRAPH, DEPTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/linkedin/coding-questions/68a61c743a368733bb10424b/practice?questionId=68a61ebd3a368733bb10424d |

## Problem

You are designing a project task scheduler where each task may depend on other tasks. Every task has a **unique** string `id` and a list of prerequisite tasks (`dependencies`) that must be completed before it can be executed.

Implement the `TaskScheduler` class. A structure of the `Task` object is as follows:

``` java
class Task {
    String id;  // Unique identifier
    List<Task> dependencies; // List of prerequisite tasks
    ...
}
```
The `TaskScheduler` class should support the following operations:

* `TaskScheduler()`  Initializes an empty scheduler system.

* `boolean addTask(Task task)`  Adds a task with a unique `id` and a list of dependencies to the system.  
  - If `task` is valid and does not introduce a cycle, the task is added, and returns `true`.  
  - If adding `task` introduces a **circular dependency**, returns `false`.  
  - If a task with the same `id` has already been added, return `false`.

* `String execute()` Returns the `id` of the next executable task, as the one whose dependencies have all been completed and has not yet been executed.  
  * After returning, mark the task as executed.  
  * If no tasks are available to execute, return `""`.  
  * If multiple tasks are ready to execute, the task with the smallest `id` should be chosen first.

**Constraints:**

* Each task's `id` is unique.
* `$$1$$` ≤ total tasks ≤ `$$10⁴$$`.

 **Example:**
>
> **Input:**
> \["TaskScheduler", "addTask", "execute", "addTask", "execute", "addTask", "execute", "addTask", "execute", "execute", "execute"]
> \[\[], \["A", \[]], \[], \["B", \["A"]], \[], \["D", \["C"]], \[], \["C", \[]], \[], \[], \[]]
>
> **Output:**
> \[null, true, "A", true, "B", true, "", true, "C", "D", ""]
>
> **Explanation:**
>
> * `TaskScheduler tl = new TaskScheduler();`
> * `tl.addTask(new Task("A", []));` // Returns true. Adds "A" with no dependencies; "A" is ready to execute immediately.
> * `tl.execute();` // Returns "A". "A" is executed and removed from pending tasks.
> * `tl.addTask(new Task("B", ["A"]));` // Returns true. "B" depends on "A", which is already executed, so "B" is immediately ready.
> * `tl.execute();` // Returns "B". "B" is executed since all prerequisites are complete.
> * `tl.addTask(new Task("D", ["C"]));` // Returns true. "D" depends on "C", which has not been added yet; "D" cannot execute yet.
> * `tl.execute();` // Returns "". No task is ready since "D" is waiting for "C".
> * `tl.addTask(new Task("C", []));` // Returns true. Adds "C" with no dependencies, so "C" is ready to execute.
> * `tl.execute();` // Returns "C". Executes "C", which makes "D" ready.
> * `tl.execute();` // Returns "D". Executes "D" since its only prerequisite ("C") is now done.
> * `tl.execute();` // Returns "". All tasks have been executed; nothing is left to run.
