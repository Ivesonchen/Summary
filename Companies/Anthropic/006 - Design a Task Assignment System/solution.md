# Design a Task Assignment System

| Field | Value |
| --- | --- |
| Company | Anthropic |
| Difficulty | HARD |
| Topics | HASH_TABLE, DESIGN |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/anthropic/coding-questions/69efc8e696981f58ae1f6d73/practice?questionId=69efc8ea96981f58ae1f6d74 |

## Problem

Design a task tracking system that stores tasks by unique IDs, supports updating task metadata, and retrieves task details on demand.

Implement the `TaskManager` class:
- `TaskManager()` Initializes the task manager with an empty task store.

- `String addTask(int timestamp, String name, int priority)` Adds a new task with the given `name` and `priority`. Returns the unique ID assigned to this task in the format `"taskId<n>"`, where `n` is a sequential counter starting from `1`. Tasks with **identical** names and priorities are allowed; each receives its own unique ID.

- `boolean updateTask(int timestamp, String taskId, String name, int priority)` Updates the `name` and `priority` of the task identified by `taskId`. Returns `true` if the task exists and was updated, or `false` if `taskId` is not found.

- `String getTask(int timestamp, String taskId)` Returns the task's current data as the string `"name:<name>, priority:<priority>"`. Returns an empty string `""` if `taskId` is not found.

The `timestamp` parameter is accepted by all methods but is not used in this version.

**Constraints:**
- 1 ≤ `name.length` ≤ 100
- 0 ≤ `priority` ≤ 10<sup>9</sup>
- At most 10<sup>4</sup> calls will be made in total

**Example:**
> **Input:**
> ["TaskManager", "addTask", "addTask", "addTask", "getTask", "getTask", "updateTask", "updateTask", "getTask"]
> [[], [0, "deploy", 3], [0, "test", 5], [0, "deploy", 3], [0, "taskId1"], [0, "taskId99"], [0, "taskId1", "deploy-v2", 4], [0, "taskId99", "x", 1], [0, "taskId1"]]
>
> **Output:**
> [null, "taskId1", "taskId2", "taskId3", "name:deploy, priority:3", "", true, false, "name:deploy-v2, priority:4"]
>
> **Explanation:**
> - `TaskManager tm = new TaskManager();`
> - `tm.addTask(0, "deploy", 3);` // Returns "taskId1".
> - `tm.addTask(0, "test", 5);` // Returns "taskId2".
> - `tm.addTask(0, "deploy", 3);` // Returns "taskId3". Duplicate name and priority are allowed;
> - `tm.getTask(0, "taskId1");` // Returns "name:deploy, priority:3".
> - `tm.getTask(0, "taskId99");` // Returns "".
> - `tm.updateTask(0, "taskId1", "deploy-v2", 4);` // Returns true. Updates the task's name and priority.
> - `tm.updateTask(0, "taskId99", "x", 1);` // Returns false. No task with that ID exists.
> - `tm.getTask(0, "taskId1");` // Returns "name:deploy-v2, priority:4".

## 推荐算法

**用递增编号区分任务，哈希表只保留当前版本**

名称和优先级完全相同的任务也可能是两条独立记录，不能拿这两个字段当键。每次新增都分配新编号，后续只凭编号修改或读取。这个版本不按时间戳查历史。

任务数 n，一次输出长 b。按题内有界编号计算，新增、修改平均时间 O(1)，读取平均时间 O(1 + b)，名称长度有上限，存储空间 O(n)。

## 伪代码

```text
准备空任务表，流水号设为 1，所有操作都忽略时间戳
新增时，拼出 taskId 加流水号，再把流水号加 1
    将名称和优先级放在该编号下，返回新编号
更新时，编号不存在就返回假，否则同时替换两个字段并返回真
查询时，编号不存在就返回空字符串
    否则按「name:名称, priority:优先级」拼成字符串返回
```

## Solution

```java
import java.util.*;

class Task {
    String name;
    int priority;

    Task(String name, int priority) {
        this.name = name;
        this.priority = priority;
    }
}

class TaskManager {
    private final Map<String, Task> tasks;
    private int nextId;

    public TaskManager() {
        this.tasks = new HashMap<>();
        this.nextId = 1;
    }

    public String addTask(int timestamp, String name, int priority) {
        String id = "taskId" + nextId;
        nextId++;

        tasks.put(id, new Task(name, priority));

        return id;
    }

    public boolean updateTask(int timestamp, String taskId, String name, int priority) {
        Task task = tasks.get(taskId);
        if (task == null) {
            return false;
        }

        task.name = name;
        task.priority = priority;

        return true;
    }

    public String getTask(int timestamp, String taskId) {
        Task task = tasks.get(taskId);
        if (task == null) {
            return "";
        }

        return "name:" + task.name + ", priority:" + task.priority;
    }
}
```

## Signature

```java
public String addTask(int timestamp, String name, int priority)
public boolean updateTask(int timestamp, String taskId, String name, int priority)
public String getTask(int timestamp, String taskId)
```

## Test cases

**Case 1**

```
# TaskManager
Expected: null
# addTask
Input:    timestamp = 0
Input:    name = "deploy"
Input:    priority = 3
Expected: "taskId1"
# addTask
Input:    timestamp = 0
Input:    name = "test"
Input:    priority = 5
Expected: "taskId2"
# addTask
Input:    timestamp = 0
Input:    name = "deploy"
Input:    priority = 3
Expected: "taskId3"
# getTask
Input:    timestamp = 0
Input:    taskId = "taskId1"
Expected: "name:deploy, priority:3"
# getTask
Input:    timestamp = 0
Input:    taskId = "taskId99"
Expected: ""
# updateTask
Input:    timestamp = 0
Input:    taskId = "taskId1"
Input:    name = "deploy-v2"
Input:    priority = 4
Expected: true
# updateTask
Input:    timestamp = 0
Input:    taskId = "taskId99"
Input:    name = "x"
Input:    priority = 1
Expected: false
# getTask
Input:    timestamp = 0
Input:    taskId = "taskId1"
Expected: "name:deploy-v2, priority:4"
```

**Case 2**

```
# TaskManager
Expected: null
# addTask
Input:    timestamp = 100
Input:    name = "build step 1"
Input:    priority = 0
Expected: "taskId1"
# addTask
Input:    timestamp = 200
Input:    name = "release"
Input:    priority = 1000000000
Expected: "taskId2"
# getTask
Input:    timestamp = 300
Input:    taskId = "taskId1"
Expected: "name:build step 1, priority:0"
# getTask
Input:    timestamp = 300
Input:    taskId = "taskId2"
Expected: "name:release, priority:1000000000"
# updateTask
Input:    timestamp = 400
Input:    taskId = "taskId1"
Input:    name = "build step 1 (done)"
Input:    priority = 1
Expected: true
# getTask
Input:    timestamp = 500
Input:    taskId = "taskId1"
Expected: "name:build step 1 (done), priority:1"
# getTask
Input:    timestamp = 999
Input:    taskId = "taskId3"
Expected: ""
# updateTask
Input:    timestamp = 999
Input:    taskId = "taskId99"
Input:    name = "x"
Input:    priority = 1
Expected: false
```

**Case 3**

```
# TaskManager
Expected: null
# getTask
Input:    timestamp = 0
Input:    taskId = "taskId1"
Expected: ""
# addTask
Input:    timestamp = 5
Input:    name = "build"
Input:    priority = 7
Expected: "taskId1"
# getTask
Input:    timestamp = 5
Input:    taskId = "taskId1"
Expected: "name:build, priority:7"
# updateTask
Input:    timestamp = 6
Input:    taskId = "taskId1"
Input:    name = "build"
Input:    priority = 7
Expected: true
# addTask
Input:    timestamp = 7
Input:    name = "deploy"
Input:    priority = 0
Expected: "taskId2"
# updateTask
Input:    timestamp = 8
Input:    taskId = "taskId2"
Input:    name = "deploy-fast"
Input:    priority = 9
Expected: true
# getTask
Input:    timestamp = 9
Input:    taskId = "taskId2"
Expected: "name:deploy-fast, priority:9"
```

**Case 4**

```
# TaskManager
Expected: null
# getTask
Input:    timestamp = 0
Input:    taskId = "taskId1"
Expected: ""
# updateTask
Input:    timestamp = 0
Input:    taskId = "taskId1"
Input:    name = "anything"
Input:    priority = 1
Expected: false
# addTask
Input:    timestamp = 0
Input:    name = "only"
Input:    priority = 0
Expected: "taskId1"
# getTask
Input:    timestamp = 0
Input:    taskId = "taskId1"
Expected: "name:only, priority:0"
# updateTask
Input:    timestamp = 0
Input:    taskId = "taskId1"
Input:    name = "only"
Input:    priority = 1000000000
Expected: true
# getTask
Input:    timestamp = 0
Input:    taskId = "taskId1"
Expected: "name:only, priority:1000000000"
```

**Case 5**

```
# TaskManager
Expected: null
# addTask
Input:    timestamp = 0
Input:    name = "dup"
Input:    priority = 5
Expected: "taskId1"
# addTask
Input:    timestamp = 0
Input:    name = "dup"
Input:    priority = 5
Expected: "taskId2"
# addTask
Input:    timestamp = 0
Input:    name = "dup"
Input:    priority = 5
Expected: "taskId3"
# getTask
Input:    timestamp = 0
Input:    taskId = "taskId1"
Expected: "name:dup, priority:5"
# getTask
Input:    timestamp = 0
Input:    taskId = "taskId2"
Expected: "name:dup, priority:5"
# getTask
Input:    timestamp = 0
Input:    taskId = "taskId3"
Expected: "name:dup, priority:5"
# updateTask
Input:    timestamp = 0
Input:    taskId = "taskId2"
Input:    name = "dup-updated"
Input:    priority = 99
Expected: true
# getTask
Input:    timestamp = 0
Input:    taskId = "taskId1"
Expected: "name:dup, priority:5"
# getTask
Input:    timestamp = 0
Input:    taskId = "taskId2"
Expected: "name:dup-updated, priority:99"
# getTask
Input:    timestamp = 0
Input:    taskId = "taskId3"
Expected: "name:dup, priority:5"
# addTask
Input:    timestamp = 0
Input:    name = "next"
Input:    priority = 1
Expected: "taskId4"
```
