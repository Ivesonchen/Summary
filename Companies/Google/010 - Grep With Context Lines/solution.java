import java.util.*;

class Solution {
    public List<String> grep(List<String> lines, String searchTarget, int linesAround) {
        if (lines == null || lines.isEmpty()) {
            return new ArrayList<>();
        }
        
        int n = lines.size();
        int[] diff = new int[n + 1];
        
        for (int i = 0; i < n; i++) {
            if (lines.get(i).contains(searchTarget)) {
                int start = Math.max(0, i - linesAround);
                int end = Math.min(n - 1, i + linesAround);
                
                diff[start] = diff[start] + 1;
                diff[end + 1] = diff[end + 1] - 1;
            }
        }
        
        List<String> result = new ArrayList<>();
        int activeCoverage = 0;
        
        for (int i = 0; i < n; i++) {
            activeCoverage = activeCoverage + diff[i];
            
            if (activeCoverage > 0) {
                result.add(lines.get(i));
            }
        }
        
        return result;
    }
}
