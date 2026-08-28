import java.util.*;

class Solution {
    public List<List<String>> countRoleCooccurrences(List<List<String>> performances, int period) {
        Map<String, List<String[]>> bySinger = new HashMap<>();
        Set<String> allRoles = new TreeSet<>();

        for (List<String> p : performances) {
            String singer = p.get(0);
            String role = p.get(1);
            allRoles.add(role);
            if (!bySinger.containsKey(singer)) {
                bySinger.put(singer, new ArrayList<>());
            }
            bySinger.get(singer).add(new String[]{role, p.get(2)});
        }

        Map<String, Map<String, Integer>> coCount = new HashMap<>();
        for (String role : allRoles) {
            coCount.put(role, new HashMap<>());
        }

        // For each singer, count co-occurrences across all pairs of their roles.
        for (List<String[]> roleYears : bySinger.values()) {
            int n = roleYears.size();
            for (int i = 0; i < n; i = i + 1) {
                for (int j = i + 1; j < n; j = j + 1) {
                    String roleA = roleYears.get(i)[0];
                    String roleB = roleYears.get(j)[0];
                    long yearA = Long.parseLong(roleYears.get(i)[1]);
                    long yearB = Long.parseLong(roleYears.get(j)[1]);
                    if (Math.abs(yearA - yearB) <= period) {
                        Map<String, Integer> mapA = coCount.get(roleA);
                        Map<String, Integer> mapB = coCount.get(roleB);
                        mapA.put(roleB, mapA.getOrDefault(roleB, 0) + 1);
                        mapB.put(roleA, mapB.getOrDefault(roleA, 0) + 1);
                    }
                }
            }
        }

        // Build output rows sorted by role name, then by co-occurring role name.
        List<List<String>> result = new ArrayList<>();
        for (String role : allRoles) {
            Map<String, Integer> coMap = coCount.get(role);
            if (coMap.isEmpty()) {
                result.add(Arrays.asList(role, "None", "0"));
            } else {
                List<String> coRoles = new ArrayList<>(coMap.keySet());
                Collections.sort(coRoles);
                for (String coRole : coRoles) {
                    result.add(Arrays.asList(role, coRole, String.valueOf(coMap.get(coRole))));
                }
            }
        }

        return result;
    }
}
