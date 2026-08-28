import java.util.*;

class InterleaveIterator {

    int[][] arr;
    boolean isCycled;
    Queue<int[]> queue;

    public InterleaveIterator(int[][] arr, boolean isCycled) {
        this.arr = arr;
        this.isCycled = isCycled;
        this.queue = new LinkedList<>();
        this.reset();
    }

    public boolean hasNext() {
        return isCycled || !queue.isEmpty();
    }

    public int next() {
        if (queue.size() == 0) {
            if (isCycled) {
                this.reset();
            } else {
                throw new RuntimeException("No next element");
            }
        }

        int[] pair = queue.poll();
        int i = pair[0], j = pair[1]; // i is the list idx, j is the element idx
        if (j + 1 < arr[i].length) {
            queue.add(new int[]{i, j + 1});
        }
        return arr[i][j];
    }

    public void reset() {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length > 0) {
                queue.add(new int[]{i, 0});
            }
        }
    }
}

public class Solution {
    public static void main(String[] args) {
        System.out.print("Test case 1: ");
        int[][] arr1 = {{1, 2}, {3}, {4}};
        InterleaveIterator iterator1 = new InterleaveIterator(arr1, true);
        System.out.println(stringifyResult(iterator1, 10)); // Expected: [1, 3, 4, 2, 1, 3, 4, 2, 1, 3]

        System.out.print("Test case 2: ");
        int[][] arr2 = {{1, 2}, {3, 4}, {5, 6}};
        InterleaveIterator iterator2 = new InterleaveIterator(arr2, false);
        System.out.println(stringifyResult(iterator2)); // Expected: [true, 1, true, 3, true, 5, true, 2, true, 4, true, 6, false]

        System.out.print("Test case 3: ");
        int[][] arr3 = {{1, 2}, {3}, {4, 5, 6, 7}};
        InterleaveIterator iterator3 = new InterleaveIterator(arr3, true);
        System.out.println(stringifyResult(iterator3, 12)); // Expected: [1, 3, 4, 2, 5, 6, 7, 1, 3, 4, 2, 5]


    }

    // Helper function to print result
    private static String stringifyResult(InterleaveIterator iterator) {
        List<String> result = new ArrayList<>();
        while (iterator.hasNext()) {
            result.add(iterator.hasNext() + "");
            result.add(iterator.next() + "");
        }
        result.add(iterator.hasNext() + "");

        return result.toString();
    }

    private static String stringifyResult(InterleaveIterator iterator, int times) {
        List<Integer> result = new ArrayList<>();
        while (iterator.hasNext() && times > 0) {
            result.add(iterator.next());
            times--;
        }
        return result.toString();
    }
}
