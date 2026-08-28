import java.util.*;
import java.math.*;

class HeapEntry {
    int time;
    String serverId;
    Map<String, Object> event;

    HeapEntry(int time, String serverId, Map<String, Object> event) {
        this.time = time;
        this.serverId = serverId;
        this.event = event;
    }
}

public class Solution {
    public List<String> mergeLogs(Map<String, List<Map<String, Object>>> logs) {
        List<String> result = new ArrayList<>();
        PriorityQueue<HeapEntry> heap = new PriorityQueue<>(new Comparator<HeapEntry>() {
            @Override
            public int compare(HeapEntry a, HeapEntry b) {
                return Integer.compare(a.time, b.time);
            }
        });
        Map<String, Integer> serverIndices = new HashMap<>();

        // Initialize heap with first event from each server
        for (Map.Entry<String, List<Map<String, Object>>> entry : logs.entrySet()) {
            String serverId = entry.getKey();
            List<Map<String, Object>> events = entry.getValue();
            serverIndices.put(serverId, 0);

            if (!events.isEmpty()) {
                Map<String, Object> event = events.get(0);
                int time = (Integer) event.get("time");
                heap.offer(new HeapEntry(time, serverId, event));
            }
        }

        // K-way merge
        while (!heap.isEmpty()) {
            HeapEntry entry = heap.poll();
            result.add(formatEvent(entry.time, entry.serverId, entry.event));

            int currentIdx = serverIndices.get(entry.serverId);
            int nextIdx = currentIdx + 1;
            serverIndices.put(entry.serverId, nextIdx);

            List<Map<String, Object>> serverEvents = logs.get(entry.serverId);
            if (nextIdx < serverEvents.size()) {
                Map<String, Object> nextEvent = serverEvents.get(nextIdx);
                int nextTime = (Integer) nextEvent.get("time");
                heap.offer(new HeapEntry(nextTime, entry.serverId, nextEvent));
            }
        }

        return result;
    }

    private String formatEvent(int time, String serverId, Map<String, Object> event) {
        String type = (String) event.get("type");
        String target = (String) event.get("target");

        if (target != null) {
            return time + ": " + serverId + " " + type + " " + target;
        } else {
            return time + ": " + serverId + " " + type;
        }
    }

    private static Map<String, Object> createEvent(int time, String type, String target) {
        Map<String, Object> event = new HashMap<>();
        event.put("time", time);
        event.put("type", type);
        if (target != null) {
            event.put("target", target);
        }
        return event;
    }

    private static Map<String, Object> createEvent(int time, String type) {
        return createEvent(time, type, null);
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        Map<String, List<Map<String, Object>>> logs;
        List<String> res;

        System.out.println("===== Testcase 1 =====");
        logs = new HashMap<>();
        logs.put("server0", Arrays.asList(createEvent(100, "send", "server1"), createEvent(400, "receive", "server1")));
        logs.put("server1", Arrays.asList(createEvent(200, "receive", "server0"), createEvent(300, "send", "server0")));
        res = solution.mergeLogs(logs);
        System.out.println(res);
        // Expected: ["100: server0 send server1", "200: server1 receive server0",
        //            "300: server1 send server0", "400: server0 receive server1"]

        System.out.println("\n===== Testcase 2 =====");
        logs = new HashMap<>();
        logs.put("server0", Arrays.asList(createEvent(10, "idle"), createEvent(50, "send", "server1")));
        logs.put("server1", Arrays.asList(createEvent(30, "idle"), createEvent(60, "receive", "server0")));
        res = solution.mergeLogs(logs);
        System.out.println(res);
        // Expected: ["10: server0 idle", "30: server1 idle",
        //            "50: server0 send server1", "60: server1 receive server0"]

        System.out.println("\n===== Testcase 3 =====");
        logs = new HashMap<>();
        logs.put("server0", Arrays.asList(createEvent(100, "send", "server1"), createEvent(400, "send", "server2")));
        logs.put("server1",
                Arrays.asList(createEvent(200, "receive", "server0"), createEvent(300, "forward", "server2")));
        logs.put("server2",
                Arrays.asList(createEvent(350, "receive", "server1"), createEvent(500, "receive", "server0")));
        res = solution.mergeLogs(logs);
        System.out.println(res);
        // Expected: ["100: server0 send server1", "200: server1 receive server0",
        //            "300: server1 forward server2", "350: server2 receive server1",
        //            "400: server0 send server2", "500: server2 receive server0"]

        System.out.println("\n===== Testcase 4 =====");
        logs = new HashMap<>();
        logs.put("server0", Arrays.asList(createEvent(10, "idle"), createEvent(20, "idle"), createEvent(30, "idle")));
        res = solution.mergeLogs(logs);
        System.out.println(res);
        // Expected: ["10: server0 idle", "20: server0 idle", "30: server0 idle"]

        System.out.println("\n===== Testcase 5 =====");
        logs = new HashMap<>();
        res = solution.mergeLogs(logs);
        System.out.println(res);
        // Expected: []

        System.out.println("\n===== Testcase 6 =====");
        logs = new HashMap<>();
        logs.put("server0", Arrays.asList(createEvent(100, "send", "server1")));
        logs.put("server1", new ArrayList<>());
        res = solution.mergeLogs(logs);
        System.out.println(res);
        // Expected: ["100: server0 send server1"]

        System.out.println("\n===== Testcase 7 =====");
        logs = new HashMap<>();
        logs.put("server0", Arrays.asList(createEvent(100, "start"), createEvent(500, "end")));
        logs.put("server1", Arrays.asList(createEvent(200, "start"), createEvent(600, "end")));
        logs.put("server2", Arrays.asList(createEvent(300, "start"), createEvent(700, "end")));
        logs.put("server3", Arrays.asList(createEvent(400, "start"), createEvent(800, "end")));
        res = solution.mergeLogs(logs);
        System.out.println(res);
        // Expected: ["100: server0 start", "200: server1 start", "300: server2 start",
        //            "400: server3 start", "500: server0 end", "600: server1 end",
        //            "700: server2 end", "800: server3 end"]
    }
}
