import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> atm_queue(List<Integer> amounts, int k) {
        List<int[]> people = new ArrayList<>();

        for (int idx = 0; idx < amounts.size(); idx++) {
            int amount = amounts.get(idx);
            int turns = (amount + k - 1) / k;
            people.add(new int[]{turns, idx + 1});
        }

        people.sort((a, b) -> Integer.compare(a[0], b[0]));

        List<Integer> result = new ArrayList<>();
        for (int[] person : people) {
            result.add(person[1]);
        }

        return result;
    }
}
