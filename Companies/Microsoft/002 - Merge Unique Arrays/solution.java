import java.util.*;

class Solution {
    public int[] mergeUniqueArrays(int[] nums1, int[] nums2) {
        List<Integer> values = new ArrayList<>();
        int first = 0;
        int second = 0;

        // Merge both sorted arrays while skipping repeated output values
        while (first < nums1.length || second < nums2.length) {
            int next;

            if (second == nums2.length || (first < nums1.length && nums1[first] <= nums2[second])) {
                next = nums1[first];
                first = first + 1;
            } else {
                next = nums2[second];
                second = second + 1;
            }

            if (values.isEmpty() || values.get(values.size() - 1) != next) {
                values.add(next);
            }
        }

        int[] result = new int[values.size()];
        for (int i = 0; i < values.size(); i = i + 1) {
            result[i] = values.get(i);
        }

        return result;
    }

}
