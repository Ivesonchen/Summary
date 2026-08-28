import java.util.*;

/**
 * External API that checks if a version supports a specific feature.
 * You should NOT directly access the `minSupportedVersion`.
 */
class VersionChecker {
    private final String minSupportedVersion;
    private int callCount;

    public VersionChecker(String minSupportedVersion) {
        this.minSupportedVersion = minSupportedVersion;
        this.callCount = 0;
    }

    public boolean isSupported(String version) {
        this.callCount++;
        return compareVersions(version, minSupportedVersion) >= 0;
    }

    public int getCallCount() {
        return this.callCount;
    }

    private int compareVersions(String v1, String v2) {
        String[] parts1 = v1.split("\\.");
        String[] parts2 = v2.split("\\.");

        for (int i = 0; i < 3; i++) {
            int num1 = Integer.parseInt(parts1[i]);
            int num2 = Integer.parseInt(parts2[i]);
            if (num1 != num2) {
                return Integer.compare(num1, num2);
            }
        }
        return 0;
    }
}

class Solution {
    private final VersionChecker checker;

    public Solution(VersionChecker checker) {
        this.checker = checker;
    }

    public String findEarliestSupported(List<String> versions) {
        int left = 0;
        int right = versions.size() - 1;
        int result = right;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (checker.isSupported(versions.get(mid))) {
                result = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return versions.get(result);
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");
        List<String> versions = Arrays.asList("101.1.2", "101.1.3", "101.2.1", "102.0.1", "103.3.2", "103.3.3");
        VersionChecker checker = new VersionChecker("103.3.2");
        Solution solution = new Solution(checker);
        String result = solution.findEarliestSupported(versions);
        System.out.println(result); // Expected: 103.3.2
        System.out.println("Total calls: " + checker.getCallCount());
    }

    private static void test2() {
        System.out.println("\n===== Test 2 =====");
        List<String> versions = Arrays.asList("1.0.0", "1.0.1", "1.1.0", "2.0.0");
        VersionChecker checker = new VersionChecker("1.1.0");
        Solution solution = new Solution(checker);
        String result = solution.findEarliestSupported(versions);
        System.out.println(result); // Expected: 1.1.0
        System.out.println("Total calls: " + checker.getCallCount());
    }

    private static void test3() {
        System.out.println("\n===== Test 3 =====");
        List<String> versions = Arrays.asList("3.1.5", "12.0.3", "15.8.22", "30.6.108", "45.2.7", "67.15.0", "89.3.45",
                "100.20.5", "150.0.99", "200.10.15");
        VersionChecker checker = new VersionChecker("67.15.0");
        Solution solution = new Solution(checker);
        String result = solution.findEarliestSupported(versions);
        System.out.println(result); // Expected: 67.15.0
        System.out.println("Total calls: " + checker.getCallCount());
    }

    private static void test4() {
        System.out.println("\n===== Test 4 =====");
        List<String> versions = Arrays.asList("0.0.1", "0.0.2", "0.1.0", "1.0.0");
        VersionChecker checker = new VersionChecker("0.0.1");
        Solution solution = new Solution(checker);
        String result = solution.findEarliestSupported(versions);
        System.out.println(result); // Expected: 0.0.1
        System.out.println("Total calls: " + checker.getCallCount());
    }

    private static void test5() {
        System.out.println("\n===== Test 5 =====");
        List<String> versions = Arrays.asList("10.0.0", "20.0.0", "30.0.0", "40.0.0", "50.0.0");
        VersionChecker checker = new VersionChecker("50.0.0");
        Solution solution = new Solution(checker);
        String result = solution.findEarliestSupported(versions);
        System.out.println(result); // Expected: 50.0.0
        System.out.println("Total calls: " + checker.getCallCount());
    }
}
