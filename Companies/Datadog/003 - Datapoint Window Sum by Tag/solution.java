import java.util.*;

class DataPoint {
    List<String> tags;
    int timestamp;
    int value;

    DataPoint(List<String> tags, int timestamp, int value) {
        this.tags = tags;
        this.timestamp = timestamp;
        this.value = value;
    }
}

public class Solution {
    public List<Integer> datepointWindowSumByTag(List<DataPoint> datapoints, String tag, int k) {
        List<DataPoint> filtered = new ArrayList<>();
        for (DataPoint point : datapoints) {
            if (point.tags.contains(tag)) {
                filtered.add(point);
            }
        }

        if (filtered.size() < k) {
            return new ArrayList<>();
        }

        filtered.sort(Comparator.comparingInt(p -> p.timestamp));

        List<Integer> values = new ArrayList<>();
        for (DataPoint point : filtered) {
            values.add(point.value);
        }

        List<Integer> result = new ArrayList<>();
        int windowSum = 0;

        for (int i = 0; i < k; i++) {
            windowSum += values.get(i);
        }
        result.add(windowSum);

        for (int i = k; i < values.size(); i++) {
            windowSum -= values.get(i - k);
            windowSum += values.get(i);
            result.add(windowSum);
        }

        return result;
    }

    public static void test1() {
        List<DataPoint> datapoints = List.of(
            new DataPoint(List.of("env:dev"), 1, 10),
            new DataPoint(List.of("env:prod"), 2, 20),
            new DataPoint(List.of("env:dev"), 3, 30),
            new DataPoint(List.of("env:dev"), 4, 40)
        );

        List<Integer> res =
            new Solution().datepointWindowSumByTag(datapoints, "env:dev", 2);

        System.out.println("=== Test1 ===");
        System.out.println(res + "\n");
        // Expected: [40, 70]
    }

    public static void test2() {
        List<DataPoint> datapoints = List.of(
            new DataPoint(List.of("a"), 5, 3),
            new DataPoint(List.of("a"), 1, 7)
        );

        List<Integer> res =
            new Solution().datepointWindowSumByTag(datapoints, "a", 2);

        System.out.println("=== Test2 ===");
        System.out.println(res + "\n");
        // Expected: [10]
    }

    public static void test3() {
        List<DataPoint> datapoints = List.of(
            new DataPoint(List.of("x"), 1, 5),
            new DataPoint(List.of("y"), 2, 6)
        );

        List<Integer> res =
            new Solution().datepointWindowSumByTag(datapoints, "z", 1);

        System.out.println("=== Test3 ===");
        System.out.println(res + "\n");
        // Expected: []
    }

    public static void test4() {
        List<DataPoint> datapoints = List.of(
            new DataPoint(List.of("t"), 2, 4),
            new DataPoint(List.of("t"), 2, 6),
            new DataPoint(List.of("t"), 1, 5)
        );

        List<Integer> res =
            new Solution().datepointWindowSumByTag(datapoints, "t", 2);

        System.out.println("=== Test4 ===");
        System.out.println(res + "\n");
        // Expected: [9, 10]
    }

    public static void test5() {
        List<DataPoint> datapoints = List.of(
            new DataPoint(List.of("env:dev", "service:a"), 1, 5),
            new DataPoint(List.of("env:prod", "service:a"), 2, 10),
            new DataPoint(List.of("env:dev", "service:b"), 3, 15),
            new DataPoint(List.of("env:dev", "service:a"), 4, 20)
        );

        List<Integer> res =
            new Solution().datepointWindowSumByTag(datapoints, "env:dev", 2);

        System.out.println("=== Test5 ===");
        System.out.println(res + "\n");
        // Expected: [20, 35]
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
    }
}
