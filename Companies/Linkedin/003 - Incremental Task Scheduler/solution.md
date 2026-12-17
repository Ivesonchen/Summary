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

## 推荐算法

**增量维护依赖图和未完成前置数，用小根堆安排就绪任务**

边从前置任务指向依赖它的任务。新任务可以先被引用、稍后才定义。若从它沿已有边已能到达某个拟加的前置任务，接上反向依赖就会成环。先检查再登记，失败不会留下半套依赖。

有 V 个已知编号、E 条边。一次添加读 d 个前置编号，含判环的最坏遍历时间 O(d + V + E)，执行并检查 c 个后继需 O((c + 1) log(V + 1)) 时间。按哈希平均常数计，总空间 O(V + E + d)。

## 伪代码

```text
初始化空图和按编号字典序排序的小根堆，用编号表示每个前置任务
添加任务时，若编号无效或已定义就返回假，前置编号去重并拒绝空编号和自身
    若该任务已有占位节点，用栈遍历它的后继，能到达任一新前置任务就返回假
    正式登记任务，为尚未定义的前置编号保留占位节点
    只为未完成的前置任务连边，并增加当前任务的未完成前置数
    若此数为零就入堆，添加成功返回真
执行时若堆为空就返回空串，否则取出最小编号并标记完成
    将其每个后继的未完成前置数减一，降到零的加入堆
    返回本次完成的任务编号
```

## Solution

```java
import java.util.*;

class Task {
    final String id;
    final List<String> dependencies;

    Task(String id, List<String> dependencies) {
        this.id = id;
        this.dependencies = dependencies == null ? List.of() : dependencies;
    }
}

class Node {
    final Set<String> children = new HashSet<>();
    int inDegree;
    boolean defined;
    boolean done;
}

class TaskScheduler {
    private final Map<String, Node> graph = new HashMap<>();
    private final PriorityQueue<String> ready = new PriorityQueue<>();

    public boolean addTask(Task task) {
        if (task == null || task.id == null || task.id.isEmpty()) return false;
        Node known = graph.get(task.id);
        if (known != null && known.defined) return false;
        Set<String> dependencies = new HashSet<>();
        for (String dep : task.dependencies) {
            if (dep == null || dep.isEmpty() || dep.equals(task.id)) return false;
            dependencies.add(dep);
        }
        if (known != null && createsCycle(task.id, dependencies)) return false;

        Node node = graph.computeIfAbsent(task.id, k -> new Node());
        node.defined = true;
        for (String dep : dependencies) {
            Node before = graph.computeIfAbsent(dep, k -> new Node());
            if (!before.done) {
                before.children.add(task.id);
                node.inDegree++;
            }
        }
        if (node.inDegree == 0) ready.offer(task.id);
        return true;
    }

    private boolean createsCycle(String id, Set<String> dependencies) {
        if (dependencies.isEmpty()) return false;
        Set<String> seen = new HashSet<>();
        Deque<String> stack = new ArrayDeque<>();
        stack.push(id);
        seen.add(id);
        while (!stack.isEmpty()) {
            for (String next : graph.get(stack.pop()).children) {
                if (dependencies.contains(next)) return true;
                if (seen.add(next)) stack.push(next);
            }
        }
        return false;
    }

    public String execute() {
        if (ready.isEmpty()) return "";
        String id = ready.remove();
        Node node = graph.get(id);
        node.done = true;
        for (String child : node.children) {
            if (--graph.get(child).inDegree == 0) ready.offer(child);
        }
        return id;
    }
}
```
