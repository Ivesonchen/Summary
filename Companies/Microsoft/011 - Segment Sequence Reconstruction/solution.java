import java.util.*;

class Solution {
    public String reconstructString(List<List<String>> segments) {
        Map<String, List<String>> startMap = new HashMap<>();
        Set<String> allEndIds = new HashSet<>();

        for (List<String> seg : segments) {
            startMap.put(seg.get(0), seg);
            allEndIds.add(seg.get(1));
        }

        // Find the head
        String head = null;
        for (List<String> seg : segments) {
            if (!allEndIds.contains(seg.get(0))) {
                head = seg.get(0);
                break;
            }
        }

        // Walk the chain collecting payloads
        StringBuilder result = new StringBuilder();
        String curr = head;
        while (startMap.containsKey(curr)) {
            List<String> seg = startMap.get(curr);
            result.append(seg.get(2));
            curr = seg.get(1);
        }

        return result.toString();
    }
}
