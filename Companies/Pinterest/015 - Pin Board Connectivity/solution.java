import java.util.*;

public class Solution {
    public boolean areRelated(List<List<Integer>> boards, int pin1, int pin2) {
        // Build bipartite mapping: pin -> list of board indices
        Map<Integer, List<Integer>> pinBoards = new HashMap<>();
        for (int i = 0; i < boards.size(); i++) {
            Set<Integer> seen = new HashSet<>();
            for (int pin : boards.get(i)) {
                // Deduplicate pins per board
                if (seen.contains(pin)) {
                    continue;
                }
                seen.add(pin);

                if (!pinBoards.containsKey(pin)) {
                    pinBoards.put(pin, new ArrayList<>());
                }
                pinBoards.get(pin).add(i);
            }
        }

        if (!pinBoards.containsKey(pin1) || !pinBoards.containsKey(pin2)) {
            return false;
        }

        if (pin1 == pin2) {
            return true;
        }

        // Bipartite BFS
        Queue<Integer> queue = new ArrayDeque<>();
        Set<Integer> seenPins = new HashSet<>();
        boolean[] seenBrds = new boolean[boards.size()];

        queue.offer(pin1);
        seenPins.add(pin1);

        while (!queue.isEmpty()) {
            int currPin = queue.poll();

            if (currPin == pin2) {
                return true;
            }

            // Explore all boards containing current pin
            for (int boardIdx : pinBoards.get(currPin)) {
                if (seenBrds[boardIdx]) {
                    continue;
                }
                seenBrds[boardIdx] = true;

                // Add all pins from this board
                for (int nextPin : boards.get(boardIdx)) {
                    if (!seenPins.contains(nextPin)) {
                        seenPins.add(nextPin);
                        queue.offer(nextPin);

                        // Early exit if we found pin2
                        if (nextPin == pin2) {
                            return true;
                        }
                    }
                }
            }
        }

        return false;
    }
}
