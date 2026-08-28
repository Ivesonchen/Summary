import java.util.*;

public class Solution {
    public List<List<Integer>> randomlyPartition(int[] nums, int k) {
        shuffle(nums);

        List<List<Integer>> result = new ArrayList<>();
        int segmentSize = nums.length / k;

        for (int i = 0; i < k; i++) {
            List<Integer> segment = new ArrayList<>();
            for (int j = 0; j < segmentSize; j++) {
                segment.add(nums[i * segmentSize + j]);
            }
            result.add(segment);
        }

        return result;
    }

    // Shuffle the array using Fisher-Yates algorithm
    private void shuffle(int[] nums) {
        Random rand = new Random();
        for (int i = nums.length - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }

    public static void main(String[] args) {
        System.out.println("====== Test 1 ======");
        List<List<Integer>> res1 = (new Solution()).randomlyPartition(new int[] {1, 2, 3, 4, 5, 6}, 2);
        System.out.println(res1);
        // Expected: Two segments, each with 3 elements, like [1, 5, 6] and [4, 2, 3]

        System.out.println("====== Test 2 ======");
        List<List<Integer>> res2 = (new Solution()).randomlyPartition(new int[] {1, 2, 3, 4}, 4);
        System.out.println(res2); // Expected: Four segments, each with 1 element, like [4], [2], [1], [3]

        System.out.println("====== Test 3 ======");
        List<List<Integer>> res3 = (new Solution()).randomlyPartition(new int[] {1, 1, 2, 2}, 2);
        System.out.println(res3); // Expected: Two segments, each with 2 elements, like [1, 1] and [2, 2]

        System.out.println("====== Test 4 ======");
        List<List<Integer>> res4 = (new Solution()).randomlyPartition(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12},3);
        System.out.println(res4);
        // Expected: Three segments, each with 4 elements, like [1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12]

        System.out.println("====== Test 5 ======");
        List<List<Integer>> res5 = (new Solution())
                .randomlyPartition(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16}, 4);
        System.out.println(res5);
        // Expected: Four segments, each with 4 elements, like [1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12], [13, 14, 15, 16]
    }
}
