# Data Labeling Task Scheduler

| Field | Value |
| --- | --- |
| Company | Openai |
| Difficulty | HARD |
| Topics | GREEDY |
| Interview stage | ONSITE, SCREENING |
| Frequency | 4 |
| Source | https://www.hack2hire.com/question-bank/companies/openai/coding-questions/69fc0e7f574d87bc49005a3c/practice?questionId=69fc0ee4574d87bc49005a3d |

## Problem

A data labeling platform manages tasks, human annotators, and AI models. Each entity is represented by a 1-indexed string ID.

You are given integers `totalTask`, `totalModel`, `totalHuman`, and `k`:

* Tasks are labeled `"t1"`, `"t2"`, ..., `"t{totalTask}"`.
* Models are labeled `"m1"`, `"m2"`, ..., `"m{totalModel}"`.
* Human annotators are labeled `"h1"`, `"h2"`, ..., `"h{totalHuman}"`.

An assignment is represented as `[task, model, human]`, meaning the specified human annotates the specified task using the specified model. A task may appear in multiple assignments, meaning the same task can be annotated by multiple humans and paired with multiple models.

Return **any valid schedule** as a list of assignments such that:

* Each human appears in at least `k` assignments.
* The same human cannot annotate the same task more than once.
* Every assignment uses valid task, model, and human IDs within the given ranges.

If no valid schedule exists, return an empty list.

**Constraints:**
- 1 ≤ `totalTask`, `totalModel`, `totalHuman` ≤ 100
- 0 ≤ `k` ≤ `totalTask`

**Example 1:**

> **Input:** totalTask = 3, totalModel = 1, totalHuman = 2, k = 2
> **Output:** [["t1", "m1", "h1"], ["t2", "m1", "h2"], ["t2", "m1", "h1"], ["t3", "m1", "h2"]]
> **Explanation:** This is one of the possible answers. Each human annotates 2 distinct tasks: "h1" works on "t1" and "t2", while "h2" works on "t2" and "t3". Neither human annotates the same task twice, and both satisfy the minimum requirement of k = 2 assignments.

**Example 2:**

> **Input:** totalTask = 1, totalModel = 1, totalHuman = 1, k = 1
> **Output:** [["t1", "m1", "h1"]]

**Example 3:**

> **Input:** totalTask = 2, totalModel = 3, totalHuman = 3, k = 2
> **Output:** [["t1", "m1", "h1"], ["t2", "m1", "h2"], ["t1", "m1", "h3"], ["t2", "m1", "h1"], ["t1", "m1", "h2"], ["t2", "m1", "h3"]]

## 推荐算法

**让每人按轮次循环选任务，统一使用第一个模型**

限制只禁止同一个人重复标同一个任务，不限制不同人共享任务，也不要求每个模型都用到。每轮把某人的任务编号向后挪一位，轮数不超过任务总数就不会重复。安排恰好 k 轮即可满足每人的下限。

设有 H 名标注员，每人需要 k 次，题内编号长度有界。时间 O(1+Hk)，除输出外空间 O(1)，结果占空间 O(1+Hk)。

## 伪代码

```text
建立空日程，若 k 为 0 就直接返回
若任务、模型或人员不足 1 个，或 k 超过任务数，返回空日程
按轮号 r 从 0 到 k−1 依次安排
    对每个人员编号 i 从 1 到 H，计算任务编号为 (i−1+r) 对任务数取余再加 1
    依次填入带 t 前缀的任务、模型 m1、带 h 前缀的人员，把这条安排加入日程
返回日程
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<String>> buildSchedule(int totalTask, int totalModel, int totalHuman, int k) {
        List<List<String>> result = new ArrayList<>();

        if (k == 0) {
            return result;
        }

        if (totalTask <= 0 || totalModel <= 0 || totalHuman <= 0) {
            return result;
        }

        if (k > totalTask) {
            return result;
        }

        for (int round = 0; round < k; round++) {
            for (int humanIndex = 1; humanIndex <= totalHuman; humanIndex++) {
                int taskIndex = ((humanIndex - 1 + round) % totalTask) + 1;
                String taskId = "t" + taskIndex;
                String modelId = "m1";
                String humanId = "h" + humanIndex;

                List<String> assignment = new ArrayList<>();
                assignment.add(taskId);
                assignment.add(modelId);
                assignment.add(humanId);
                result.add(assignment);
            }
        }

        return result;
    }

    /* Helper function to check if the schedule is valid */
    private static boolean isValidSchedule(List<List<String>> result, int totalTask, int totalModel, int totalHuman, int k) {
        if (result == null) {
            return false;
        }

        boolean impossible = k > totalTask;
        if (k > 0 && (totalTask <= 0 || totalModel <= 0 || totalHuman <= 0)) {
            impossible = true;
        }

        if (impossible) {
            return result.isEmpty();
        }

        int[] humanCount = new int[totalHuman + 1];
        Set<String> seenPair = new HashSet<>();

        for (List<String> assignment : result) {
            if (assignment == null || assignment.size() != 3) {
                return false;
            }

            int taskId = parseIdInRange(assignment.get(0), "t", totalTask);
            int modelId = parseIdInRange(assignment.get(1), "m", totalModel);
            int humanId = parseIdInRange(assignment.get(2), "h", totalHuman);
            if (taskId == -1 || modelId == -1 || humanId == -1) {
                return false;
            }

            String pairKey = taskId + "#" + humanId;
            if (!seenPair.add(pairKey)) {
                return false;
            }

            humanCount[humanId] = humanCount[humanId] + 1;
        }

        for (int humanId = 1; humanId <= totalHuman; humanId++) {
            if (humanCount[humanId] < k) {
                return false;
            }
        }

        return true;
    }

    private static int parseIdInRange(String value, String prefix, int maxValue) {
        if (value == null || !value.startsWith(prefix)) {
            return -1;
        }

        String numberPart = value.substring(prefix.length());
        if (numberPart.isEmpty()) {
            return -1;
        }

        for (int i = 0; i < numberPart.length(); i++) {
            if (!Character.isDigit(numberPart.charAt(i))) {
                return -1;
            }
        }

        int id = Integer.parseInt(numberPart);
        if (id < 1 || id > maxValue) {
            return -1;
        }

        return id;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");
        List<List<String>> result = new Solution().buildSchedule(3, 1, 2, 2);
        System.out.println(result);
        // One of the possible outputs: [[t1, m1, h1], [t2, m1, h2], [t2, m1, h1], [t3, m1, h2]]
        System.out.println(isValidSchedule(result, 3, 1, 2, 2));
        // Expected: true
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");
        List<List<String>> result = new Solution().buildSchedule(1, 1, 1, 1);
        System.out.println(result);
        // One of the possible outputs: [[t1, m1, h1]]
        System.out.println(isValidSchedule(result, 1, 1, 1, 1));
        // Expected: true
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");
        List<List<String>> result = new Solution().buildSchedule(2, 3, 3, 2);
        System.out.println(result);
        // One of the possible outputs: [[t1, m1, h1], [t2, m1, h2], [t1, m1, h3], [t2, m1, h1], [t1, m1, h2], [t2, m1, h3]]
        System.out.println(isValidSchedule(result, 2, 3, 3, 2));
        // Expected: true
    }

    private static void test4() {
        System.out.println("===== Test 4 =====");
        List<List<String>> result = new Solution().buildSchedule(4, 2, 2, 4);
        System.out.println(result);
        // One of the possible outputs: [[t1, m1, h1], [t2, m1, h2], [t2, m1, h1], [t3, m1, h2], [t3, m1, h1], [t4, m1, h2], [t4, m1, h1], [t1, m1, h2]]
        System.out.println(isValidSchedule(result, 4, 2, 2, 4));
        // Expected: true
    }
}
```
