import java.util.*;

class Solution {
    public List<String> generateReport(List<String> requests) {
        List<String[]> rows = new ArrayList<>();
        for (String req : requests) {
            rows.add(req.split(","));
        }

        rows.sort((a, b) -> Integer.compare(Integer.parseInt(a[0]), Integer.parseInt(b[0])));
        
        List<String> report = new ArrayList<>();
        for (String[] fields : rows) {
            report.add(fields[0] + " " + fields[1] + " " + fields[2] + " APPROVE");
        }

        return report;
    }
}
