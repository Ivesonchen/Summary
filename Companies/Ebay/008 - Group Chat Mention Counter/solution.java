import java.util.*;

class Solution {
    public String[] countMentions(String[] members, String[] messages) {
        Set<String> memberSet = new HashSet<>(Arrays.asList(members));
        Map<String, Integer> counts = new HashMap<>();
        for (String member : members) {
            counts.put(member, 0);
        }

        for (String message : messages) {
            Set<String> mentioned = new HashSet<>();

            String[] tokens = message.split(" ");
            for (String token : tokens) {
                if (!token.startsWith("@")) {
                    continue;
                }

                String[] ids = token.substring(1).split(",");
                for (String id : ids) {
                    if (memberSet.contains(id)) {
                        mentioned.add(id);
                    }
                }
            }

            for (String id : mentioned) {
                counts.put(id, counts.get(id) + 1);
            }
        }

        // Sort by count descending, then by userId lexicographically ascending.
        List<String> sorted = new ArrayList<>(Arrays.asList(members));
        sorted.sort((a, b) -> {
            int diff = counts.get(b) - counts.get(a);
            if (diff != 0) {
                return diff;
            }
            return a.compareTo(b);
        });

        String[] result = new String[members.length];
        for (int i = 0; i < sorted.size(); i++) {
            String id = sorted.get(i);
            result[i] = id + "=" + counts.get(id);
        }

        return result;
    }
}
