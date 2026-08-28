import java.util.*;

class Solution {
    public List<List<String>> buildTransitionGraph(List<List<String>> logs) {
        Map<String, List<String[]>> byUser = new HashMap<>();

        for (List<String> entry : logs) {
            String user = entry.get(1);
            if (!byUser.containsKey(user)) {
                byUser.put(user, new ArrayList<>());
            }
            byUser.get(user).add(new String[]{entry.get(0), entry.get(2)});
        }

        Map<String, Map<String, Integer>> counts = new HashMap<>();

        // For each user, sort by timestamp and record consecutive transitions.
        for (List<String[]> userLogs : byUser.values()) {
            userLogs.sort((a, b) -> Long.compare(Long.parseLong(a[0]), Long.parseLong(b[0])));
            String prev = "START";
            for (String[] logEntry : userLogs) {
                String resource = logEntry[1];
                addTransition(counts, prev, resource);
                prev = resource;
            }
            addTransition(counts, prev, "END");
        }

        // Build output rows sorted by source, then by target.
        List<List<String>> result = new ArrayList<>();
        List<String> sources = new ArrayList<>(counts.keySet());
        Collections.sort(sources);
        for (String source : sources) {
            Map<String, Integer> targets = counts.get(source);
            int total = 0;
            for (int cnt : targets.values()) {
                total = total + cnt;
            }
            List<String> targetList = new ArrayList<>(targets.keySet());
            Collections.sort(targetList);
            for (String target : targetList) {
                double prob = (double) targets.get(target) / total;
                result.add(Arrays.asList(source, target, String.format("%.2f", prob)));
            }
        }

        return result;
    }

    private void addTransition(Map<String, Map<String, Integer>> counts, String from, String to) {
        if (!counts.containsKey(from)) {
            counts.put(from, new HashMap<>());
        }
        Map<String, Integer> targets = counts.get(from);
        targets.put(to, targets.getOrDefault(to, 0) + 1);
    }
}
