import java.util.*;
import java.math.*;

class Solution {
    public List<String> tailN(String[] lines, int n) {
        Queue<String> queue = new LinkedList<>();

        // Add lines to the queue, maintaining size n
        for (String line : lines) {
            if (queue.size() == n) {
                queue.poll(); // Remove the oldest line when the queue is full
            }
            queue.offer(line); // Add the current line
        }

        return new ArrayList<>(queue);
    }
}
