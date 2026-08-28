import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> commitOffset(List<Integer> offsets) {
        int highestCommitted = -1;
        Set<Integer> waiting = new HashSet<>();
        List<Integer> results = new ArrayList<>();
        
        for (int offset : offsets) {
            waiting.add(offset);
            // If the next expected offset is available, commit all contiguous offsets
            if (waiting.contains(highestCommitted + 1)) {
                while (waiting.contains(highestCommitted + 1)) {
                    waiting.remove(highestCommitted + 1);
                    highestCommitted++;
                }
                results.add(highestCommitted);
            } else {
                results.add(-1);
            }
        }
        return results;
    }
}
