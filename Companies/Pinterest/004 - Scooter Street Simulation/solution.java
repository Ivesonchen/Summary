import java.util.Arrays;

class Solution {
    public int getTotalScooterDistance(int finish, int[] scooters) {
        int[] ordered = scooters.clone();
        Arrays.sort(ordered);

        int position = 0;
        int totalDistance = 0;
        int index = 0;

        while (position < finish) {
            while (index < ordered.length && ordered[index] < position) {
                index++;
            }

            if (index == ordered.length) {
                break;
            }

            int scooterPosition = ordered[index++];
            int rideDistance = Math.min(10, finish - scooterPosition);
            totalDistance += rideDistance;
            position = scooterPosition + rideDistance;
        }

        return totalDistance;
    }
}
