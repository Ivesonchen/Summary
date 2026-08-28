import java.util.*;

public class UserTracker {
    private Map<String, Integer> freqMap;
    private Queue<String> queue;

    public UserTracker() {
        freqMap = new HashMap<>();
        queue = new LinkedList<>();
    }

    public void userLogin(String username) {
        freqMap.put(username, freqMap.getOrDefault(username, 0) + 1);
        queue.offer(username);
    }

    public String getOldestOneTimeVisitingUser() {
        while (!queue.isEmpty()) {
            String current = queue.peek();
            if (freqMap.get(current) == 1) {
                return current;
            }
            queue.poll();
        }
        return "";
    }
}
