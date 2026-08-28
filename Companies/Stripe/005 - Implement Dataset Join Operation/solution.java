import java.util.*;

class Solution {
    public List<String> joinDataSet(String fieldName, List<String> customerFile, List<String> processorFile) {
        String[] customerHeaders = customerFile.get(0).split(",", -1);
        String[] processorHeaders = processorFile.get(0).split(",", -1);

        int customerKeyIndex = -1;
        for (int i = 0; i < customerHeaders.length; i++) {
            if (customerHeaders[i].equals(fieldName)) {
                customerKeyIndex = i;
                break;
            }
        }

        int processorKeyIndex = -1;
        for (int i = 0; i < processorHeaders.length; i++) {
            if (processorHeaders[i].equals(fieldName)) {
                processorKeyIndex = i;
                break;
            }
        }

        Map<String, String> processorMap = new HashMap<>();
        for (int i = 1; i < processorFile.size(); i++) {
            String row = processorFile.get(i);
            String[] cols = row.split(",", -1);
            String keyValue = cols[processorKeyIndex];
            processorMap.put(keyValue, row);
        }

        List<String> result = new ArrayList<>();
        result.add(customerFile.get(0) + "," + processorFile.get(0));

        // Iterate customer rows in order, include only rows with a processor match
        for (int i = 1; i < customerFile.size(); i++) {
            String customerRow = customerFile.get(i);
            String[] customerCols = customerRow.split(",", -1);
            String keyValue = customerCols[customerKeyIndex];

            String processorRow = processorMap.get(keyValue);
            if (processorRow != null) {
                result.add(customerRow + "," + processorRow);
            }
        }

        return result;
    }
}
