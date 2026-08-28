import java.util.*;

public class Solution {
    public Map<String, List<String>> groupByThread(List<String> logs) {
        Map<String, List<String>> result = new HashMap<>();

        for (String log : logs) {
            String[] parts = log.split(":", 4);
            String threadId = parts[1];

            if (!result.containsKey(threadId)) {
                result.put(threadId, new ArrayList<>());
            }
            result.get(threadId).add(log);
        }

        // Sort each thread's logs by timestamp
        for (String threadId : result.keySet()) {
            List<String> entries = result.get(threadId);
            entries.sort((a, b) -> {
                int timestampA = Integer.parseInt(a.split(":", 4)[2]);
                int timestampB = Integer.parseInt(b.split(":", 4)[2]);
                return timestampA - timestampB;
            });
        }

        return result;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");
        Solution solution = new Solution();
        List<String> logs = List.of("p1:t1:10:Task started", "p1:t2:5:Query DB", "p2:t1:2:Initialization",
                "p1:t1:15:Task finished");
        Map<String, List<String>> result = solution.groupByThread(logs);
        printResult(result);
        // Expected:
        // {
        //   "t1": [
        //     "p2:t1:2:Initialization",
        //     "p1:t1:10:Task started",
        //     "p1:t1:15:Task finished"
        //   ],
        //   "t2": [
        //     "p1:t2:5:Query DB"
        //   ]
        // }
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");
        Solution solution = new Solution();
        List<String> logs = List.of("p1:t1:3:Connect", "p1:t1:1:Boot");
        Map<String, List<String>> result = solution.groupByThread(logs);
        printResult(result);
        // Expected:
        // {
        //   "t1": [
        //     "p1:t1:1:Boot",
        //     "p1:t1:3:Connect"
        //   ]
        // }
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");
        Solution solution = new Solution();
        List<String> logs = List.of("p3:t3:100:Cleanup done", "p1:t1:20:Auth check", "p2:t2:45:Cache miss",
                "p3:t1:5:Session start", "p2:t3:70:Retry attempt", "p1:t2:30:DB write", "p1:t1:10:Request received",
                "p2:t2:60:Cache hit", "p3:t3:80:Shutdown initiated");
        Map<String, List<String>> result = solution.groupByThread(logs);
        printResult(result);
        // Expected:
        // {
        //   "t1": [
        //     "p3:t1:5:Session start",
        //     "p1:t1:10:Request received",
        //     "p1:t1:20:Auth check"
        //   ],
        //   "t2": [
        //     "p1:t2:30:DB write",
        //     "p2:t2:45:Cache miss",
        //     "p2:t2:60:Cache hit"
        //   ],
        //   "t3": [
        //     "p2:t3:70:Retry attempt",
        //     "p3:t3:80:Shutdown initiated",
        //     "p3:t3:100:Cleanup done"
        //   ]
        // }
    }

    private static void test4() {
        System.out.println("===== Test 4 =====");
        Solution solution = new Solution();
        List<String> logs = List.of("p1:t1:10:ERROR: null pointer", "p1:t1:5:INFO: started: ok",
                "p2:t2:8:WARN: timeout: retry:3");
        Map<String, List<String>> result = solution.groupByThread(logs);
        printResult(result);
        // Expected:
        // {
        //   "t1": [
        //     "p1:t1:5:INFO: started: ok",
        //     "p1:t1:10:ERROR: null pointer"
        //   ],
        //   "t2": [
        //     "p2:t2:8:WARN: timeout: retry:3"
        //   ]
        // }
    }

    private static void printResult(Map<String, List<String>> result) {
        List<String> threadIds = new ArrayList<>(result.keySet());
        Collections.sort(threadIds);
        for (String threadId : threadIds) {
            System.out.println(threadId + ": " + result.get(threadId));
        }
    }
}
