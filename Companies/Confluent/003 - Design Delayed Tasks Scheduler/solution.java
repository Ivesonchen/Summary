import java.util.*;
import java.util.concurrent.*;

class Task {
    Runnable runnable;
    long runTime;

    Task(Runnable runnable, long runTime) {
        this.runnable = runnable;
        this.runTime = runTime;
    }
}

class DelayBlockingQueue {
    final PriorityQueue<Task> pq = new PriorityQueue<>(
            Comparator.comparingLong(a -> a.runTime));
    boolean shutdown = false; // Shutdown flag

    public void add(Runnable runnable, long delayTime) {
        long runTime = System.currentTimeMillis() + delayTime;
        synchronized (pq) {
            Task newTask = new Task(runnable, runTime);
            pq.add(newTask);
            if (pq.peek() == newTask) {
                pq.notify();
            }
        }
    }

    public Task take() throws InterruptedException {
        synchronized (pq) {
            while (true) {
                if (pq.isEmpty()) {
                    if (shutdown) {
                        return null; // No more tasks and shutdown initiated
                    }
                    pq.wait();
                } else {
                    long runTime = pq.peek().runTime;
                    long currentTime = System.currentTimeMillis();
                    if (runTime <= currentTime) {
                        return pq.poll(); // Time to execute the task
                    } else {
                        long waitTime = runTime - currentTime;
                        pq.wait(waitTime);
                    }
                }
            }
        }
    }

    public void shutdown() {
        synchronized (pq) {
            shutdown = true;
            pq.notifyAll(); // Wake up any waiting threads
        }
    }
}

public class DelayedTaskScheduler {
    static DelayBlockingQueue delayBlockingQueue = new DelayBlockingQueue();
    ExecutorService executor = Executors.newFixedThreadPool(30);
    volatile boolean shutdown = false; // Shutdown flag
    CountDownLatch latch; // Latch to wait for tasks to complete

    public DelayedTaskScheduler(int numberOfTasks) {
        latch = new CountDownLatch(numberOfTasks);
    }

    void schedule(Runnable runnable, int delayTime) throws InterruptedException {

        // Wrap the runnable to count down the latch after execution
        Runnable wrappedRunnable = () -> {
            try {
                runnable.run();
            } finally {
                latch.countDown();
            }
        };
        delayBlockingQueue.add(wrappedRunnable, delayTime);
    }

    void start() {
        // A thread that keeps checking the queue for tasks to run
        executor.submit(() -> {
            while (true) {
                try {
                    Task curTask = delayBlockingQueue.take();
                    if (curTask != null) {
                        executor.submit(curTask.runnable);
                    } else {
                        // No more tasks, exit the loop
                        break;
                    }
                } catch (InterruptedException ex) {
                    break;
                }
            }
            System.out.println("Scheduler thread exiting");
        });
    }

    void shutdown() {
        shutdown = true;
        delayBlockingQueue.shutdown();
        executor.shutdown(); // Stop accepting new tasks
        try {
            executor.awaitTermination(1, TimeUnit.MINUTES); // Wait for tasks to complete
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        int numberOfTasks = 5;
        DelayedTaskScheduler taskScheduler = new DelayedTaskScheduler(numberOfTasks);
        taskScheduler.start();

        try {
            for (int i = 1; i <= numberOfTasks; i++) {
                int delay = i * 1000;
                String taskName = "Task-" + i;
                
                System.out.println("Scheduling " + taskName + " to run in " + delay + " ms");
                taskScheduler.schedule(() -> System.out.println(taskName + " is running"), delay);
            }
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }

        // Wait for all tasks to complete
        try {
            taskScheduler.latch.await(); // Wait until the latch counts down to zero
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }

        // After all tasks have finished, shutdown the taskScheduler
        taskScheduler.shutdown();
    }
}
