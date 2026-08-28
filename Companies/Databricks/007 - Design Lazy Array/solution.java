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
