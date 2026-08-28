# Design Delayed Tasks Scheduler

| Field | Value |
| --- | --- |
| Company | Confluent |
| Difficulty | HARD |
| Topics | CONCURRENCY |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/confluent/coding-questions/677ed3e4052a260e0165706e/practice?questionId=677ed3ec052a260e0165706f |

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
