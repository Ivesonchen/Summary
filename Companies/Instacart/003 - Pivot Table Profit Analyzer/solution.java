import java.util.*;
import java.math.*;

class DataWarehouse {
private List<List<String>> data;

    public DataWarehouse(List<List<String>> data) {
        this.data = data;
    }

    public String getMostProfitable(String column, String startDate) {
        List<String> header = data.get(0);
        int costIdx = header.indexOf("cost");
        int sellPriceIdx = header.indexOf("sell_price");
        int dateIdx = header.indexOf("date");
        int columnIdx = header.indexOf(column);

        if (columnIdx == -1) {
            return "";
        }

        Map<String, Integer> profitMap = new HashMap<>();

        for (int i = 1; i < data.size(); i++) {
            List<String> row = data.get(i);
            String rowDate = row.get(dateIdx);

            // Only consider rows on or after the given start date
            if (rowDate.compareTo(startDate) >= 0) {
                String columnValue = row.get(columnIdx);
                int cost = Integer.parseInt(row.get(costIdx));
                int sellPrice = Integer.parseInt(row.get(sellPriceIdx));
                int profit = sellPrice - cost;

                // Sum profits by the column value
                profitMap.put(columnValue, profitMap.getOrDefault(columnValue, 0) + profit);
            }
        }

        // Find the most profitable entry
        String mostProfitable = "";
        int maxProfit = Integer.MIN_VALUE;

        for (Map.Entry<String, Integer> entry : profitMap.entrySet()) {
            String key = entry.getKey();
            int profit = entry.getValue();

            // Update most profitable entry and sort alphabetically if profit is the same
            if (profit > maxProfit || (profit == maxProfit && key.compareTo(mostProfitable) < 0)) {
                mostProfitable = key;
                maxProfit = profit;
            }
        }

        return mostProfitable;
    }
}
