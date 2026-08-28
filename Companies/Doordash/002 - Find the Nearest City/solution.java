import java.util.*;
import java.math.*;

class CityMap {
    Map<Integer, List<City>> xMap;
    Map<Integer, List<City>> yMap;
    Map<String, City> cityMap;

    public CityMap(String[] cities, int[] xCoordinates, int[] yCoordinates) {
        this.xMap = new HashMap<>();
        this.yMap = new HashMap<>();
        this.cityMap = new HashMap<>();

        for (int i = 0; i < cities.length; i++) {
            City city = new City(cities[i], xCoordinates[i], yCoordinates[i]);
            xMap.putIfAbsent(xCoordinates[i], new ArrayList<>());
            xMap.get(xCoordinates[i]).add(city);
            yMap.putIfAbsent(yCoordinates[i], new ArrayList<>());
            yMap.get(yCoordinates[i]).add(city);

            cityMap.put(cities[i], city);
        }

        for (List<City> list : xMap.values()) {
            list.sort((a, b) -> a.y - b.y);
        }
        for (List<City> list : yMap.values()) {
            list.sort((a, b) -> a.x - b.x);
        }
    }

    public String getNearestCity(String query) {
        if (!cityMap.containsKey(query)) {
            return "";
        }

        List<City> candidates = new ArrayList<>();
        City city = cityMap.get(query);
        candidates.addAll(binarySearchClosest(xMap.get(city.x), city.y, "y"));
        candidates.addAll(binarySearchClosest(yMap.get(city.y), city.x, "x"));

        if (candidates.size() == 0) {
            return "";
        }

        Collections.sort(candidates, (a, b) -> {
            int distanceA = getDistance(city.x, city.y, a.x, a.y);
            int distanceB = getDistance(city.x, city.y, b.x, b.y);
            if (distanceA == distanceB) {
                return a.name.compareTo(b.name);
            }
            return distanceA - distanceB;
        });
        return candidates.get(0).name;
    }

    public List<City> binarySearchClosest(List<City> list, int target, String direction) {
        int lo = 0, hi = list.size() - 1;
        int mid = -1;
        while (lo <= hi) {
            mid = (lo + hi) / 2;
            int midVal = direction.equals("y") ? list.get(mid).y : list.get(mid).x;
            if (midVal == target) {
                break;
            } else if (midVal < target) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        List<City> candidates = new ArrayList<>();
        // Get left and right neighbors
        if (mid - 1 >= 0) {
            candidates.add(list.get(mid - 1));
        }
        if (mid + 1 < list.size()) {
            candidates.add(list.get(mid + 1));
        }
        return candidates;
    }

    private int getDistance(int x1, int y1, int x2, int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }
}

class City {
    String name;
    int x;
    int y;

    public City(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }
}
