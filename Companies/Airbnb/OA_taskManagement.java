/**
 * Here is a structured description of the **Filesystem with Unit Tests** coding challenge based on the images provided:

---

## **Problem Overview**

You are tasked with building an in-memory **Task Management System**. The system manages tasks, users, assignments, quota constraints, and completion tracking across four progressive levels. Timestamps are strictly increasing positive integers representing seconds since system startup.

---

### **Level 1: Basic Task Operations**

Implements core creation, updates, and JSON serialization.

* **`addTask(timestamp, name, priority)`**: Creates a new task with a unique sequential ID (`task_id_1`, `task_id_2`, etc.). Priority is a non-negative integer. Multiple tasks can share the same name and priority.


* **`updateTask(timestamp, taskId, name, priority)`**: Updates the name and priority of an existing task. Returns `true` on success or `false` if the task doesn't exist.


* **`getTask(timestamp, taskId)`**: Returns an `Optional<String>` containing a compact JSON string representing task details formatted as `{"name":"...","priority":...}`. Keys must be ordered (`name` first, then `priority`) with no whitespace around keys/values.



---

### **Level 2: Search & Sorting**

Adds filtering and ordered listing capabilities.

* **`searchTasks(timestamp, nameFilter, maxResults)`**: Performs a case-sensitive substring match on task names. Returns up to `maxResults` matching task IDs. Results are sorted **descending by priority**, then **ascending by creation sequence** (e.g., `task_id_2` before `task_id_10`). Returns an empty list if `maxResults <= 0`.


* **`listTasksSorted(timestamp, limit)`**: Returns up to `limit` task IDs sorted **descending by priority**, then **ascending by creation sequence**.

---

### **Level 3: Users, Time-Based Assignments & Quota Management**

Introduces user accounts, active assignment time intervals, and quota restrictions.

* **`addUser(timestamp, userId, quota)`**: Registers a user with a maximum simultaneous active task quota. Returns `false` if the `userId` already exists.


* **`assignTask(timestamp, taskId, userId, finishTime)`**: Assigns a task to a user for the interval `[timestamp, finishTime)`. Returns `false` if the user or task does not exist, or if the user has reached their quota limit. Multiple assignments of the same task to the same user are allowed and treated independently.


* **`getUserTasks(timestamp, userId)`**: Returns active task IDs for a user at the given `timestamp` (`startTime <= timestamp < finishTime`). Sorted **ascending by `finishTime**`, then **ascending by assignment time (`startTime`)**.



---

### **Level 4: Task Completion & Overdue Tracking**

Adds lifecycle state tracking and historical evaluation.

* **`completeTask(timestamp, taskId, userId)`**: Marks an active assignment as completed, freeing its quota slot immediately. Returns `false` if the task/user doesn't exist or is not actively assigned at `timestamp`. If multiple active assignments match, it completes the **earliest one** (smallest `startTime`).


* **`getOverdueAssignments(timestamp, userId)`**: Returns task IDs for assignments given to `userId` that reached `finishTime <= timestamp` without being completed. Each overdue assignment is evaluated independently (task IDs may appear multiple times if overdue multiple times). Sorted **ascending by `finishTime**`, then **ascending by assignment time**.
 */

/** 
 * Level 1: Basic Task Operations
 */

package com.codesignal;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class SimpleTaskManagementSystem {

    // Helper class to store basic task data for Level 1
    private static class Task {
        String name;
        int priority;

        Task(String name, int priority) {
            this.name = name;
            this.priority = priority;
        }
    }

    private final Map<String, Task> tasks = new HashMap<>();
    private int taskCounter = 0;

    public SimpleTaskManagementSystem() {
    }

    public String addTask(int timestamp, String name, int priority) {
        taskCounter++;
        String taskId = "task_id_" + taskCounter;
        tasks.put(taskId, new Task(name, priority));
        return taskId;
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

    public Optional<String> getTask(int timestamp, String taskId) {
        Task task = tasks.get(taskId);
        if (task == null) {
            return Optional.empty();
        }
        // Manual compact JSON construction as specified (ordered: name, then priority)
        String json = "{\"name\":\"" + task.name + "\",\"priority\":" + task.priority + "}";
        return Optional.of(json);
    }
}

// Level 2: Search & Sorting
package com.codesignal;

import java.util.*;

public class SimpleTaskManagementSystem {

    private static class Task {
        String id;
        String name;
        int priority;
        int creationOrder;

        Task(String id, String name, int priority, int creationOrder) {
            this.id = id;
            this.name = name;
            this.priority = priority;
            this.creationOrder = creationOrder;
        }
    }

    private final Map<String, Task> tasks = new HashMap<>();
    private int taskCounter = 0;

    public SimpleTaskManagementSystem() {
    }

    // ==========================================
    // LEVEL 1
    // ==========================================

    public String addTask(int timestamp, String name, int priority) {
        taskCounter++;
        String taskId = "task_id_" + taskCounter;
        tasks.put(taskId, new Task(taskId, name, priority, taskCounter));
        return taskId;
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

    public Optional<String> getTask(int timestamp, String taskId) {
        Task task = tasks.get(taskId);
        if (task == null) {
            return Optional.empty();
        }
        String json = "{\"name\":\"" + task.name + "\",\"priority\":" + task.priority + "}";
        return Optional.of(json);
    }

    // ==========================================
    // LEVEL 2
    // ==========================================

    public List<String> searchTasks(int timestamp, String nameFilter, int maxResults) {
        if (maxResults <= 0) {
            return Collections.emptyList();
        }

        List<Task> matched = new ArrayList<>();
        for (Task task : tasks.values()) {
            if (task.name.contains(nameFilter)) {
                matched.add(task);
            }
        }

        // Sort by priority descending, then creation order ascending
        matched.sort((a, b) -> {
            if (a.priority != b.priority) {
                return Integer.compare(b.priority, a.priority);
            }
            return Integer.compare(a.creationOrder, b.creationOrder);
        });

        List<String> result = new ArrayList<>();
        for (int i = 0; i < Math.min(maxResults, matched.size()); i++) {
            result.add(matched.get(i).id);
        }
        return result;
    }

    public List<String> listTasksSorted(int timestamp, int limit) {
        if (limit <= 0) {
            return Collections.emptyList();
        }

        List<Task> allTasks = new ArrayList<>(tasks.values());

        // Sort by priority descending, then creation order ascending
        allTasks.sort((a, b) -> {
            if (a.priority != b.priority) {
                return Integer.compare(b.priority, a.priority);
            }
            return Integer.compare(a.creationOrder, b.creationOrder);
        });

        List<String> result = new ArrayList<>();
        for (int i = 0; i < Math.min(limit, allTasks.size()); i++) {
            result.add(allTasks.get(i).id);
        }
        return result;
    }
}

// Here is the code updated for Level 3.We introduce User and Assignment inner classes to track user quota limits and active time intervals ([startTime, finishTime))  

package com.codesignal;

import java.util.*;

public class SimpleTaskManagementSystem {

    private static class Task {
        String id;
        String name;
        int priority;
        int creationOrder;

        Task(String id, String name, int priority, int creationOrder) {
            this.id = id;
            this.name = name;
            this.priority = priority;
            this.creationOrder = creationOrder;
        }
    }

    private static class User {
        String userId;
        int quota;

        User(String userId, int quota) {
            this.userId = userId;
            this.quota = quota;
        }
    }

    private static class Assignment {
        String taskId;
        int startTime;
        int finishTime;

        Assignment(String taskId, int startTime, int finishTime) {
            this.taskId = taskId;
            this.startTime = startTime;
            this.finishTime = finishTime;
        }

        boolean isActive(int timestamp) {
            return startTime <= timestamp && timestamp < finishTime;
        }
    }

    private final Map<String, Task> tasks = new HashMap<>();
    private final Map<String, User> users = new HashMap<>();
    private final Map<String, List<Assignment>> userAssignments = new HashMap<>();
    private int taskCounter = 0;

    public SimpleTaskManagementSystem() {
    }

    // ==========================================
    // LEVEL 1
    // ==========================================

    public String addTask(int timestamp, String name, int priority) {
        taskCounter++;
        String taskId = "task_id_" + taskCounter;
        tasks.put(taskId, new Task(taskId, name, priority, taskCounter));
        return taskId;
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

    public Optional<String> getTask(int timestamp, String taskId) {
        Task task = tasks.get(taskId);
        if (task == null) {
            return Optional.empty();
        }
        String json = "{\"name\":\"" + task.name + "\",\"priority\":" + task.priority + "}";
        return Optional.of(json);
    }

    // ==========================================
    // LEVEL 2
    // ==========================================

    public List<String> searchTasks(int timestamp, String nameFilter, int maxResults) {
        if (maxResults <= 0) {
            return Collections.emptyList();
        }

        List<Task> matched = new ArrayList<>();
        for (Task task : tasks.values()) {
            if (task.name.contains(nameFilter)) {
                matched.add(task);
            }
        }

        matched.sort((a, b) -> {
            if (a.priority != b.priority) {
                return Integer.compare(b.priority, a.priority);
            }
            return Integer.compare(a.creationOrder, b.creationOrder);
        });

        List<String> result = new ArrayList<>();
        for (int i = 0; i < Math.min(maxResults, matched.size()); i++) {
            result.add(matched.get(i).id);
        }
        return result;
    }

    public List<String> listTasksSorted(int timestamp, int limit) {
        if (limit <= 0) {
            return Collections.emptyList();
        }

        List<Task> allTasks = new ArrayList<>(tasks.values());

        allTasks.sort((a, b) -> {
            if (a.priority != b.priority) {
                return Integer.compare(b.priority, a.priority);
            }
            return Integer.compare(a.creationOrder, b.creationOrder);
        });

        List<String> result = new ArrayList<>();
        for (int i = 0; i < Math.min(limit, allTasks.size()); i++) {
            result.add(allTasks.get(i).id);
        }
        return result;
    }

    // ==========================================
    // LEVEL 3
    // ==========================================

    public boolean addUser(int timestamp, String userId, int quota) {
        if (users.containsKey(userId)) {
            return false;
        }
        users.put(userId, new User(userId, quota));
        userAssignments.put(userId, new ArrayList<>());
        return true;
    }

    public boolean assignTask(int timestamp, String taskId, String userId, int finishTime) {
        if (!tasks.containsKey(taskId) || !users.containsKey(userId)) {
            return false;
        }

        User user = users.get(userId);
        List<Assignment> assignments = userAssignments.get(userId);

        // Count active assignments at current timestamp to enforce quota limit
        long activeCount = 0;
        for (Assignment assign : assignments) {
            if (assign.isActive(timestamp)) {
                activeCount++;
            }
        }

        if (activeCount >= user.quota) {
            return false;
        }

        assignments.add(new Assignment(taskId, timestamp, finishTime));
        return true;
    }

    public List<String> getUserTasks(int timestamp, String userId) {
        if (!users.containsKey(userId)) {
            return Collections.emptyList();
        }

        List<Assignment> assignments = userAssignments.get(userId);
        List<Assignment> activeAssignments = new ArrayList<>();

        for (Assignment assign : assignments) {
            if (assign.isActive(timestamp)) {
                activeAssignments.add(assign);
            }
        }

        // Sort by finishTime ascending, ties broken by assignment time (startTime) ascending
        activeAssignments.sort((a, b) -> {
            if (a.finishTime != b.finishTime) {
                return Integer.compare(a.finishTime, b.finishTime);
            }
            return Integer.compare(a.startTime, b.startTime);
        });

        List<String> result = new ArrayList<>();
        for (Assignment assign : activeAssignments) {
            result.add(assign.taskId);
        }
        return result;
    }
}


// Level 4: Task Completion & Overdue Tracking
// We add a completed boolean flag to Assignment to track completed tasks. When completeTask is called, it targets the active assignment matching taskId that has the earliest startTime, immediately freeing up quota. getOverdueAssignments returns all uncompleted assignments where finishTime <= timestamp.

package com.codesignal;

import java.util.*;

public class SimpleTaskManagementSystem {

    private static class Task {
        String id;
        String name;
        int priority;
        int creationOrder;

        Task(String id, String name, int priority, int creationOrder) {
            this.id = id;
            this.name = name;
            this.priority = priority;
            this.creationOrder = creationOrder;
        }
    }

    private static class User {
        String userId;
        int quota;

        User(String userId, int quota) {
            this.userId = userId;
            this.quota = quota;
        }
    }

    private static class Assignment {
        String taskId;
        int startTime;
        int finishTime;
        boolean completed = false; // Added in Level 4 to track completion state

        Assignment(String taskId, int startTime, int finishTime) {
            this.taskId = taskId;
            this.startTime = startTime;
            this.finishTime = finishTime;
        }

        boolean isActive(int timestamp) {
            return !completed && startTime <= timestamp && timestamp < finishTime;
        }
    }

    private final Map<String, Task> tasks = new HashMap<>();
    private final Map<String, User> users = new HashMap<>();
    private final Map<String, List<Assignment>> userAssignments = new HashMap<>();
    private int taskCounter = 0;

    public SimpleTaskManagementSystem() {
    }

    // ==========================================
    // LEVEL 1
    // ==========================================

    public String addTask(int timestamp, String name, int priority) {
        taskCounter++;
        String taskId = "task_id_" + taskCounter;
        tasks.put(taskId, new Task(taskId, name, priority, taskCounter));
        return taskId;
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

    public Optional<String> getTask(int timestamp, String taskId) {
        Task task = tasks.get(taskId);
        if (task == null) {
            return Optional.empty();
        }
        String json = "{\"name\":\"" + task.name + "\",\"priority\":" + task.priority + "}";
        return Optional.of(json);
    }

    // ==========================================
    // LEVEL 2
    // ==========================================

    public List<String> searchTasks(int timestamp, String nameFilter, int maxResults) {
        if (maxResults <= 0) {
            return Collections.emptyList();
        }

        List<Task> matched = new ArrayList<>();
        for (Task task : tasks.values()) {
            if (task.name.contains(nameFilter)) {
                matched.add(task);
            }
        }

        matched.sort((a, b) -> {
            if (a.priority != b.priority) {
                return Integer.compare(b.priority, a.priority);
            }
            return Integer.compare(a.creationOrder, b.creationOrder);
        });

        List<String> result = new ArrayList<>();
        for (int i = 0; i < Math.min(maxResults, matched.size()); i++) {
            result.add(matched.get(i).id);
        }
        return result;
    }

    public List<String> listTasksSorted(int timestamp, int limit) {
        if (limit <= 0) {
            return Collections.emptyList();
        }

        List<Task> allTasks = new ArrayList<>(tasks.values());

        allTasks.sort((a, b) -> {
            if (a.priority != b.priority) {
                return Integer.compare(b.priority, a.priority);
            }
            return Integer.compare(a.creationOrder, b.creationOrder);
        });

        List<String> result = new ArrayList<>();
        for (int i = 0; i < Math.min(limit, allTasks.size()); i++) {
            result.add(allTasks.get(i).id);
        }
        return result;
    }

    // ==========================================
    // LEVEL 3
    // ==========================================

    public boolean addUser(int timestamp, String userId, int quota) {
        if (users.containsKey(userId)) {
            return false;
        }
        users.put(userId, new User(userId, quota));
        userAssignments.put(userId, new ArrayList<>());
        return true;
    }

    public boolean assignTask(int timestamp, String taskId, String userId, int finishTime) {
        if (!tasks.containsKey(taskId) || !users.containsKey(userId)) {
            return false;
        }

        User user = users.get(userId);
        List<Assignment> assignments = userAssignments.get(userId);

        long activeCount = 0;
        for (Assignment assign : assignments) {
            if (assign.isActive(timestamp)) {
                activeCount++;
            }
        }

        if (activeCount >= user.quota) {
            return false;
        }

        assignments.add(new Assignment(taskId, timestamp, finishTime));
        return true;
    }

    public List<String> getUserTasks(int timestamp, String userId) {
        if (!users.containsKey(userId)) {
            return Collections.emptyList();
        }

        List<Assignment> assignments = userAssignments.get(userId);
        List<Assignment> activeAssignments = new ArrayList<>();

        for (Assignment assign : assignments) {
            if (assign.isActive(timestamp)) {
                activeAssignments.add(assign);
            }
        }

        activeAssignments.sort((a, b) -> {
            if (a.finishTime != b.finishTime) {
                return Integer.compare(a.finishTime, b.finishTime);
            }
            return Integer.compare(a.startTime, b.startTime);
        });

        List<String> result = new ArrayList<>();
        for (Assignment assign : activeAssignments) {
            result.add(assign.taskId);
        }
        return result;
    }

    // ==========================================
    // LEVEL 4
    // ==========================================

    public boolean completeTask(int timestamp, String taskId, String userId) {
        if (!tasks.containsKey(taskId) || !users.containsKey(userId)) {
            return false;
        }

        List<Assignment> assignments = userAssignments.get(userId);
        if (assignments == null) {
            return false;
        }

        // Find the active assignment matching taskId with the earliest startTime
        Assignment earliestActive = null;
        for (Assignment assign : assignments) {
            if (assign.taskId.equals(taskId) && assign.isActive(timestamp)) {
                if (earliestActive == null || assign.startTime < earliestActive.startTime) {
                    earliestActive = assign;
                }
            }
        }

        if (earliestActive == null) {
            return false;
        }

        // Mark completed to immediately free up the quota slot
        earliestActive.completed = true;
        return true;
    }

    public List<String> getOverdueAssignments(int timestamp, String userId) {
        if (!users.containsKey(userId)) {
            return Collections.emptyList();
        }

        List<Assignment> assignments = userAssignments.get(userId);
        if (assignments == null) {
            return Collections.emptyList();
        }

        List<Assignment> overdue = new ArrayList<>();
        for (Assignment assign : assignments) {
            // Overdue if finishTime <= timestamp and assignment was never completed
            if (assign.finishTime <= timestamp && !assign.completed) {
                overdue.add(assign);
            }
        }

        // Sort by finishTime ascending, ties broken by assignment time (startTime) ascending
        overdue.sort((a, b) -> {
            if (a.finishTime != b.finishTime) {
                return Integer.compare(a.finishTime, b.finishTime);
            }
            return Integer.compare(a.startTime, b.startTime);
        });

        List<String> result = new ArrayList<>();
        for (Assignment assign : overdue) {
            result.add(assign.taskId);
        }
        return result;
    }
}