# Multithreaded Array Sort

| Field | Value |
| --- | --- |
| Company | Xai |
| Difficulty | HARD |
| Topics | CONCURRENCY |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/xai/coding-questions/695ece632e3ae59d53a81ea6/practice?questionId=695ecf112e3ae59d53a81ea7 |

## Problem

A data processing service aims to accelerate array sorting by using multiple threads. Given an integer array `nums` of length `n` and an integer `k` (the number of worker threads), return a sorted array containing all elements of `nums` in **ascending order**. The following constraints must be met:

* Divide `nums` into `k` segments, each as evenly sized as possible, so that each thread is responsible for one segment.
* Threads operate **in parallel** and cannot access elements outside of their assigned segments.
* Each thread can only read from and write to its own assigned segment.
* Once all threads complete their sorting, merge the results into a single fully sorted array.

**Constraints:**

* `$$1$$` ≤ `nums.length` ≤ `$$10^5$$`
* `$$-10^9$$` ≤ `nums[i]` ≤ `$$10^9$$`
* 1 ≤ `k` ≤ `nums.length`

**Example 1:**

> **Input:** nums = [5, 2, 3, 1, 4], k = 2
> **Output:** [1, 2, 3, 4, 5]
> **Explanation:** The array is sorted by dividing it into two segments, each processed by a separate worker thread running in parallel.

**Example 2:**

> **Input:** nums = [-5, 3, -1, 3, 0, -5, 7, 2], k = 1
> **Output:** [-5, -5, -1, 0, 2, 3, 3, 7]

**Example 3:**

> **Input:** nums = [42, -17, 33, 8, -99, 56, 0, 23, -42, 71, 19, -5, 88, 64, -31, 15, 99, -8, 3, 50, -60, 77, 12, -23, 45, 6, -71, 38, 91, -14], k = 10
> **Output:** [-99, -71, -60, -42, -31, -23, -17, -14, -8, -5, 0, 3, 6, 8, 12, 15, 19, 23, 33, 38, 42, 45, 50, 56, 64, 71, 77, 88, 91, 99]

## 推荐算法

**均分连续区间并行排序，再用小根堆做多路归并**

将余数分给前几段，每段长度最多相差一。各线程只读写分给自己的半开区间，排序时没有交叉写入。所有分段都排好后，全局最小的未输出元素一定在某段的队首，归并时只需比较这些队首。

数组长 n，线程数 k，最长段长 s = ⌈n/k⌉。排序总工作时间 O(n log(s + 1))，理想并行排序时间 O(s log(s + 1) + k)，串行归并时间 O(n log(k + 1))。段表和堆空间 O(k)，计各段排序栈及结果总空间 O(n + k)。

## 伪代码

```text
将 n 除以 k，商为基本段长，余数为 r，前 r 段各多分一个元素
依次记下 k 段互不重叠的左右边界，左闭右开
为每段提交一个排序任务，线程只对该段原地升序排序
等待各段排序完成并关闭线程池
将每个非空段的首值、段号和下标放入按值排序的小根堆
反复取出堆顶，将它的值写到结果数组下一个位置
    若本段还有未输出元素，就把同段下一项放回堆
堆为空时返回合并后的升序数组
```

## Solution

```java
import java.util.*;
import java.util.concurrent.*;

class Segment {
    int value;
    int id;
    int index;

    Segment(int value, int id, int index) {
        this.value = value;
        this.id = id;
        this.index = index;
    }
}

public class Solution {
    public int[] multiThreadSort(int[] nums, int k) {
        int n = nums.length;
        if (n == 0) {
            return new int[0];
        }

        // Calculate segment boundaries
        int[][] segments = new int[k][2];
        int baseSize = n / k;
        int remainder = n % k;
        int start = 0;

        for (int i = 0; i < k; i++) {
            int segmentSize = baseSize + (i < remainder ? 1 : 0);
            segments[i][0] = start;
            segments[i][1] = start + segmentSize;
            start = start + segmentSize;
        }

        // Sort each segment in parallel
        ExecutorService executor = Executors.newFixedThreadPool(k);
        List<Future<?>> futures = new ArrayList<>();

        for (int i = 0; i < k; i++) {
            final int segStart = segments[i][0];
            final int segEnd = segments[i][1];

            Future<?> future = executor.submit(() -> {
                Arrays.sort(nums, segStart, segEnd);
            });
            futures.add(future);
        }

        // Wait for all tasks to complete
        for (Future<?> future : futures) {
            try {
                future.get();
            } catch (InterruptedException | ExecutionException e) {
                e.printStackTrace();
            }
        }
        executor.shutdown();

        // K-way merge
        int[] result = new int[n];
        PriorityQueue<Segment> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.value, b.value));

        // Initialize with first element of each segment
        for (int i = 0; i < k; i++) {
            if (segments[i][0] < segments[i][1]) {
                pq.offer(new Segment(nums[segments[i][0]], i, segments[i][0]));
            }
        }

        int resultIndex = 0;
        while (!pq.isEmpty()) {
            Segment segment = pq.poll();
            result[resultIndex] = segment.value;
            resultIndex = resultIndex + 1;

            // Add next element from same segment
            int nextIndex = segment.index + 1;
            if (nextIndex < segments[segment.id][1]) {
                pq.offer(new Segment(nums[nextIndex], segment.id, nextIndex));
            }
        }

        return result;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");

        Solution solution = new Solution();
        int[] nums = {5, 2, 3, 1, 4};
        int[] result = solution.multiThreadSort(nums, 2);
        System.out.println(Arrays.toString(result)); // Expected: [1, 2, 3, 4, 5]
    }

    private static void test2() {
        System.out.println("\n ===== Test 2 =====");

        Solution solution = new Solution();
        int[] nums = {-5, 3, -1, 3, 0, -5, 7, 2};
        int[] result = solution.multiThreadSort(nums, 1);
        System.out.println(Arrays.toString(result)); // Expected: [-5, -5, -1, 0, 2, 3, 3, 7]
    }

    private static void test3() {
        System.out.println("\n ===== Test 3 =====");

        Solution solution = new Solution();
        int[] nums = {42, -17, 33, 8, -99, 56, 0, 23, -42, 71, 19, -5, 88, 64, -31, 15, 99, -8, 3, 50, -60, 77, 12, -23,
                45, 6, -71, 38, 91, -14};
        int[] result = solution.multiThreadSort(nums, 10);
        System.out.println(Arrays.toString(result));
        // Expected: [-99, -71, -60, -42, -31, -23, -17, -14, -8, -5, 0, 3, 6, 8, 12,
        // 15, 19, 23, 33, 38, 42, 45, 50, 56, 64, 71, 77, 88, 91, 99]
    }
}
```

## Test cases

**Case 1**

```
Input:    arg0 = [5, 2, 3, 1, 4]
Input:    arg1 = 2
Expected: [1, 2, 3, 4, 5]
```

**Case 2**

```
Input:    arg0 = [-5, 3, -1, 3, 0, -5, 7, 2]
Input:    arg1 = 1
Expected: [-5, -5, -1, 0, 2, 3, 3, 7]
```

**Case 3**

```
Input:    arg0 = [42, -17, 33, 8, -99, 56, 0, 23, -42, 71, 19, -5, 88, 64, -31, 15, 99, -8, 3, 50, -60, 77, 12, -23, 45, 6, -71, 38, 91, -14]
Input:    arg1 = 10
Expected: [-99, -71, -60, -42, -31, -23, -17, -14, -8, -5, 0, 3, 6, 8, 12, 15, 19, 23, 33, 38, 42, 45, 50, 56, 64, 71, 77, 88, 91, 99]
```
