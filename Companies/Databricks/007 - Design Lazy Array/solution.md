# Design Lazy Array

| Field | Value |
| --- | --- |
| Company | Databricks |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/databricks/coding-questions/68539976d3dbd4fb8b026e9e/practice?questionId=68539b6bd3dbd4fb8b026e9f |

## Problem

Design a class `LazyArray` that supports **deferred mapping** operations on an integer array. The class should allow chaining multiple transformations via a `map` method, but defer their execution until an `indexOf` query is made.

Specifically, implement `LazyArray` class:

* `LazyArray(int[] arr)` Initializes the class with a list of elements `arr`.
* `LazyArray map(Function fn)` returns a new `LazyArray` instance that accumulates `$$F(n)$$` into its transformation pipeline but without applying it immediately.
* `int indexOf(int target)` applies all accumulated functions to each original element and returns the zero-based index of the first transformed value equal to `target`. If no match is found, returns `-1`.

It is guaranteed that any valid query yields at most one matching index.

**Constraints:**

* 1 <= `arr.length` <= `$$10^5$$`
* Up to 10 chained `map` calls before any `indexOf` call.
* Each `map` function transforms exactly one element (no filtering or insertion).

**Example 1:**
> **Input:** arr = [10, 20, 30, 40, 50], `$$F(n)$$`= n -> n * 2, target = 40
> **Output:** 1
> **Explanation:** The pipeline contains one function n -> n * 2. Applying it to each element of the input array produces [20, 40, 60, 80, 100]. The first occurrence of 40 is at index 1.
> - `LazyArray array = new LazyArray([10, 20, 30, 40, 50]);`
> - `array.map(n -> n * 2).indexOf(40);` // Returns 1.

**Example 2:**
> **Input:** arr = [10, 20, 30, 40, 50], `$$F_1(n)$$` = n -> n * 2, `$$F_2(n)$$` = n -> n * 3, target = 240
> **Output:** 3
> **Explanation:** The pipeline contains two functions and the invocation chain as follows:
> - `LazyArray array = new LazyArray([10, 20, 30, 40, 50]);`
> - `array.map(n -> n * 2).map(n -> n * 3).indexOf(240);` // Returns 3.

**Example 3:**

> **Input:** arr = [1, 2, 3, 4, 5], `$$F(n)$$`= n -> n + 10, target = 100
> **Output:** -1

## 推荐算法

**共享原数组，复制变换列表，查询时才逐项计算**

map 只记录要做的变换，不立即处理每个数。新对象复制旧的函数列表后再追加函数，因此从同一个对象分出的两条变换链不会相互影响。查询按原下标顺序执行，命中就可以停止。

设数组长 n、当前有 f 个函数，每次调用函数耗时 O(1)。构造时间与空间 O(n)，一次 map 时间与新增空间 O(f + 1)，一次查询最坏时间 O(n(f + 1))，查询额外空间 O(1)。

## 伪代码

```text
初始化时复制原数组，准备空函数列表
调用 map 时新建一个共享原数组的对象
    复制已有函数列表，把新函数追加在末尾，返回新对象
调用 indexOf 时按下标从小到大读取原值
    按登记顺序逐个应用函数，上一步的输出作为下一步的输入
    若最终值等于目标，立即返回该原始下标
全部读完还没命中就返回 -1
```

## Solution

```java
import java.util.*;
import java.util.function.*;

public class LazyArray {
    private final int[] originalArray;
    private final List<Function<Integer, Integer>> functions;

    public LazyArray(int[] arr) {
        this.originalArray = arr.clone();
        this.functions = new ArrayList<>();
    }

    private LazyArray(int[] arr, List<Function<Integer, Integer>> functions) {
        this.originalArray = arr;
        this.functions = new ArrayList<>(functions);
    }

    public LazyArray map(Function<Integer, Integer> fn) {
        // Create new LazyArray with same original array but updated function chain
        LazyArray newArray = new LazyArray(this.originalArray, this.functions);
        newArray.functions.add(fn);
        return newArray;
    }

    public int indexOf(int target) {
        for (int i = 0; i < originalArray.length; i++) {
            int value = originalArray[i];
            for (Function<Integer, Integer> fn : functions) {
                value = fn.apply(value);
            }
            if (value == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        // Test case 1
        LazyArray arr1 = new LazyArray(new int[]{10, 20, 30, 40, 50});
        System.out.println(arr1.map(n -> n * 2).indexOf(40)); // Expected: 1

        // Test case 2
        LazyArray arr2 = new LazyArray(new int[]{10, 20, 30, 40, 50});
        System.out.println(arr2.map(n -> n * 2).map(n -> n * 3).indexOf(240)); // Expected: 3

        // Test case 3
        LazyArray arr3 = new LazyArray(new int[]{1, 2, 3, 4, 5});
        System.out.println(arr3.map(n -> n + 10).indexOf(100)); // Expected: -1

        // Test case 4
        LazyArray arr4 = new LazyArray(new int[]{5, 10, 15, 20, 25});
        System.out.println(arr4.map(n -> n * 2).map(n -> n + 5).map(n -> n / 3).indexOf(11)); // Expected: 2

        // Test case 5
        LazyArray arr5 = new LazyArray(new int[]{-5, 1, 2, -1, 10});
        System.out.println(arr5.map(n -> n * 3).map(n -> n + 4).map(n -> n - 2).indexOf(8)); // Expected: 2
    }
}
```
