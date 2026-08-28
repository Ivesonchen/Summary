import java.util.*;
import java.math.*;

class QueryPaginationSystem {
    private List<List<String>> records;
    private int pageSize = Integer.MAX_VALUE; // By default, return all records
    private Integer startTime = null;
    private Integer endTime = null;
    private Integer startAmount = null;
    private Integer endAmount = null;
    private String userId = null;
    private String currency = null;
    private List<List<String>> filteredData = new ArrayList<>();
    private int currentIndex = 0;
    private boolean isSorted = false;

    public QueryPaginationSystem(List<List<String>> records) {
        this.records = records;
        applyFilters();
    }

    public void setPageSize(int size) {
        this.pageSize = size;
        this.currentIndex = 0;
    }

    public void setTimeRange(int start, int end) {
        this.startTime = start;
        this.endTime = end;
        applyFilters();
    }

    public void setAmountRange(int start, int end) {
        this.startAmount = start;
        this.endAmount = end;
        applyFilters();
    }

    public void setUserId(String id) {
        this.userId = id;
        applyFilters();
    }

    public void setCurrency(String currency) {
        this.currency = currency;
        applyFilters();
    }

    public List<List<String>> nextPage() {
        if (!isSorted) {
            this.filteredData.sort((a, b) -> Integer.parseInt(a.get(0)) - Integer.parseInt(b.get(0)));
            isSorted = true;
        }

        List<List<String>> page = new ArrayList<>();
        for (int i = currentIndex; i < Math.min(currentIndex + pageSize, filteredData.size()); i++) {
            page.add(filteredData.get(i));
        }
        currentIndex += pageSize;
        return page;
    }

    private void applyFilters() {
        filteredData = new ArrayList<>();

        for (List<String> record : records) {
            int timestamp = Integer.parseInt(record.get(0));
            int amount = Integer.parseInt(record.get(4));

            if (startTime != null && timestamp < startTime) continue;
            if (endTime != null && timestamp > endTime) continue;
            if (startAmount != null && amount < startAmount) continue;
            if (endAmount != null && amount > endAmount) continue;
            if (userId != null && !record.get(2).equals(userId)) continue;
            if (currency != null && !record.get(3).equals(currency)) continue;

            filteredData.add(record);
        }
        currentIndex = 0;
    }
}
