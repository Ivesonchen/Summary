import java.util.*;

class LoanProcessor {
    private final Map<String, String> parentByCompany = new HashMap<>();
    private final Map<String, String> rootCache = new HashMap<>();
    private final Map<String, List<StoredLoan>> loansByRoot =
            new LinkedHashMap<>();

    public LoanProcessor(List<List<String>> companyRelations) {
        for (List<String> relation : companyRelations) {
            String parent = relation.get(0);
            String child = relation.get(1);
            parentByCompany.put(child, parent);
        }
    }

    public void createLoan(List<String> loan) {
        String loanId = loan.get(0);
        String userId = loan.get(1);
        String merchant = loan.get(2);
        String amount = loan.get(3);

        if (merchant.isEmpty()) {
            return;
        }

        String root = findRoot(merchant);
        StoredLoan storedLoan =
                new StoredLoan(loanId, userId, root, amount);

        loansByRoot
                .computeIfAbsent(root, key -> new ArrayList<>())
                .add(storedLoan);
    }

    public List<List<String>> getAggregatedLoans() {
        List<List<String>> result = new ArrayList<>();

        for (Map.Entry<String, List<StoredLoan>> entry
                : loansByRoot.entrySet()) {
            List<String> group = new ArrayList<>();
            group.add(entry.getKey());

            for (StoredLoan loan : entry.getValue()) {
                group.add(loan.loanId);
            }

            result.add(group);
        }

        return result;
    }

    private String findRoot(String company) {
        String cachedRoot = rootCache.get(company);
        if (cachedRoot != null) {
            return cachedRoot;
        }

        String current = company;
        List<String> path = new ArrayList<>();

        while (true) {
            path.add(current);

            String parent = parentByCompany.get(current);
            if (parent == null) {
                break;
            }

            String cachedParentRoot = rootCache.get(parent);
            if (cachedParentRoot != null) {
                current = cachedParentRoot;
                break;
            }

            current = parent;
        }

        String root = current;
        for (String node : path) {
            rootCache.put(node, root);
        }

        return root;
    }

    private static class StoredLoan {
        private final String loanId;
        private final String userId;
        private final String topLevelCompany;
        private final String amount;

        StoredLoan(
                String loanId,
                String userId,
                String topLevelCompany,
                String amount) {
            this.loanId = loanId;
            this.userId = userId;
            this.topLevelCompany = topLevelCompany;
            this.amount = amount;
        }
    }
}
