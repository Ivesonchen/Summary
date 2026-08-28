import java.util.*;
import java.math.*;

class Solution {
    public String pascalTriangleEncryption(int[] numbers) {
        LinkedList<Integer> queue = new LinkedList<>();
        for (int digit : numbers) {
            queue.add(digit);
        }

        int length = queue.size();
        for(int i = length - 1; i > 1; i--) {
            for(int j = 0; j < i; j++) {
                queue.add((queue.poll() + queue.peek()) % 10);
                if(j == i - 1) {
                    queue.poll();
                }
            }
        }
        
        StringBuilder sb = new StringBuilder();
        while(!queue.isEmpty()) {
            sb.append(queue.poll());
        }
        return sb.toString();
     }
}
