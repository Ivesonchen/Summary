import java.util.*;
import java.math.*;

class DeliveryCost {
    private Map<Integer, Double> driverRates;
    private Map<Integer, Double> driverCosts;
    private double totalCost;

    public DeliveryCost() {
        this.driverRates = new HashMap<>();
        this.driverCosts = new HashMap<>();
        this.totalCost = 0.0;

    }

    public void addDriver(int driverId, double hourlyRate) {
        driverRates.put(driverId, hourlyRate);
        driverCosts.put(driverId, 0.0);
    }

    public void recordDelivery(int driverId, int startTime, int endTime) {
        double hourlyRate = driverRates.get(driverId);

        int durationSec = endTime - startTime;
        double hourlyDur = durationSec / 3600.0;
        double cost = hourlyDur * hourlyRate;

        double currentCost = driverCosts.get(driverId);
        driverCosts.put(driverId, currentCost + cost);

        totalCost += cost;

    }

    public double getTotalCost() {
        return totalCost;

    }
}
