import java.util.*;

public class Solution {

    public String findBestLastLapImprovement(List<String> drivers, double[][] lapTimes) {
        String best = null;
        double maxImp = Double.MIN_VALUE;

        for (int i = 0; i < drivers.size(); i++) {
            String name = drivers.get(i);
            double[] driverLapTimes = lapTimes[i];

            if (driverLapTimes.length < 2)
                continue; 

            // Calculate average of all laps except the last one
            double sum = 0;
            for (int j = 0; j < driverLapTimes.length - 1; j++) {
                sum += driverLapTimes[j];
            }
            double prevAvg = sum / (driverLapTimes.length - 1);

            // Calculate improvement
            double lastLap = driverLapTimes[driverLapTimes.length - 1];
            double improvement = prevAvg - lastLap;

            // Update best driver
            if (improvement > maxImp || (improvement == maxImp && (best == null || name.compareTo(best) < 0))) {
                maxImp = improvement;
                best = name;
            }
        }

        return best;
    }
}
