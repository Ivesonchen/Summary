import java.util.*;

public class Solution {

    public List<Integer> destinations(String[] teleporters, int dieSides, int currentSquare, int lastSquare) {
        // Parse teleporters
        Map<Integer, Integer> tpMap = new HashMap<>();
        for (String teleporter : teleporters) {
            String[] parts = teleporter.split(",");
            int from = Integer.parseInt(parts[0].trim());
            int to = Integer.parseInt(parts[1].trim());
            tpMap.put(from, to);
        }

        // Preserve die-roll order and remove duplicates
        Set<Integer> results = new LinkedHashSet<>();

        // If already at or beyond lastSquare, you stop there
        if (currentSquare >= lastSquare) {
            results.add(lastSquare);
            return new ArrayList<>(results);
        }

        int remaining = lastSquare - currentSquare;
        int rollsToProcess = Math.min(dieSides, remaining);

        for (int roll = 1; roll <= rollsToProcess; roll++) {
            int position = currentSquare + roll;

            // If you land exactly on lastSquare, you stop (no teleporter)
            if (position == lastSquare) {
                results.add(lastSquare);
                continue;
            }

            Integer tpDest = tpMap.get(position);
            results.add(tpDest != null ? tpDest : position);
        }

        // Any roll that would overshoot just lands at lastSquare once
        if (dieSides > remaining) {
            results.add(lastSquare);
        }

        return new ArrayList<>(results);
    }
}
