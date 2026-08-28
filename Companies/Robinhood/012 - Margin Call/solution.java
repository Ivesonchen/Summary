import java.util.*;
import java.math.*;

class Solution {
    public List<List<String>> buildPortfolio(List<List<String>> trades) {
        int left = 1000;
        // Use TreeMap to keep tickers sorted
        Map<String, Integer> portfolio = new TreeMap<>();
        for (List<String> trade : trades) {
            // unpack the trade values
            String time = trade.get(0);
            String ticker = trade.get(1);
            String dir = trade.get(2);

            int cnt = Integer.parseInt(trade.get(3));
            int price = Integer.parseInt(trade.get(4));
            
            if ("B".equals(dir)) {
                portfolio.put(ticker, portfolio.getOrDefault(ticker, 0) + cnt);
                left -= cnt * price;
            } else { // Sell, ticker must be valid based on description
                portfolio.put(ticker, portfolio.getOrDefault(ticker, 0) - cnt);
                left += cnt * price;
            }
        }

        List<List<String>> rslt = new ArrayList<>();
        rslt.add(Arrays.asList("CASH", String.valueOf(left)));
        // Since TreeMap is used, keys are naturally sorted.
        for (Map.Entry<String, Integer> entry : portfolio.entrySet()) {
            if (entry.getValue() != 0) {
                rslt.add(Arrays.asList(entry.getKey(), String.valueOf(entry.getValue())));
            }
        }
        
        return rslt;
    }
}
