import java.util.*;
import java.math.*;

class Solution {
    List<Integer> track = new ArrayList<>();
    boolean[] used = new boolean[4];
    Set<String> valid = new HashSet<>();
    int[] nums;

    public int validTime(int a, int b, int c, int d) {
        nums = new int[]{a, b, c, d};
        dfs(nums);
        return valid.size();
    }

    public void dfs(int[] nums) {
        if(track.size() == 4) {
            int hours = track.get(0) * 10 + track.get(1);
            int minus = track.get(2) * 10 + track.get(3);
            if(hours <= 23 && hours >= 0 && minus >= 0 && minus <=59) {
                String formattedTime = String.format("%02d:%02d", hours, minus);
                valid.add(formattedTime);
            }
            return;
        }
        
        for(int i = 0; i < nums.length; i++) {
            if(used[i]) {
                continue;
            }
                
            track.add(nums[i]);
            used[i] = true;
            dfs(nums);
            used[i] = false;
            track.remove(track.size() - 1);
        }
    }
}
