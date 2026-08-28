import java.util.*;
import java.math.*;

class BookSalesTracker {
    private Map<String, Integer> sales;
    private TreeSet<AbstractMap.SimpleEntry<Integer, String>> sorted;
    
    public BookSalesTracker() {
        this.sales = new HashMap<>();
        this.sorted = new TreeSet<>((a, b) -> {
            int cmp = Integer.compare(a.getKey(), b.getKey());
            if (cmp != 0) return cmp;
            return a.getValue().compareTo(b.getValue());
        });  // (sales, book) tuples    
    }

    public List<String> bestSellers(List<String> books, List<Integer> counts, int k) {
        // Update sales for each book
        for (int i = 0; i < books.size(); i++) {
            String book = books.get(i);
            int count = counts.get(i);
            
            if (sales.containsKey(book)) {
                sorted.remove(new AbstractMap.SimpleEntry<>(-sales.get(book), book));
                sales.put(book, sales.get(book) + count);
            } else {
                sales.put(book, count);
            }
            
            // Add updated entry
            sorted.add(new AbstractMap.SimpleEntry<>(-sales.get(book), book));
        }
        
        List<String> result = new ArrayList<>();
        int index = 0;
        for (AbstractMap.SimpleEntry<Integer, String> entry : sorted) {
            if (index >= Math.min(k, sorted.size())) break;
            String book = entry.getValue();
            result.add(book);
            index++;
        }
        return result;
    }
}
