import java.util.*;
import java.math.*;

public class Solution {
    public int callElevator(String[][] elevators, String[] passenger) {
        int passengerFloor = Integer.parseInt(passenger[0]);
        String direction = passenger[1];
        int bestIndex = -1;
        int minDistance = Integer.MAX_VALUE;

        for (int i = 0; i < elevators.length; i++) {
            int elevatorFloor = Integer.parseInt(elevators[i][0]);
            String state = elevators[i][1];

            boolean eligible = false;

            if (state.equals("idle")) {
                eligible = true;
            } else if (state.equals("up")) {
                if (passengerFloor >= elevatorFloor && direction.equals("up")) {
                    eligible = true;
                }
            } else if (state.equals("down")) {
                if (passengerFloor <= elevatorFloor && direction.equals("down")) {
                    eligible = true;
                }
            }

            if (eligible) {
                int distance = Math.abs(elevatorFloor - passengerFloor);
                if (distance < minDistance) {
                    minDistance = distance;
                    bestIndex = i;
                }
            }
        }

        return bestIndex;
    }
}
