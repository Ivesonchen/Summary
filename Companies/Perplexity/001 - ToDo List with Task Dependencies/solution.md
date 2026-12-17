# ToDo List with Task Dependencies

| Field | Value |
| --- | --- |
| Company | Perplexity |
| Difficulty | MEDIUM |
| Topics | DESIGN, HASH_TABLE |
| Interview stage | SCREENING, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/perplexity/coding-questions/69dd6cf295e80ae213e5b880/practice?questionId=69dd8c3595e80ae213e5b9c7 |

## Problem

Design and implement a ToDo list system for managing AI tasks. The system maintains a collection of tasks where each task has a unique identifier, a description, and a current status.

Implement the `ToDoList` class:
- `ToDoList()` Initializes an empty task list.

- `void add(String taskId, String description, String status)` Adds a new task with the given identifier, description, and initial status.

- `List<String> get(String taskId)` Retrieves task information as a list in the format `[taskId, description, status]`. Returns an empty list if the task does not exist.

- `void updateStatus(String taskId, String newStatus)` Changes the status of an existing task to the specified new status.

Each task is represented as a three-element list containing the task ID, description, and current status. Valid status values are `"READY"`, `"IN_PROGRESS"`, `"SUCCEEDED"`, and `"FAILED"`.

**Constraints:**
- 1 ≤ `taskId.length`, `description.length` ≤ 100
- Each `taskId` is unique within the list
- All string inputs are non-null and non-empty
- The number of operations will not exceed 10<sup>4</sup>

**Example**

> **Input:**
> ["ToDoList", "add", "add", "get", "updateStatus", "get", "get"]
> [[], ["task1", "Implement login", "READY"], ["task2", "Write tests", "IN_PROGRESS"], ["task1"], ["task1", "IN_PROGRESS"], ["task1"], ["task3"]]
>
> **Output:**
> [null, null, null, ["task1", "Implement login", "READY"], null, ["task1", "Implement login", "IN_PROGRESS"], []]
>
> **Explanation:**
> - `ToDoList todoList = new ToDoList();`
> - `todoList.add("task1", "Implement login", "READY");`
> - `todoList.add("task2", "Write tests", "IN_PROGRESS");`
> - `todoList.get("task1");` // Returns ["task1", "Implement login", "READY"]. Retrieve task "task1".
> - `todoList.updateStatus("task1", "IN_PROGRESS");` /
> - `todoList.get("task1");` // Returns ["task1", "Implement login", "IN_PROGRESS"].
> - `todoList.get("task3");` // Returns [].

## 推荐算法

**按任务编号索引任务记录，读取时返回字段副本**

虽然标题提到依赖，给定接口只要求增、查和改状态，没有依赖边或就绪条件。编号可以唯一定位记录，改变状态不必重建描述。读取时新建列表，调用者改动结果不会影响原记录。

设有 n 个任务，题内字段长度有界。初始化时间 O(1)，添加、查询和更新的平均时间均为 O(1)，总空间 O(n)，单次返回空间 O(1)。

## 伪代码

```text
建立从任务编号到任务记录的空表
添加任务时，保存编号、描述和给定初始状态
读取任务时按编号查找
    查不到返回空列表，查到则按编号、描述、状态顺序新建列表返回
更新时若任务存在，只替换其状态；不存在就忽略
```

## Solution

```java
import java.util.*;

class TaskInfo {
    String taskId;
    String description;
    String status;

    TaskInfo(String taskId, String description, String status) {
        this.taskId = taskId;
        this.description = description;
        this.status = status;
    }

    List<String> toList() {
        return new ArrayList<>(Arrays.asList(taskId, description, status));
    }
}

class ToDoList {
    private final Map<String, TaskInfo> tasks;

    public ToDoList() {
        this.tasks = new LinkedHashMap<>();
    }

    public void add(String taskId, String description, String status) {
        tasks.put(taskId, new TaskInfo(taskId, description, status));
    }

    public List<String> get(String taskId) {
        TaskInfo task = tasks.get(taskId);
        if (task == null) {
            return new ArrayList<>();
        }
        return task.toList();
    }

    public void updateStatus(String taskId, String newStatus) {
        TaskInfo task = tasks.get(taskId);
        if (task != null) {
            task.status = newStatus;
        }
    }
}
```

## Signature

```java
public void add(String taskId, String description, String status)
public List<String> get(String taskId)
public void updateStatus(String taskId, String newStatus)
```

## Test cases

**Case 1**

```
# ToDoList
Expected: null
# add
Input:    taskId = "task1"
Input:    description = "Implement login"
Input:    status = "READY"
Expected: null
# add
Input:    taskId = "task2"
Input:    description = "Write tests"
Input:    status = "IN_PROGRESS"
Expected: null
# get
Input:    taskId = "task1"
Expected: ["task1", "Implement login", "READY"]
# updateStatus
Input:    taskId = "task1"
Input:    newStatus = "IN_PROGRESS"
Expected: null
# get
Input:    taskId = "task1"
Expected: ["task1", "Implement login", "IN_PROGRESS"]
# get
Input:    taskId = "task3"
Expected: []
```

**Case 2**

```
# ToDoList
Expected: null
# add
Input:    taskId = "task1"
Input:    description = "Setup env"
Input:    status = "READY"
Expected: null
# add
Input:    taskId = "task2"
Input:    description = "Write code"
Input:    status = "READY"
Expected: null
# updateStatus
Input:    taskId = "task1"
Input:    newStatus = "SUCCEEDED"
Expected: null
# updateStatus
Input:    taskId = "task2"
Input:    newStatus = "FAILED"
Expected: null
# get
Input:    taskId = "task1"
Expected: ["task1", "Setup env", "SUCCEEDED"]
# get
Input:    taskId = "task2"
Expected: ["task2", "Write code", "FAILED"]
```

**Case 3**

```
# ToDoList
Expected: null
# add
Input:    taskId = "task1"
Input:    description = "Deploy service"
Input:    status = "READY"
Expected: null
# updateStatus
Input:    taskId = "task1"
Input:    newStatus = "IN_PROGRESS"
Expected: null
# get
Input:    taskId = "task1"
Expected: ["task1", "Deploy service", "IN_PROGRESS"]
# updateStatus
Input:    taskId = "task1"
Input:    newStatus = "SUCCEEDED"
Expected: null
# get
Input:    taskId = "task1"
Expected: ["task1", "Deploy service", "SUCCEEDED"]
# updateStatus
Input:    taskId = "task1"
Input:    newStatus = "FAILED"
Expected: null
# get
Input:    taskId = "task1"
Expected: ["task1", "Deploy service", "FAILED"]
```

**Case 4**

```
# ToDoList
Expected: null
# add
Input:    taskId = "task1"
Input:    description = "Init database"
Input:    status = "READY"
Expected: null
# get
Input:    taskId = "task1"
Expected: ["task1", "Init database", "READY"]
# get
Input:    taskId = "task1"
Expected: ["task1", "Init database", "READY"]
```

**Case 5**

```
# ToDoList
Expected: null
# add
Input:    taskId = "task1"
Input:    description = "Run pipeline"
Input:    status = "READY"
Expected: null
# updateStatus
Input:    taskId = "ghost"
Input:    newStatus = "SUCCEEDED"
Expected: null
# get
Input:    taskId = "task1"
Expected: ["task1", "Run pipeline", "READY"]
# get
Input:    taskId = "ghost"
Expected: []
```
