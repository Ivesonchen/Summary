import java.util.*;
import java.math.*;

public class Solution {
    public String printOrgChart(List<List<String>> employees) {
        Map<String, String> idToName = new HashMap<>();
        Map<String, List<String>> managerToReports = new HashMap<>();
        String ceoId = null;

        for (List<String> emp : employees) {
            String empId = emp.get(0);
            String managerId = emp.get(1);
            String name = emp.get(2);

            idToName.put(empId, name);

            if (empId.equals(managerId)) {
                ceoId = empId;
            } else {
                if (!managerToReports.containsKey(managerId)) {
                    managerToReports.put(managerId, new ArrayList<>());
                }
                managerToReports.get(managerId).add(empId);
            }
        }

        StringBuilder result = new StringBuilder();
        dfs(ceoId, 0, idToName, managerToReports, result);
        return result.toString().trim();
    }

    private String dfs(String empId, int level, Map<String, String> idToName,
            Map<String, List<String>> managerToReports, StringBuilder result) {
        // Build indent with 4 dashes per level
        StringBuilder indent = new StringBuilder();
        
        for (int i = 0; i < level; i++) {
            indent.append("----");
        }

        result.append(indent.toString()).append(idToName.get(empId)).append("\n");

        if (managerToReports.containsKey(empId)) {
            for (String reportId : managerToReports.get(empId)) {
                dfs(reportId, level + 1, idToName, managerToReports, result);
            }
        }

        return result.toString();
    }
}
