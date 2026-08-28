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
