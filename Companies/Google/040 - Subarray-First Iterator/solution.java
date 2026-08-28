import java.util.*;

class Solution implements Iterator<Integer> {

    private int[] a;
    private int[] b;
    private int indexB;
    private int indexA;
    private HashSet<Integer> setB;

    public Solution(int[] a, int[] b) {
        this.a = a;
        this.b = b;
        this.indexB = 0;
        this.indexA = 0;
        this.setB = new HashSet<>();
        // Pre-process array b into a HashSet for O(1) lookups
        for (int val : b) {
            setB.add(val);
        }
    }

    @Override
    public boolean hasNext() {
        if (indexB < b.length) {
            // There are still elements left in array b
            return true;
        }
        // Skip elements in array a that are already in setB to avoid duplicates
        while (indexA < a.length) {
            if (!setB.contains(a[indexA])) {
                return true;
            } else {
                indexA++;
            }
        }
        // No more elements to iterate
        return false;
    }

    @Override
    public Integer next() {
        if (indexB < b.length) {
            // Return the next element from array b
            return b[indexB++];
        }
        // Return the next element from array a that is not in setB
        while (indexA < a.length) {
            int val = a[indexA++];
            if (!setB.contains(val)) {
                return val;
            }
        }
        // If no more elements are available, throw an exception
        throw new NoSuchElementException();
    }

    public static void main(String[] args) {
        int[] a1 = {1, 2, 3, 4, 5};
        int[] b1 = {3, 5};
        Solution iter1 = new Solution(a1, b1);
        System.out.print("Test Case 1: ");
        while (iter1.hasNext()) {
            System.out.print(iter1.next() + " ");
        }
        System.out.println(); // Expected output: 3 5 1 2 4

        int[] a2 = {10, 20, 30, 40};
        int[] b2 = {20, 50};
        Solution iter2 = new Solution(a2, b2);
        System.out.print("Test Case 2: ");
        while (iter2.hasNext()) {
            System.out.print(iter2.next() + " ");
        }
        System.out.println(); // Expected output: 20 50 10 30 40

        int[] a3 = {7, 8, 9};
        int[] b3 = {1, 2, 3};
        Solution iter3 = new Solution(a3, b3);
        System.out.print("Test Case 3: ");
        while (iter3.hasNext()) {
            System.out.print(iter3.next() + " ");
        }
        System.out.println(); // Expected output: 1 2 3 7 8 9

        int[] a4 = {1, 1, 2, 2};
        int[] b4 = {2, 2};
        Solution iter4 = new Solution(a4, b4);
        System.out.print("Test Case 4: ");
        while (iter4.hasNext()) {
            System.out.print(iter4.next() + " ");
        }
        System.out.println(); // Expected output: 2 2 1 1
    }
}
