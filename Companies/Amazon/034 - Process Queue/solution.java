import java.util.*;
import java.math.*;

class Solution {
    public int[] processQueue(int[] wait) {
        List<Integer> result = new ArrayList<>();
        Queue<Integer> queue = new LinkedList<>();
        
        for (int time : wait) {
            queue.offer(time);
        }
        
        int currentTime = 0;

        while(!queue.isEmpty()) {
            queue.poll();
            Iterator<Integer> it = queue.iterator();
            while (it.hasNext()) {
                // Task should already been dropped if its wait time is bigger than current time
                if (it.next() <= currentTime) {
                    it.remove();
                }
            }
            result.add(queue.size());
            currentTime++;
        }

        int[] resultArray = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            resultArray[i] = result.get(i);
        }
        return resultArray;
     }
}
