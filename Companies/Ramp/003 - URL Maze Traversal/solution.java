import java.util.*;

class Response {
    int statusCode;
    List<String> next;
    String message;

    Response(int statusCode, List<String> next, String message) {
        this.statusCode = statusCode;
        this.next = next == null ? new ArrayList<>() : next;
        this.message = message;
    }
}

class MockUrlApi {
    private Map<String, List<Response>> graph;
    private Map<String, Integer> attemptCount;

    MockUrlApi(Map<String, List<Response>> graph) {
        this.graph = graph;
        this.attemptCount = new HashMap<>();
    }

    public Response request(String url, Map<String, String> headers) {
        if (!graph.containsKey(url)) {
            return new Response(404, null, null);
        }

        List<Response> responses = graph.get(url);
        int idx = attemptCount.getOrDefault(url, 0);
        int safeIdx = Math.min(idx, responses.size() - 1);
        attemptCount.put(url, idx + 1);

        return responses.get(safeIdx);
    }
}

class Solution {
    private MockUrlApi api;

    Solution(MockUrlApi api) {
        this.api = api;
    }

    public String findExit(int maxRetries) {
        Map<String, String> headers = new HashMap<>();
        Set<String> completed = new HashSet<>();
        Queue<String> queue = new ArrayDeque<>();
        queue.offer("/");

        while (!queue.isEmpty()) {
            String url = queue.poll();
            if (completed.contains(url)) {
                continue;
            }

            Response response = requestWithRetry(url, headers, maxRetries);
            completed.add(url);

            if (response.statusCode != 200) {
                continue;
            }

            if ("Congrats".equals(response.message)) {
                return url;
            }

            for (String nextUrl : response.next) {
                if (!completed.contains(nextUrl)) {
                    queue.offer(nextUrl);
                }
            }
        }

        return "";
    }

    private Response requestWithRetry(String url, Map<String, String> headers, int maxRetries) {
        Response response = api.request(url, headers);
        int retries = 0;

        while ((response.statusCode == 503 || response.statusCode == 504) && retries < maxRetries) {
            response = api.request(url, headers);
            retries = retries + 1;
        }

        return response;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
        test7();
        test8();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");
        Map<String, List<Response>> graph = new HashMap<>();
        graph.put("/", listOf(success(Arrays.asList("/a", "/b", "/c"))));
        graph.put("/a", Arrays.asList(
            transient503(),
            transient503(),
            success(Arrays.asList("/d"))
        ));
        graph.put("/c", listOf(success(Arrays.asList("/a"))));
        graph.put("/d", listOf(exit()));

        MockUrlApi api = new MockUrlApi(graph);
        Solution sol = new Solution(api);
        System.out.println(sol.findExit(2)); // Expected: "/d"
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");
        Map<String, List<Response>> graph = new HashMap<>();
        graph.put("/", listOf(success(Arrays.asList("/end"))));
        graph.put("/end", listOf(exit()));

        MockUrlApi api = new MockUrlApi(graph);
        Solution sol = new Solution(api);
        System.out.println(sol.findExit(0)); // Expected: "/end"
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");
        Map<String, List<Response>> graph = new HashMap<>();
        graph.put("/", listOf(success(Arrays.asList("/a", "/b"))));
        graph.put("/a", listOf(success(Arrays.asList("/a1", "/a2"))));
        graph.put("/b", listOf(success(Arrays.asList("/b1"))));
        graph.put("/a1", listOf(success(new ArrayList<>())));
        graph.put("/a2", listOf(success(new ArrayList<>())));
        graph.put("/b1", listOf(exit()));
        
        MockUrlApi api = new MockUrlApi(graph);
        Solution sol = new Solution(api);
        System.out.println(sol.findExit(1)); // Expected: "/b1"
    }

    private static void test4() {
        System.out.println("===== Test 4 =====");
        Map<String, List<Response>> graph = new HashMap<>();
        graph.put("/", listOf(success(Arrays.asList("/x", "/y"))));
        graph.put("/x", listOf(success(Arrays.asList("/y", "/z"))));
        graph.put("/y", listOf(success(Arrays.asList("/x", "/"))));
        graph.put("/z", listOf(exit()));

        MockUrlApi api = new MockUrlApi(graph);
        Solution sol = new Solution(api);
        System.out.println(sol.findExit(0)); // Expected: "/z"
    }

    private static void test5() {
        System.out.println("===== Test 5 =====");
        Map<String, List<Response>> graph = new HashMap<>();
        graph.put("/", listOf(success(Arrays.asList("/dead", "/alive"))));
        graph.put("/dead", Arrays.asList(transient504(), transient504(), transient504()));
        graph.put("/alive", listOf(exit()));

        MockUrlApi api = new MockUrlApi(graph);
        Solution sol = new Solution(api);
        System.out.println(sol.findExit(2)); // Expected: "/alive"
    }

    private static void test6() {
        // 404 URLs interleaved with valid ones
        System.out.println("===== Test 6 =====");
        Map<String, List<Response>> graph = new HashMap<>();
        graph.put("/", listOf(success(Arrays.asList("/missing1", "/real", "/missing2"))));
        graph.put("/real", listOf(exit()));

        MockUrlApi api = new MockUrlApi(graph);
        Solution sol = new Solution(api);
        System.out.println(sol.findExit(0)); // Expected: "/real"
    }

    private static void test7() {
        System.out.println("===== Test 7 =====");
        Map<String, List<Response>> graph = new HashMap<>();
        graph.put("/", listOf(success(Arrays.asList("/flaky", "/stable"))));
        graph.put("/flaky", Arrays.asList(transient503(), success(Arrays.asList("/never"))));
        graph.put("/stable", listOf(exit()));
        graph.put("/never", listOf(exit()));
        
        MockUrlApi api = new MockUrlApi(graph);
        Solution sol = new Solution(api);
        System.out.println(sol.findExit(0)); // Expected: "/stable"
    }

    private static void test8() {
        System.out.println("===== Test 8 =====");
        Map<String, List<Response>> graph = new HashMap<>();
        graph.put("/", listOf(exit()));

        MockUrlApi api = new MockUrlApi(graph);
        Solution sol = new Solution(api);
        System.out.println(sol.findExit(3)); // Expected: "/"
    }

    private static Response success(List<String> next) {
        return new Response(200, next, null);
    } 

    private static Response exit() {
        return new Response(200, null, "Congrats");
    }

    private static Response transient503() {
        return new Response(503, null, null);
    }

    private static Response transient504() {
        return new Response(504, null, null);
    }

    private static List<Response> listOf(Response r) {
        return new ArrayList<>(Collections.singletonList(r));
    }
}
