import java.util.*;
import java.math.*;

/**
* External API that checks if a version supports a specific feature.
* You should NOT directly access the `badNodes`.
*/
class TestServer {
    private final boolean[] badNodes;
    private int callCount;

    public TestServer(int n, List<Integer> badList) {
        this.badNodes = new boolean[n];
        for (Integer idx : badList) {
            this.badNodes[idx] = true;
        }
        this.callCount = 0;
    }

    public boolean test(List<Integer> nodes) {
        if (nodes.size() < 2) {
            throw new IllegalArgumentException("Each batch must contain at least two nodes.");
        }
        this.callCount += 1;
        for (Integer idx : nodes) {
            if (this.badNodes[idx]) {
                return false;
            }
        }
        return true;
    }

    public int getCallCount() {
        return this.callCount;
    }
}

public class Solution {
    private final TestServer server;

    public Solution(TestServer server) {
        this.server = server;
    }

    public List<Integer> findBadNodes(int n) {
        int[] goodPair = findGoodPair(n);
        int goodCtrl = goodPair[0];

        int[] candidates = new int[n - 1];
        int writeIdx = 0;
        for (int node = 0; node < n; node += 1) {
            if (node != goodCtrl) {
                candidates[writeIdx] = node;
                writeIdx += 1;
            }
        }

        List<Integer> badNodes = new ArrayList<>();
        searchBad(candidates, 0, candidates.length, goodCtrl, badNodes);
        
        return badNodes;
    }

    private int[] findGoodPair(int n) {
        List<Integer> batch = new ArrayList<>();
        for (int i = 0; i < n; i += 1) {
            for (int j = i + 1; j < n; j += 1) {
                batch.clear();
                batch.add(i);
                batch.add(j);
                boolean bothGood = this.server.test(batch);
                if (bothGood) {
                    return new int[] {i, j};
                }
            }
        }
        throw new IllegalStateException("No good pair found.");
    }

    private void searchBad(int[] nodes, int start, int end, int goodCtrl, List<Integer> badNodes) {
        if (start >= end) {
            return;
        }

        List<Integer> batch = new ArrayList<>();
        batch.add(goodCtrl);
        for (int idx = start; idx < end; idx += 1) {
            batch.add(nodes[idx]);
        }

        boolean allGood = this.server.test(batch);
        if (allGood) {
            return;
        }

        if (end - start == 1) {
            badNodes.add(nodes[start]);
            return;
        }

        int mid = start + (end - start) / 2;
        searchBad(nodes, start, mid, goodCtrl, badNodes);
        searchBad(nodes, mid, end, goodCtrl, badNodes);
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
        TestServer server = new TestServer(4, Arrays.asList(1, 3));
        Solution solution = new Solution(server);
        System.out.println(solution.findBadNodes(4)); // Expected: [1, 3]
        System.out.println("Total calls: " + server.getCallCount());
    }

    private static void test2() {
        System.out.println("\n===== Test 2 =====");
        TestServer server = new TestServer(5, Arrays.asList(2));
        Solution solution = new Solution(server);
        System.out.println(solution.findBadNodes(5)); // Expected: [2]
        System.out.println("Total calls: " + server.getCallCount());
    }

    private static void test3() {
        System.out.println("\n===== Test 3 =====");
        TestServer server = new TestServer(2, Collections.emptyList());
        Solution solution = new Solution(server);
        System.out.println(solution.findBadNodes(2)); // Expected: []
        System.out.println("Total calls: " + server.getCallCount());
    }

    private static void test4() {
        System.out.println("\n===== Test 4 =====");
        TestServer server = new TestServer(20, Arrays.asList(2, 5, 6, 11, 17));
        Solution solution = new Solution(server);
        System.out.println(solution.findBadNodes(20)); // Expected: [2, 5, 6, 11, 17]
        System.out.println("Total calls: " + server.getCallCount());
    }

    private static void test5() {
        System.out.println("\n===== Test 5 =====");
        TestServer server = new TestServer(51, Arrays.asList(0, 7, 25, 35, 49));
        Solution solution = new Solution(server);
        System.out.println(solution.findBadNodes(51)); // Expected: [0, 7, 25, 35, 49]
        System.out.println("Total calls: " + server.getCallCount());
    }
}
