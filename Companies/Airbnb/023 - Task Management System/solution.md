# Task Management System

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Topics | 任务管理、时间区间、排序、状态跟踪 |
| 原始分级题目与代码 | [OA_taskManagement.java](../OA_taskManagement.java) |

## Problem

实现一个内存任务管理系统。调用时间戳严格递增。每次分配都有独立的起止时间，任务和分配记录不是同一个对象。

1. **任务。** `addTask` 生成 `task_id_1`、`task_id_2` 等编号。名称和优先级相同也可以是不同任务。`updateTask` 修改已有任务，`getTask` 返回按 `name`、`priority` 顺序排列的紧凑 JSON。任务不存在时，更新返回 `false`，读取返回 `Optional.empty()`。
2. **查找。** `searchTasks` 按区分大小写的子串筛选，`listTasksSorted` 查看所有任务。两者都先按优先级降序，再按创建次序升序，最多返回指定数量的编号。数量不为正时返回空列表。
3. **分配。** `addUser` 创建有并发配额的用户，不能重复创建。`assignTask` 检查用户、任务和剩余配额。一次分配只在 `[startTime, finishTime)` 内有效。同一个用户可以多次接到同一任务，每次都单独占一个名额。
4. **完成与逾期。** `completeTask` 完成该用户最早开始、尚未到期的同名任务编号对应的分配，立刻释放名额。`getUserTasks` 返回有效分配。`getOverdueAssignments` 返回所有已经到期但没有完成的分配。两个查询都按结束时间升序、再按开始时间升序返回任务编号，不去重。

**例子。** 用户配额为 2。任务 A 先在时刻 3 分配，截止时间为 10，又在时刻 4 分配，截止时间为 8。在时刻 5 完成一次 A，结束的是时刻 3 开始的那次。时刻 8 正好是第二次分配的右端点，此时有效列表为空，逾期列表为 `[A]`。

## 推荐算法

**任务按编号索引，分配按用户保留时间线**

把每次分配当作一张独立的工单。如果只用任务编号做键，第二次分配就会覆盖第一次。按开始时间追加到用户自己的列表里，完成任务时从头扫描，第一个匹配的有效工单就是要完成的那一张。无需给每个工单设置计时器，在查询时比较当前时间和截止时间即可。

创建任务的顺序要用数字保存，否则字符串排序会把 `task_id_10` 排到 `task_id_2` 前面。任务改名或调优先级只改任务表，不改变已发生的分配。

设有 n 个任务、u 名用户、a 次分配，某用户有 h 条历史。按字段长度有界计，创建和更新平均时间 O(1)，任务检索最坏 O(n log n)，分配和完成最坏 O(h)，历史查询最坏 O(h log h)。持久状态空间 O(n + u + a)，排序另用 O(n) 或 O(h) 临时空间。

## 伪代码

```text
建立任务表和用户表，创建编号从 1 开始
新增任务时生成唯一编号，更新时保留原创建序号
查询任务时查表，存在则依次写出名称与优先级
搜索时先按名称筛选，再按优先级从高到低、创建序号从小到大取前几项

登记用户时保存配额，为该用户准备一条空时间线
判断分配是否有效：尚未完成，并且开始时间 ≤ 当前时刻 < 截止时间
分配任务时：
    检查用户和任务是否存在，数出此刻有效的分配数
    配额已满就拒绝；否则追加一条新的分配，不覆盖过去的记录
完成任务时：
    按开始顺序查找第一条编号相同且仍有效的分配
    只标记这一条为已完成；若找不到就返回失败
查询用户时间线时：
    查当前任务就选有效分配；查逾期就选未完成且截止时间已到的分配
    按截止时间和开始时间依次排序，逐条返回任务编号
```

## Solution

```java
import java.util.*;

public class SimpleTaskManagementSystem {
    private record Task(int order, String name, int priority) {
        String id() { return "task_id_" + order; }
    }

    private static class Assignment {
        final String taskId;
        final int start, finish;
        boolean completed;

        Assignment(String taskId, int start, int finish) {
            this.taskId = taskId;
            this.start = start;
            this.finish = finish;
        }

        boolean active(int now) {
            return !completed && start <= now && now < finish;
        }
    }

    private record User(int quota, List<Assignment> assignments) {}

    private final Map<String, Task> tasks = new HashMap<>();
    private final Map<String, User> users = new HashMap<>();
    private int nextOrder = 1;

    public String addTask(int timestamp, String name, int priority) {
        Task task = new Task(nextOrder++, name, priority);
        tasks.put(task.id(), task);
        return task.id();
    }

    public boolean updateTask(int timestamp, String taskId, String name, int priority) {
        Task old = tasks.get(taskId);
        if (old == null) return false;
        tasks.put(taskId, new Task(old.order(), name, priority));
        return true;
    }

    public Optional<String> getTask(int timestamp, String taskId) {
        Task task = tasks.get(taskId);
        if (task == null) return Optional.empty();
        StringBuilder escaped = new StringBuilder();
        for (char c : task.name().toCharArray()) {
            if (c == '"' || c == '\\') escaped.append('\\').append(c);
            else if (c < 32) escaped.append(String.format("\\u%04x", (int) c));
            else escaped.append(c);
        }
        return Optional.of("{\"name\":\"" + escaped + "\",\"priority\":" + task.priority() + "}");
    }

    public List<String> searchTasks(int timestamp, String nameFilter, int maxResults) {
        if (maxResults <= 0) return List.of();
        return tasks.values().stream()
                .filter(task -> task.name().contains(nameFilter))
                .sorted(Comparator.comparingInt(Task::priority).reversed().thenComparingInt(Task::order))
                .limit(maxResults)
                .map(Task::id)
                .toList();
    }

    public List<String> listTasksSorted(int timestamp, int limit) {
        return searchTasks(timestamp, "", limit);
    }

    public boolean addUser(int timestamp, String userId, int quota) {
        return users.putIfAbsent(userId, new User(quota, new ArrayList<>())) == null;
    }

    public boolean assignTask(int timestamp, String taskId, String userId, int finishTime) {
        User user = users.get(userId);
        if (user == null || !tasks.containsKey(taskId)) return false;
        long used = user.assignments().stream().filter(a -> a.active(timestamp)).count();
        if (used >= user.quota()) return false;
        user.assignments().add(new Assignment(taskId, timestamp, finishTime));
        return true;
    }

    public boolean completeTask(int timestamp, String taskId, String userId) {
        User user = users.get(userId);
        if (user == null) return false;
        for (Assignment a : user.assignments()) {
            if (a.taskId.equals(taskId) && a.active(timestamp)) {
                a.completed = true;
                return true;
            }
        }
        return false;
    }

    public List<String> getUserTasks(int timestamp, String userId) {
        return listAssignments(timestamp, userId, false);
    }

    public List<String> getOverdueAssignments(int timestamp, String userId) {
        return listAssignments(timestamp, userId, true);
    }

    private List<String> listAssignments(int now, String userId, boolean overdue) {
        User user = users.get(userId);
        if (user == null) return List.of();
        return user.assignments().stream()
                .filter(a -> overdue ? !a.completed && a.finish <= now : a.active(now))
                .sorted(Comparator.comparingInt((Assignment a) -> a.finish).thenComparingInt(a -> a.start))
                .map(a -> a.taskId)
                .toList();
    }
}
```
