import java.util.*;

public class Solution {
  
  public int[] everyoneAvailable(int[][] intervals) {
    if (intervals == null || intervals.length == 0) {
      return new int[0];
    }

    int maxDay = 0;
    for (int[] interval : intervals) {
      maxDay = Math.max(maxDay, interval[2]);
    }

    int[] diff = new int[maxDay + 2]; // 1-based indexing up to maxDay + 1

    for (int[] interval : intervals) {
      int start = interval[1];
      int end = interval[2];
      diff[start]++;
      if (end + 1 <= maxDay) {
        diff[end + 1]--;
      }
    }

    List<Integer> freeDays = new ArrayList<>();
    int currentBusy = 0;
    for (int day = 1; day <= maxDay; day++) {
      currentBusy += diff[day];
      if (currentBusy == 0) {
        freeDays.add(day);
      }
    }

    int[] result = new int[freeDays.size()];
    for (int i = 0; i < freeDays.size(); i++) {
      result[i] = freeDays.get(i);
    }
    return result;
  }
}
