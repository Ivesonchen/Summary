import java.util.*;

public class Solution {
    public String[] encode(int[] values) {
        if (values == null || values.length == 0) {
            return new String[0];
        }

        List<String> runs = new ArrayList<>();
        int i = 0;

        while (i < values.length) {
            // Count consecutive identical values
            int runStart = i;
            int value = values[i];
            int count = 1;

            while (i + 1 < values.length && values[i + 1] == value) {
                i++;
                count++;
            }

            // Check if we can use RLE (need at least 8 repeats, or it's the last run)
            if (count >= 8 || (i == values.length - 1 && count > 1)) {
                runs.add("RLE[" + value + "," + count + "]");
                i++;
            } else {
                // Use BP for up to 8 values
                int bpStart = runStart;
                int bpEnd = Math.min(bpStart + 8, values.length);

                StringBuilder bp = new StringBuilder("BP[");
                for (int j = bpStart; j < bpEnd; j++) {
                    if (j > bpStart)
                        bp.append(",");
                    bp.append(values[j]);
                }
                bp.append("]");
                runs.add(bp.toString());

                i = bpEnd;
            }
        }

        return runs.toArray(new String[0]);
    }

    public int[] decode(String[] runs) {
        if (runs == null || runs.length == 0) {
            return new int[0];
        }

        List<Integer> result = new ArrayList<>();

        for (String run : runs) {
            if (run.startsWith("RLE[")) {
                // Parse RLE run
                String content = run.substring(4, run.length() - 1);
                String[] parts = content.split(",");
                int value = Integer.parseInt(parts[0]);
                int count = Integer.parseInt(parts[1]);

                for (int i = 0; i < count; i++) {
                    result.add(value);
                }
            } else if (run.startsWith("BP[")) {
                // Parse BP run
                String content = run.substring(3, run.length() - 1);
                if (!content.isEmpty()) {
                    String[] values = content.split(",");
                    for (String v : values) {
                        result.add(Integer.parseInt(v));
                    }
                }
            }
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
    }

    private static void test1() {
        System.out.println("======== test 1: =========");
        Solution solution = new Solution();

        int[] input = {5, 5, 5, 5, 5, 5, 5, 5, 1, 2, 3};
        String[] encoded = solution.encode(input);
        System.out.println("encoded: " + Arrays.toString(encoded));
        // Expected: ["RLE[5,8]", "BP[1,2,3]"]

        int[] decoded = solution.decode(encoded);
        System.out.println("decoded: " + Arrays.toString(decoded));
        // Expected: [5, 5, 5, 5, 5, 5, 5, 5, 1, 2, 3]
    }

    private static void test2() {
        System.out.println("\n======== test 2: =========");
        Solution solution = new Solution();

        int[] input = {1, 1, 1};
        String[] encoded = solution.encode(input);
        System.out.println("encoded: " + Arrays.toString(encoded));
        // Expected: ["RLE[1,3]"]

        int[] decoded = solution.decode(encoded);
        System.out.println("decoded: " + Arrays.toString(decoded));
        // Expected: [1, 1, 1]
    }

    private static void test3() {
        System.out.println("\n======== test 3: =========");
        Solution solution = new Solution();

        int[] input = {1, 1, 1, 1, 2, 3, 4, 5};
        String[] encoded = solution.encode(input);
        System.out.println("encoded: " + Arrays.toString(encoded));
        // Expected: ["BP[1,1,1,1,2,3,4,5]"]

        int[] decoded = solution.decode(encoded);
        System.out.println("decoded: " + Arrays.toString(decoded));
        // Expected: [1, 1, 1, 1, 2, 3, 4, 5]
    }

    private static void test4() {
        System.out.println("\n======== test 4: =========");
        Solution solution = new Solution();

        int[] input = {1, 1, 1, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13};
        String[] encoded = solution.encode(input);
        System.out.println("encoded: " + Arrays.toString(encoded));
        // Expected: ["BP[1,1,1,1,2,3,4,5]", "BP[6,7,8,9,10,11,12,13]"]

        int[] decoded = solution.decode(encoded);
        System.out.println("decoded: " + Arrays.toString(decoded));
        // Expected: [1, 1, 1, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13]
    }

    private static void test5() {
        System.out.println("\n======== test 5: =========");
        Solution solution = new Solution();

        int[] input = {0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 10, 11};
        String[] encoded = solution.encode(input);
        System.out.println("encoded: " + Arrays.toString(encoded));
        // Expected: ["RLE[0,8]", "BP[1,2,3,4,5,6,7,8]", "RLE[9,10]", "BP[10,11]"]

        int[] decoded = solution.decode(encoded);
        System.out.println("decoded: " + Arrays.toString(decoded));
        // Expected: [0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 9, 9, 9, 9, 9,
        // 9, 9, 9, 9, 10, 11]
    }

    private static void test6() {
        System.out.println("\n======== test 6: =========");
        Solution solution = new Solution();

        int[] input = {0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 9, 9};
        String[] encoded = solution.encode(input);
        System.out.println("encoded: " + Arrays.toString(encoded));
        // Expected: ["RLE[0,8]", "BP[1,2,3,4,5,6,7,8]", "RLE[9,3]"]

        int[] decoded = solution.decode(encoded);
        System.out.println("decoded: " + Arrays.toString(decoded));
        // Expected: [0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 9, 9]
    }
}
