import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> distinctProducts(int[] primes) {
        Map<Integer, Integer> primeCounts = new HashMap<>();
        for (int prime : primes) {
            primeCounts.put(prime, primeCounts.getOrDefault(prime, 0) + 1);
        }

        List<Map.Entry<Integer, Integer>> primeList = new ArrayList<>(primeCounts.entrySet());

        Set<Integer> products = new HashSet<>();
        generateProducts(primeList, 0, 1, products);
        return new ArrayList<>(products);
    }

    private void generateProducts(List<Map.Entry<Integer, Integer>> primeList, int index, long product,
            Set<Integer> products) {
        if (index == primeList.size()) {
            // Only add non-empty subset products
            if (product != 1) {
                products.add((int) product);
            }
            return;
        }

        int prime = primeList.get(index).getKey();
        int count = primeList.get(index).getValue();

        // For each prime, we can include 0 to count copies
        for (int copies = 0; copies <= count; copies++) {
            long newProduct = product;
            for (int i = 0; i < copies; i++) {
                newProduct *= prime;
            }
            generateProducts(primeList, index + 1, newProduct, products);
        }
    }
}
