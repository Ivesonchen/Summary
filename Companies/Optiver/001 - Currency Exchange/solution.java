import java.util.*;

class Pair {
    String to;
    double rate;

    public Pair(String to, double rate) {
        this.to = to;
        this.rate = rate;
    }
}

class CurrencyConverter {
    private Map<String, List<Pair>> map;

    public CurrencyConverter(String[] fromArr, String[] toArr, double[] rateArr) {
        map = new HashMap<>();
        for (int i = 0; i < fromArr.length; i++) {
            String fromCurrency = fromArr[i];
            String toCurrency = toArr[i];
            double rate = rateArr[i];

            map.putIfAbsent(fromCurrency, new ArrayList<>());
            map.putIfAbsent(toCurrency, new ArrayList<>());

            map.get(fromCurrency).add(new Pair(toCurrency, rate));
            map.get(toCurrency).add(new Pair(fromCurrency, 1 / rate));
        }
    }

    public double getBestRate(String from, String to) {
        if (!map.containsKey(from) || !map.containsKey(to)) {
            return -1; // If either currency is not present
        }

        Set<String> visited = new HashSet<>();
        return dfs(from, to, 1, visited);
    }

    private double dfs(String current, String target, double rate, Set<String> visited) {
        if (current.equals(target)) {
            return rate;
        }

        visited.add(current);
        double maxRate = -1;

        if (map.containsKey(current)) {
            for (Pair pair : map.get(current)) {
                if(visited.contains(pair.to)) {
                    continue;
                }

                double result = dfs(pair.to, target, rate * pair.rate, visited);
                maxRate = Math.max(maxRate, result);
            }
        }

        visited.remove(current);
        return maxRate;
    }
}
