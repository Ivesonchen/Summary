import java.util.*;
import java.math.*;

class Solution {
    public boolean isPossibleShuffle(List<String> allSongs, List<String> playlist) {
        if (playlist.isEmpty())
            return true;

        Set<String> set = new HashSet<>();

        for (String song : playlist) {
            if (set.contains(song)) {
                return false;
            }

            set.add(song);

            // If we've completed a full permutation, reset for next one
            if (set.size() == allSongs.size()) {
                set.clear();
            }
        }

        return true;
    }
}
