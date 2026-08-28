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
