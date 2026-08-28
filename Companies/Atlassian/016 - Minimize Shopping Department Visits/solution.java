import java.util.*;
import java.math.*;

class Solution {
    public int shopping(String[][] products, String[] list) {
        // Map product names to their departments
        Map<String, String> prodToDept = new HashMap<>();
        for (String[] product : products) {
            prodToDept.put(product[0], product[1]);
        }

        // Count department visits in original order and collect unique departments
        int origVisits = 0;
        String currDept = null;
        Set<String> uniqueDept = new HashSet<>();

        for (String item : list) {
            String dept = prodToDept.get(item);

            // Count transitions
            if (currDept == null || !dept.equals(currDept)) {
                origVisits++;
                currDept = dept;
            }

            // Collect unique departments
            uniqueDept.add(dept);
        }

        return origVisits - uniqueDept.size();
    }
}
