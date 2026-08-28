import java.util.*;

class Task {
    final String id;
    final List<String> dependencies;

    Task(String id, List<String> dependencies) {
        this.id = id;
        this.dependencies = dependencies == null ? Collections.emptyList() : dependencies;
    }
}

class Node {
    final Set<String> children = new HashSet<>();
    int inDegree = 0;
}

class TaskScheduler {
    private final Map<String, Node> graph = new HashMap<>();
    private final Set<String> defined = new HashSet<>();
    private final Set<String> done = new HashSet<>();
    private final PriorityQueue<String> heap = new PriorityQueue<>();

    public boolean addTask(Task task) {
        if (task == null || task.id == null || task.id.isEmpty()) {
            return false;
        }
        if (done.contains(task.id) || defined.contains(task.id)) {
            return false;
        }

        if (!graph.containsKey(task.id)) {
            graph.put(task.id, new Node());
        }

        // Process and validate dependencies
        Set<String> uniqueDeps = new HashSet<>();
        for (String dependency : task.dependencies) {
            if (dependency == null || dependency.isEmpty() || dependency.equals(task.id)) {
                return false; 
            }
            if (!uniqueDeps.add(dependency)) {
                continue; 
            }

            // Create placeholder node for dependency if it doesn't exist
            if (!graph.containsKey(dependency)) {
                graph.put(dependency, new Node());
            }

            // Check for cycle before adding the edge
            if (hasPath(task.id, dependency, new HashSet<>())) {
                return false; 
            }
        }

        // Wire up dependencies in the graph
        Node node = graph.get(task.id);
        for (String dependency : uniqueDeps) {
            graph.get(dependency).children.add(task.id);
            if (!done.contains(dependency)) {
                node.inDegree = node.inDegree + 1;
            }
        }

        // Mark task as defined and add to ready queue if no pending dependencies
        defined.add(task.id);
        if (node.inDegree == 0) {
            heap.offer(task.id);
        }

        return true;
    }

    public String execute() {
        if (heap.isEmpty()) {
            return "";
        }

        // Get the next task to execute
        String taskId = heap.poll();
        done.add(taskId);

        // Update dependent tasks and add newly ready tasks to heap
        for (String childId : graph.get(taskId).children) {
            if (defined.contains(childId) && !done.contains(childId)) {
                Node child = graph.get(childId);
                child.inDegree = child.inDegree - 1;
                if (child.inDegree == 0) {
                    heap.offer(childId);
                }
            }
        }
        return taskId;
    }

    private boolean hasPath(String sourceId, String targetId, Set<String> visited) {
        // Check if we've reached the target (cycle detected)
        if (sourceId.equals(targetId)) {
            return true;
        }

        if (!visited.add(sourceId)) {
            return false;
        }

        Node node = graph.get(sourceId);
        if (node == null) {
            return false;
        }

        for (String childId : node.children) {
            if (hasPath(childId, targetId, visited)) {
                return true;
            }
        }
        return false;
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
        TaskScheduler tl = new TaskScheduler();
        System.out.println("addTask A: " + tl.addTask(new Task("A", Arrays.asList()))); // Expected: true
        System.out.println("execute: " + tl.execute()); // Expected: "A"
        System.out.println("addTask B: " + tl.addTask(new Task("B", Arrays.asList("A")))); // Expected: true
        System.out.println("execute: " + tl.execute()); // Expected: "B"
        System.out.println("addTask D: " + tl.addTask(new Task("D", Arrays.asList("C")))); // Expected: true
        System.out.println("execute: " + tl.execute()); // Expected: ""
        System.out.println("addTask C: " + tl.addTask(new Task("C", Arrays.asList()))); // Expected: true
        System.out.println("execute: " + tl.execute()); // Expected: "C"
        System.out.println("execute: " + tl.execute()); // Expected: "D"
        System.out.println("execute: " + tl.execute()); // Expected: ""
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");
        TaskScheduler tl = new TaskScheduler();
        System.out.println("addTask A: " + tl.addTask(new Task("A", Arrays.asList()))); // Expected: true
        System.out.println("addTask B: " + tl.addTask(new Task("B", Arrays.asList()))); // Expected: true
        System.out.println("addTask C: " + tl.addTask(new Task("C", Arrays.asList("A", "B")))); // Expected: true
        System.out.println("execute: " + tl.execute()); // Expected: "A"
        System.out.println("execute: " + tl.execute()); // Expected: "B"
        System.out.println("execute: " + tl.execute()); // Expected: "C"
        System.out.println("execute: " + tl.execute()); // Expected: ""
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");
        TaskScheduler tl = new TaskScheduler();
        System.out.println("addTask A: " + tl.addTask(new Task("A", Arrays.asList("B")))); // Expected: true
        System.out.println("addTask B: " + tl.addTask(new Task("B", Arrays.asList("A")))); // Expected: false
        System.out.println("addTask B: " + tl.addTask(new Task("B", Arrays.asList()))); // Expected: true
        System.out.println("execute: " + tl.execute()); // Expected: "B"
        System.out.println("execute: " + tl.execute()); // Expected: "A"
        System.out.println("execute: " + tl.execute()); // Expected: ""
    }

    private static void test4() {
        System.out.println("===== Test 4 =====");
        TaskScheduler tl = new TaskScheduler();
        System.out.println("addTask X: " + tl.addTask(new Task("X", Arrays.asList()))); // Expected: true
        System.out.println("execute: " + tl.execute()); // Expected: "X"
        System.out.println("addTask X: " + tl.addTask(new Task("X", Arrays.asList()))); // Expected: false
        System.out.println("execute: " + tl.execute()); // Expected: ""
    }

    private static void test5() {
        System.out.println("===== Test 5 =====");
        TaskScheduler tl = new TaskScheduler();
        System.out.println("addTask D: " + tl.addTask(new Task("D", Arrays.asList("X")))); // Expected: true
        System.out.println("execute: " + tl.execute()); // Expected: ""
        System.out.println("addTask X: " + tl.addTask(new Task("X", Arrays.asList()))); // Expected: true
        System.out.println("execute: " + tl.execute()); // Expected: "X"
        System.out.println("execute: " + tl.execute()); // Expected: "D"
        System.out.println("execute: " + tl.execute()); // Expected: ""
    }
}
