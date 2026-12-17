# Iterator with Filter

| Field | Value |
| --- | --- |
| Company | Coinbase |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/coinbase/coding-questions/678dc014fa7ce9616e190fb6/practice?questionId=678dc780fa7ce9616e190fb7 |

## Problem

Design a custom iterator that filters elements from a provided list based on a specified filter function `$$F(n)$$`. The iterator should return only the elements that satisfy the filter condition (considered "valid") while preserving their original order.

Note that the dataset may contain over a million elements, but the number of `next()` calls is relatively small, the implementation must be efficient and optimized for this use case.

Implement the `FilteringIterator` class:
- `FilteringIterator(List<Integer> arr, Predicate<Integer> filter)`:  Initializes the iterator with a list of integers and a filter function.
- `boolean hasNext()`: Returns `true` if there are additional **valid** elements remaining in the sequence to iterate over.
- `int next()`: Returns the next **valid** integer in the sequence.

**Constraints:**
- The list contains between 0 and 10<sup>5</sup> elements.
- Each element in the list is an integer within the range [-10<sup>9</sup>, 10<sup>9</sup>].
- The filter function can perform any valid integer-based condition.

**Example 1:**
> **Input:** nums = [1, 2, 3, 4, 5, 6, 7, 8], `$$F(n)$$` = n -> n % 2 == 0
**Output:** [2, 4, 6, 8]
**Explanation:** The filter function filters out even numbers from the array. By calling `next()` repeatedly until `hasNext()` returns false, the order of elements returned by next should be: [2, 4, 6, 8]

**Example 2:**
> **Input:** nums = [0, 3, 5, 7, 10, 12, 15], `$$F(n)$$` = n -> n > 5
> **Output:** [7, 10, 12, 15]

**Example 3:**
> **Input:** nums = [2, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13], filter = x -> isPrime(x)
> **Output:** [2, 5, 7, 11, 13]

## 推荐算法

**按需前进，只预存下一个符合条件的元素**

不必预先过滤整张表。把扫描位置停在已找到的合格值之后，用一个位置缓存这个值。反复调用 hasNext 只看缓存，不会跳过元素，只有 next 才会消费它并继续查找。

设列表有 n 项，随机访问和判定各用 O(1) 时间。构造或一次 next 扫描 s 项时耗时 O(1 + s)，hasNext 时间 O(1)，完整迭代时间 O(n + 1)，额外空间 O(1)。

## 伪代码

```text
保存列表和判定函数，从下标 0 开始，先预取一次
预取时清空缓存，从当前位置向后扫描
    每读一个值就前进一格，遇到首个合格值则缓存它并停止
    扫到末尾仍未命中，缓存保持为空
hasNext 返回缓存是否有值
next 若缓存为空则抛出 NoSuchElementException
    否则暂存当前值，再预取一次，返回暂存的值
```

## Solution

```java
import java.util.*;
import java.util.function.Predicate;

class FilteringIterator implements Iterator<Integer> {
    private List<Integer> arr;
    private Predicate<Integer> filter;
    private int currentIndex;
    private Integer nextElement;

    public FilteringIterator(List<Integer> arr, Predicate<Integer> filter) {
        this.arr = arr;
        this.filter = filter;
        this.currentIndex = 0;
        advance(); // Initialize the first valid element
    }

    private void advance() {
        nextElement = null;
        while (currentIndex < arr.size()) {
            Integer current = arr.get(currentIndex++);
            if (filter.test(current)) {
                nextElement = current;
                break;
            }
        }
    }

    @Override
    public boolean hasNext() {
        return nextElement != null;
    }

    @Override
    public Integer next() {
        if (nextElement == null) {
            throw new NoSuchElementException("No more elements that satisfy the filter.");
        }
        Integer result = nextElement;
        advance(); // Move to the next valid element
        return result;
    }
}

public class Solution {
    public static void test1() {
        List<Integer> array = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
        Predicate<Integer> isEven = x -> x % 2 == 0;
        FilteringIterator iterator = new FilteringIterator(array, isEven);
        System.out.print("Test 1 - Even Numbers: ");
        printResult(iterator); // Expected Output: [2, 4, 6, 8]
    }

    public static void test2() {
        List<Integer> array = Arrays.asList(0, 3, 5, 7, 10, 12, 15);
        Predicate<Integer> greaterThanFive = x -> x > 5;
        FilteringIterator iterator = new FilteringIterator(array, greaterThanFive);
        System.out.print("Test 2 - Numbers Greater Than 5: ");
        printResult(iterator); // Expected Output: [7, 10, 12, 15]
    }

    public static void test3() {
        List<Integer> array = Arrays.asList(2, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13);
        Predicate<Integer> isPrime = x -> isPrime(x);
        FilteringIterator iterator = new FilteringIterator(array, isPrime);
        System.out.print("Test 3 - Prime Numbers: ");
        printResult(iterator); // Expected Output: [2, 5, 7, 11, 13]
    }

    private static boolean isPrime(int num) {
        if (num <= 1)
            return false;
        if (num == 2)
            return true;
        if (num % 2 == 0)
            return false;
        for (int i = 3; i <= Math.sqrt(num); i += 2)
            if (num % i == 0)
                return false;
        return true;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
    }

    private static void printResult(FilteringIterator iterator) {
        List<Integer> result = new ArrayList<>();
        while (iterator.hasNext()) {
            result.add(iterator.next());
        }
        System.out.println(result);
    }
}
```
