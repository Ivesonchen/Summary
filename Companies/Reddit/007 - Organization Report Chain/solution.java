import java.util.*;
import java.math.*;

public class Solution {
    public String printOrganization(List<List<String>> relationships) {
        if (relationships == null || relationships.isEmpty()) {
            return "";
        }

        // Build managerToReports structure
        Map<String, List<String>> managerToReports = new HashMap<>();
        Set<String> subordinates = new HashSet<>();

        for (List<String> relation : relationships) {
            String manager = relation.get(0);
            if (!managerToReports.containsKey(manager)) {
                managerToReports.put(manager, new ArrayList<>());
            }

            for (int i = 1; i < relation.size(); i++) {
                String subordinate = relation.get(i);
                managerToReports.get(manager).add(subordinate);
                subordinates.add(subordinate);

                if (!managerToReports.containsKey(subordinate)) {
                    managerToReports.put(subordinate, new ArrayList<>());
                }
            }
        }

        // Sort children for each manager
        for (String key : managerToReports.keySet()) {
            Collections.sort(managerToReports.get(key));
        }

        // Find top-level manager
        String topManager = null;
        for (String person : managerToReports.keySet()) {
            if (!subordinates.contains(person)) {
                topManager = person;
                break;
            }
        }

        // Build report string
        StringBuilder result = new StringBuilder();
        if (topManager != null) {
            buildTree(topManager, "", managerToReports, result);
        }

        return result.toString().trim();
    }

    private void buildTree(String person, String indent, Map<String, List<String>> managerToReports,
            StringBuilder result) {
        result.append(indent).append(person).append("\n");

        List<String> reports = managerToReports.get(person);
        if (reports != null) {
            String childIndent = indent + "....";
            for (String report : reports) {
                buildTree(report, childIndent, managerToReports, result);
            }
        }
    }
}
