import java.util.*;

class Solution {
    public int maxProtectedPopulation(int[] population, String unit) {
        // collect 0-based positions of all security units
        List<Integer> pos = new ArrayList<>();
        for (int i = 0; i < unit.length(); i++) {
            if (unit.charAt(i) == '1') {
                pos.add(i);
            }
        }

        int k = pos.size();
        if (k == 0) {
            return 0;
        }

        int stay = population[pos.get(0)];
        int move = pos.get(0) > 0 ? population[pos.get(0) - 1] : Integer.MIN_VALUE / 2;

        for (int j = 1; j < k; j++) {
            int cur = pos.get(j);
            int prev = pos.get(j - 1);

            int newStay = Math.max(stay, move) + population[cur];
            int newMove;

            if (cur == 0) {
                newMove = Integer.MIN_VALUE / 2;
            } else if (cur == prev + 1) {
                // if previous unit stayed at cur-1, shifting cur there covers no new city
                newMove = Math.max(stay, move + population[cur - 1]);
            } else {
                newMove = Math.max(stay, move) + population[cur - 1];
            }

            stay = newStay;
            move = newMove;
        }

        return Math.max(stay, move);
    }
}
