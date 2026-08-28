import java.util.*;
import java.math.*;

class StockTracker {
    private Map<String, Integer> trades;
    private TreeSet<Trade> sortedTrades;
    private List<List<String>> cachedRankedTrades;
    private boolean isDirty;
    
    class Trade implements Comparable<Trade> {
        int quantity;
        String stockName;
        
        Trade(int quantity, String stockName) {
            this.quantity = quantity;
            this.stockName = stockName;
        }
        
        @Override
        public int compareTo(Trade other) {
            if (this.quantity != other.quantity) {
                return Integer.compare(other.quantity, this.quantity); // Descending order by quantity
            }
            return this.stockName.compareTo(other.stockName); // Ascending order by name
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Trade trade = (Trade) obj;
            return quantity == trade.quantity && Objects.equals(stockName, trade.stockName);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(quantity, stockName);
        }
    }

    public StockTracker() {
        this.trades = new HashMap<>();
        this.sortedTrades = new TreeSet<>();
        this.cachedRankedTrades = null;
        this.isDirty = true;
    }

    public void recordTrade(String stockName, int quantity) {
        // The cache is now outdated.
        this.isDirty = true;
        int oldQuantity = this.trades.getOrDefault(stockName, 0);

        // If the stock has been traded before, its old entry must be removed
        if (oldQuantity > 0) {
            this.sortedTrades.remove(new Trade(oldQuantity, stockName));
        }

        int newQuantity = oldQuantity + quantity;
        this.trades.put(stockName, newQuantity);

        this.sortedTrades.add(new Trade(newQuantity, stockName));
    }

    public List<List<String>> getRankedTrades() {
        if (!this.isDirty && this.cachedRankedTrades != null) {
            return this.cachedRankedTrades;
        }
            
        this.cachedRankedTrades = new ArrayList<>();
        for (Trade trade : this.sortedTrades) {
            List<String> entry = Arrays.asList(trade.stockName, String.valueOf(trade.quantity));
            this.cachedRankedTrades.add(entry);
        }
        
        // The cache is now up-to-date.
        this.isDirty = false;
        
        return this.cachedRankedTrades;
    }
}
