import java.util.*;

public class Solution {
    public List<String> getNeighborhoodPartyBlocks(List<List<String>> partyWindows, List<List<String>> geoDataList) {
        // partyId -> neighborhood
        Map<String, String> idToNeighborhood = new HashMap<>();
        for (List<String> row : geoDataList) {
            String partyId = row.get(0);
            String neighborhood = row.get(1);
            idToNeighborhood.put(partyId, neighborhood);
        }

        // neighborhood -> [minStart, maxEnd]
        Map<String, int[]> neighborhoodRange = new HashMap<>();

        for (List<String> row : partyWindows) {
            String partyId = row.get(0);
            String neighborhood = idToNeighborhood.get(partyId);
            if (neighborhood == null) {
                continue;
            }

            int start = Integer.parseInt(row.get(1));
            int end = Integer.parseInt(row.get(2));

            int[] range = neighborhoodRange.get(neighborhood);
            if (range == null) {
                neighborhoodRange.put(neighborhood, new int[] {start, end});
            } else {
                if (start < range[0])
                    range[0] = start;
                if (end > range[1])
                    range[1] = end;
            }
        }

        List<String> out = new ArrayList<>();
        for (Map.Entry<String, int[]> e : neighborhoodRange.entrySet()) {
            String neighborhood = e.getKey();
            int[] range = e.getValue();
            out.add(neighborhood + ":" + range[0] + ":" + range[1]);
        }

        return out;
    }
}
