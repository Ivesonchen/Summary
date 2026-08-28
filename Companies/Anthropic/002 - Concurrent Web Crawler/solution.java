import java.util.*;
import java.util.concurrent.*;
import java.math.*;

/*
 * Provided Html Parser implementation. You should NOT modify it.
 */
class HtmlParser {
    private final Map<String, List<String>> graph;

    HtmlParser(String[] urls, int[][] edges) {
        graph = new ConcurrentHashMap<>();
        for (String u : urls) {
            graph.put(u, new ArrayList<>());
        }
        for (int[] edge : edges) {
            int from = edge[0];
            int to = edge[1];
            graph.get(urls[from]).add(urls[to]);
        }
    }

    public List<String> getUrls(String url) {
        try {
            Thread.sleep(10); // Simulate network latency
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        List<String> links = graph.get(url);
        if (links == null) {
            return Collections.emptyList();
        }
        return links;
    }
}

public class Solution {
    public List<String> crawl(String startUrl, HtmlParser htmlParser) {
        String startHost = getHost(startUrl);
        Set<String> visited = ConcurrentHashMap.newKeySet();
        ExecutorService pool = Executors.newFixedThreadPool(Math.max(4, Runtime.getRuntime().availableProcessors()));
        Phaser phaser = new Phaser(1); // main thread registered

        String sanitizedStart = sanitize(startUrl);
        visited.add(sanitizedStart);
        submitTask(startUrl, htmlParser, startHost, visited, pool, phaser);

        // Wait for all crawl tasks to complete
        phaser.arriveAndAwaitAdvance();
        pool.shutdown();

        List<String> result = new ArrayList<>(visited);
        return result;
    }

    private void submitTask(String url, HtmlParser parser, String host, Set<String> visited, ExecutorService pool,
            Phaser phaser) {
        phaser.register();
        pool.submit(() -> {
            try {
                List<String> urls = parser.getUrls(url);
                for (String next : urls) {
                    String sanitized = sanitize(next);
                    String nextHost = getHost(sanitized);
                    if (!nextHost.equals(host)) {
                        continue;
                    }
                    // only schedule if not already visited
                    if (visited.add(sanitized)) {
                        submitTask(next, parser, host, visited, pool, phaser);
                    }
                }
            } finally {
                phaser.arriveAndDeregister();
            }
        });
    }

    private String getHost(String url) {
        // Remove scheme (http:// or https://)
        int start = url.indexOf("://");
        if (start == -1) {
            start = 0;
        } else {
            start = start + 3;
        }

        int end = url.indexOf('/', start);
        if (end == -1) {
            end = url.length();
        }

        return url.substring(start, end);
    }

    private String sanitize(String url) {
        int idx = url.indexOf('#');
        if (idx == -1) {
            return url;
        }

        return url.substring(0, idx);
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");

        String[] urls = {"http://example.com/page1", "http://example.com/page2", "http://example.com/page3#sectionA",
                "http://example.net/page4#"};
        int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {2, 0}};
        String startUrl = "http://example.com/page1";

        HtmlParser parser = new HtmlParser(urls, edges);
        Solution solution = new Solution();
        List<String> result = solution.crawl(startUrl, parser);
        System.out.println(result);
        // Expected: ["http://example.com/page1", "http://example.com/page2", "http://example.com/page3"]
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");

        String[] urls = {"http://news.yahoo.com/home", "http://news.google.com/top", "http://news.yahoo.com/news"};
        int[][] edges = {{1, 0},{0, 2}};
        String startUrl = "http://news.google.com/top";

        HtmlParser parser = new HtmlParser(urls, edges);
        Solution solution = new Solution();
        List<String> result = solution.crawl(startUrl, parser);
        System.out.println(result);
        // Expected: ["http://news.google.com/top"]
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");

        String[] urls = {"http://site.com/a", "http://site.com/b#frag1", "http://site.com/b#frag2", 
        "http://site.com/c", "http://other.com/x", "http://site.com/d", "http://site.com/e#", 
        "http://site.com/f"};
        int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {2, 3}, {3, 4}, {3, 5}, {5, 0}, {5, 6}, {6, 7}, {7, 0}};
        String startUrl = "http://site.com/a";

        HtmlParser parser = new HtmlParser(urls, edges);
        Solution solution = new Solution();
        List<String> result = solution.crawl(startUrl, parser);
        System.out.println(result);
        // Expected: ["http://site.com/a", "http://site.com/b", "http://site.com/c",
        // "http://site.com/d", "http://site.com/e", "http://site.com/f"]
    }
}
