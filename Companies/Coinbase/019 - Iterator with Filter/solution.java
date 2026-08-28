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
