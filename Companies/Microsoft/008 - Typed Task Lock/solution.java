import java.util.*;
import java.util.concurrent.*;

class SampleTask {
    int taskId;
    String taskType;
    int duration;

    SampleTask(int taskId, String taskType, int duration) {
        this.taskId = taskId;
        this.taskType = taskType;
        this.duration = duration;
    }
}

class TaskRunStats {
    private final Map<String, Integer> activeCount;
    private final Map<String, Boolean> sameTypeOverlap;
    private int startedCount;
    private int finishedCount;
    private boolean mixedOverlap;
    private boolean interrupted;

    TaskRunStats() {
        this.activeCount = new HashMap<>();
        this.sameTypeOverlap = new HashMap<>();
        this.startedCount = 0;
        this.finishedCount = 0;
        this.mixedOverlap = false;
        this.interrupted = false;
    }

    public synchronized void enter(SampleTask task) {
        int sameActive = getActiveCount(task.taskType);
        int otherActive = 0;

        // Sum active tasks of every other type to detect a forbidden mix
        for (String type : activeCount.keySet()) {
            if (!type.equals(task.taskType)) {
                otherActive = otherActive + activeCount.get(type);
            }
        }

        if (sameActive > 0) {
            sameTypeOverlap.put(task.taskType, true);
        }

        if (otherActive > 0) {
            mixedOverlap = true;
        }

        activeCount.put(task.taskType, sameActive + 1);
        startedCount = startedCount + 1;
    }

    public synchronized void exit(SampleTask task) {
        int count = getActiveCount(task.taskType);

        if (count <= 1) {
            activeCount.remove(task.taskType);
        } else {
            activeCount.put(task.taskType, count - 1);
        }

        finishedCount = finishedCount + 1;
    }

    public synchronized void markInterrupted() {
        interrupted = true;
    }

    public synchronized boolean hasMixedOverlap() {
        return mixedOverlap;
    }

    public synchronized boolean hasSameTypeOverlap(String taskType) {
        if (!sameTypeOverlap.containsKey(taskType)) {
            return false;
        }

        return sameTypeOverlap.get(taskType);
    }

    public synchronized boolean allCompleted(int totalTasks) {
        return startedCount == totalTasks && finishedCount == totalTasks && !interrupted;
    }

    public synchronized int getStartedCount() {
        return startedCount;
    }

    private int getActiveCount(String taskType) {
        if (!activeCount.containsKey(taskType)) {
            return 0;
        }

        return activeCount.get(taskType);
    }
}

class MutexTaskLock {
    private static final int TEST_UNIT_MILLIS = 100;
    private static final int ARRIVAL_STAGGER_MILLIS = TEST_UNIT_MILLIS / 2;

    private final Object monitor;
    private String currentType;
    private int runningCount;

    public MutexTaskLock() {
        this.monitor = new Object();
        this.currentType = null;
        this.runningCount = 0;
    }

    public void acquire(SampleTask task) {
        validateTask(task);

        synchronized (monitor) {
            // Block while a different task type currently holds the lock
            while (currentType != null && !currentType.equals(task.taskType)) {
                try {
                    monitor.wait();
                } catch (InterruptedException error) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException("Thread interrupted while waiting for task lock");
                }
            }

            // Claim the type when this task is the first holder
            if (currentType == null) {
                currentType = task.taskType;
            }

            runningCount = runningCount + 1;
        }
    }

    public void release(SampleTask task) {
        validateTask(task);

        synchronized (monitor) {
            // Release one holder of the current task type.
            if (runningCount == 0 || currentType == null || !currentType.equals(task.taskType)) {
                throw new IllegalArgumentException("Task does not hold the lock");
            }

            runningCount = runningCount - 1;

            // Free the lock and wake all waiters once the last holder leaves
            if (runningCount == 0) {
                currentType = null;
                monitor.notifyAll();
            }
        }
    }

    private void validateTask(SampleTask task) {
        if (task == null) {
            throw new IllegalArgumentException("Task must not be null");
        }

        if (!"gen".equals(task.taskType) && !"score".equals(task.taskType)) {
            throw new IllegalArgumentException("Task type must be gen or score");
        }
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
        MutexTaskLock lock = new MutexTaskLock();
        List<SampleTask> tasks = new ArrayList<>();
        tasks.add(new SampleTask(3, "gen", 2));
        tasks.add(new SampleTask(4, "gen", 1));
        tasks.add(new SampleTask(5, "score", 2));
        tasks.add(new SampleTask(6, "score", 1));
        tasks.add(new SampleTask(7, "gen", 1));

        TaskRunStats stats = runTasks(tasks, lock);
        System.out.println(stats.allCompleted(tasks.size())); // Expected: true
        System.out.println(stats.hasMixedOverlap()); // Expected: false
        System.out.println(stats.hasSameTypeOverlap("gen")); // Expected: true
        System.out.println(stats.hasSameTypeOverlap("score")); // Expected: true
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");
        MutexTaskLock lock = new MutexTaskLock();
        List<SampleTask> tasks = new ArrayList<>();
        tasks.add(new SampleTask(1, "gen", 3));
        tasks.add(new SampleTask(2, "score", 1));
        tasks.add(new SampleTask(3, "gen", 1));
        tasks.add(new SampleTask(4, "score", 1));

        List<Integer> arrivalDelaysMillis = new ArrayList<>();
        arrivalDelaysMillis.add(0);
        arrivalDelaysMillis.add(1 * ARRIVAL_STAGGER_MILLIS);
        arrivalDelaysMillis.add(2 * ARRIVAL_STAGGER_MILLIS);
        arrivalDelaysMillis.add(3 * ARRIVAL_STAGGER_MILLIS);

        TaskRunStats stats = runTasksStaggered(tasks, arrivalDelaysMillis, lock);
        System.out.println(stats.allCompleted(tasks.size())); // Expected: true
        System.out.println(stats.getStartedCount()); // Expected: 4
        System.out.println(stats.hasMixedOverlap()); // Expected: false
        System.out.println(stats.hasSameTypeOverlap("gen")); // Expected: true
        System.out.println(stats.hasSameTypeOverlap("score")); // Expected: true
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");
        MutexTaskLock lock = new MutexTaskLock();
        List<SampleTask> tasks = new ArrayList<>();
        tasks.add(new SampleTask(1, "score", 2));
        tasks.add(new SampleTask(2, "score", 2));
        tasks.add(new SampleTask(3, "score", 1));

        TaskRunStats stats = runTasks(tasks, lock);
        System.out.println(stats.allCompleted(tasks.size())); // Expected: true
        System.out.println(stats.hasMixedOverlap()); // Expected: false
        System.out.println(stats.hasSameTypeOverlap("score")); // Expected: true
    }

    private static void test4() {
        System.out.println("===== Test 4 =====");
        MutexTaskLock lock = new MutexTaskLock();
        List<SampleTask> scoreTasks = new ArrayList<>();
        scoreTasks.add(new SampleTask(1, "score", 1));
        scoreTasks.add(new SampleTask(2, "score", 1));

        List<SampleTask> genTasks = new ArrayList<>();
        genTasks.add(new SampleTask(3, "gen", 1));
        genTasks.add(new SampleTask(4, "gen", 1));

        TaskRunStats firstStats = runTasks(scoreTasks, lock);
        TaskRunStats secondStats = runTasks(genTasks, lock);
        System.out.println(firstStats.allCompleted(scoreTasks.size())); // Expected: true
        System.out.println(secondStats.allCompleted(genTasks.size())); // Expected: true
        System.out.println(firstStats.hasMixedOverlap() || secondStats.hasMixedOverlap()); // Expected: false
        System.out.println(secondStats.hasSameTypeOverlap("gen")); // Expected: true
    }

    private static void test5() {
        System.out.println("===== Test 5 =====");
        MutexTaskLock lock = new MutexTaskLock();
        List<SampleTask> tasks = new ArrayList<>();
        tasks.add(new SampleTask(1, "gen", 0));

        TaskRunStats stats = runTasks(tasks, lock);
        System.out.println(stats.allCompleted(tasks.size())); // Expected: true
        System.out.println(stats.hasMixedOverlap()); // Expected: false
        System.out.println(stats.hasSameTypeOverlap("gen")); // Expected: false
    }

    private static TaskRunStats runTasks(List<SampleTask> tasks, MutexTaskLock lock) {
        if (tasks == null || lock == null) {
            throw new IllegalArgumentException("Tasks and lock must not be null");
        }

        List<Integer> arrivalDelaysMillis = new ArrayList<>();
        for (int i = 0; i < tasks.size(); i++) {
            arrivalDelaysMillis.add(0);
        }

        return runTasksStaggered(tasks, arrivalDelaysMillis, lock);
    }

    private static TaskRunStats runTasksStaggered(List<SampleTask> tasks, List<Integer> arrivalDelaysMillis,
            MutexTaskLock lock) {
        if (tasks == null || arrivalDelaysMillis == null || tasks.size() != arrivalDelaysMillis.size()
                || lock == null) {
            throw new IllegalArgumentException("Tasks, arrival delays, and lock must not be null or mismatched");
        }

        TaskRunStats stats = new TaskRunStats();
        CountDownLatch ready = new CountDownLatch(tasks.size());
        CountDownLatch start = new CountDownLatch(1);
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < tasks.size(); i++) {
            SampleTask task = tasks.get(i);
            int arrivalDelayMillis = arrivalDelaysMillis.get(i);

            Thread thread = new Thread(() -> {
                ready.countDown();

                try {
                    start.await();
                    Thread.sleep(arrivalDelayMillis);
                    runTask(task, lock, stats);
                } catch (InterruptedException error) {
                    stats.markInterrupted();
                    Thread.currentThread().interrupt();
                }
            });
            threads.add(thread);
        }

        for (Thread thread : threads) {
            thread.start();
        }

        try {
            ready.await();
        } catch (InterruptedException error) {
            stats.markInterrupted();
            Thread.currentThread().interrupt();
        }

        start.countDown();

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException error) {
                stats.markInterrupted();
                Thread.currentThread().interrupt();
            }
        }

        return stats;
    }

    private static void runTask(SampleTask task, MutexTaskLock lock, TaskRunStats stats) throws InterruptedException {
        boolean acquired = false;
        boolean entered = false;

        try {
            lock.acquire(task);
            acquired = true;
            stats.enter(task);
            entered = true;
            Thread.sleep((long) task.duration * TEST_UNIT_MILLIS);
        } finally {
            if (entered) {
                stats.exit(task);
            }

            if (acquired) {
                lock.release(task);
            }
        }
    }
}
