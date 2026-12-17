# Design Delayed Tasks Scheduler

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | HARD |
| Topics | CONCURRENCY |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/677ed3e4052a260e0165706e/practice?questionId=677ed3ec052a260e0165706f |

## Problem

Create a delayed task scheduler that can handle multiple tasks, each scheduled task to execute after a specified delay in **milliseconds**. When a task is scheduled using `schedule(runnable, delayTime)`, print a message indicating the delay and when the task is expected to run.

For example, if task number 2 is scheduled with a delay of 2000 milliseconds, the following message should be printed in the console:

```
Scheduling Task-2 to run in 2000 ms
```

Once the task's delay has elapsed and it begins execution, print:

```
Task-2 is running
```

When all tasks have been executed, print the following message to indicate the scheduler thread is shutting down:

```
Scheduler thread exiting
```

To achieve this functionality, implement a `DelayedTaskScheduler` class:

- `DelayedTaskScheduler(int numberOfTasks)`: Initialize the scheduler with a specified number of tasks to run.
- `schedule(Runnable runnable, int delayTime)`: Schedule a task to execute after a delay of `delayTime`.
- (Optional) `void start()`: Initiates the processing of all scheduled tasks. This method may be unnecessary depending on the specific implementation.
- (Optional) `void shutdown()`: Ensures all scheduled tasks are executed before program termination. This method may be unnecessary depending on the specific implementation.

**Constraints:**
- 1 <= `numberOfTasks` <= 100
- 1000 <= `delayTime` <= 5000
- Tasks are executed in the order they are scheduled based on their `delayTime`.

**Example:**
> **Input:**
> ["DelayedTaskScheduler","schedule","schedule","schedule","schedule","schedule"]
> [[5],[1,1000],[2,2000],[3,3000],[4,4000],[5,5000]]
>
> **Output:**
>  ```
> Scheduling Task-1 to run in 1000 ms
> Scheduling Task-2 to run in 2000 ms
> Scheduling Task-3 to run in 3000 ms
> Scheduling Task-4 to run in 4000 ms
> Scheduling Task-5 to run in 5000 ms
> Task-1 is running
> Task-2 is running
> Task-3 is running
> Task-4 is running
> Task-5 is running
> Scheduler thread exiting
>```
>
> **Explanation:**
> 1. `DelayedTaskScheduler taskScheduler = new DelayedTaskScheduler(5);` creates a scheduler for 5 tasks.
> 2. `taskScheduler.schedule(1,1000)` // Schedule `Task-1` to run in 1000 ms. It prints "Scheduling Task-1 to run in 1000 ms". After 1000 ms, "Task-1 is running" should be printed.
> 3. `taskScheduler.schedule(2,2000)` // Schedule `Task-2` to run in 2000 ms.
> 3. `taskScheduler.schedule(3,3000)` // Schedule `Task-3` to run in 3000 ms.
> 4. `taskScheduler.schedule(4,4000)` // Schedule `Task-4` to run in 4000 ms.
> 5. `taskScheduler.schedule(5,5000)` // Schedule `Task-5` to run in 5000 ms.

## 推荐算法

**用单线程定时队列按到期时间执行任务**

每个任务从提交时开始计时，后提交的任务也可能先到期。单个工作线程按到期顺序运行任务。关闭时只停止接收新任务，不取消已经排队的任务，等最后一个任务执行完再打印退出消息。

设共提交 n 个任务。不计等待和任务自身耗时，单次入队或取出时间 O(log(n + 1))，总调度时间 O(n log(n + 1))，队列空间 O(n)。主动关闭会等待剩余任务结束。

## 伪代码

```text
初始化单线程定时队列，记住任务总数，编号从 1 开始
start 可预先启动工作线程，不调用时由首次提交启动
提交任务时分配编号，打印编号和延迟毫秒数
    把任务按当前时刻加延迟得到的到期时间排入队列
    提交数达到总数时停止接收新任务
工作线程等到最早任务到期，打印其运行消息，执行任务，再处理下一个
调用 shutdown 时停止接收任务并等待队列清空、执行结束
线程终止时打印 Scheduler thread exiting
```

## Solution

```java
import java.util.concurrent.*;

public class DelayedTaskScheduler {
    private final ScheduledThreadPoolExecutor timer = new ScheduledThreadPoolExecutor(1) {
        @Override
        protected void terminated() {
            System.out.println("Scheduler thread exiting");
        }
    };
    private final int total;
    private int submitted;

    public DelayedTaskScheduler(int numberOfTasks) {
        total = numberOfTasks;
    }

    public void start() {
        timer.prestartCoreThread();
    }

    public synchronized void schedule(Runnable runnable, int delayTime) throws InterruptedException {
        if (timer.isShutdown()) throw new IllegalStateException("Scheduler closed");
        int id = ++submitted;
        System.out.println("Scheduling Task-" + id + " to run in " + delayTime + " ms");
        timer.schedule(() -> {
            System.out.println("Task-" + id + " is running");
            runnable.run();
        }, delayTime, TimeUnit.MILLISECONDS);
        if (submitted == total) timer.shutdown();
    }

    public void shutdown() {
        synchronized (this) {
            timer.shutdown();
        }
        try {
            timer.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }
}
```
