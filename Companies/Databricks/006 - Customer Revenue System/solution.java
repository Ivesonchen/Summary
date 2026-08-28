import java.util.*;
import java.math.*;

class Customer {
    final int id;
    long total;

    Customer(int id, long initialRevenue) {
        this.id = id;
        this.total = initialRevenue;
    }
}

public class RevenueSystem {
    private int nextId;
    private final Map<Integer, Customer> customerMap;
    private final TreeSet<Customer> sortedSet;

    public RevenueSystem() {
        this.nextId = 0;
        this.customerMap = new HashMap<>();
        this.sortedSet = new TreeSet<>((c1, c2) -> Long.compare(c2.total, c1.total));
    }

    public int add(int revenue) {
        int id = nextId++;
        Customer c = new Customer(id, revenue);
        customerMap.put(id, c);
        sortedSet.add(c);
        return id;
    }

    public int addByReferral(int revenue, int referrerId) {
        Customer ref = customerMap.get(referrerId);
        if (ref == null)
            return -1;

        int id = nextId++;
        Customer c = new Customer(id, revenue);
        customerMap.put(id, c);
        sortedSet.add(c);

        // update referrer's total in the set
        sortedSet.remove(ref);
        ref.total += revenue;
        sortedSet.add(ref);

        return id;
    }

    public List<Integer> getTopKCustomer(int k, int minRevenue) {
        List<Integer> result = new ArrayList<>();
        for (Customer c : sortedSet) {
            if (c.total < minRevenue)
                break;
            result.add(c.id);
            if (result.size() == k)
                break;
        }
        return result;
    }
}
