import java.util.*;

class Solution {
    public List<Integer> processRequests(int totalSlots, List<List<String>> requests) {
        int[] memory = new int[totalSlots];
        List<Integer> result = new ArrayList<>();

        for (List<String> request : requests) {
            String type = request.get(0);
            int startIndex = Integer.parseInt(request.get(1));
            int numberOfSlots = Integer.parseInt(request.get(2));

            if (type.equals("store")) {
                result.add(store(memory, startIndex, numberOfSlots, totalSlots));
            } else {
                result.add(free(memory, startIndex, numberOfSlots, totalSlots));
            }
        }

        return result;
    }

    private int store(int[] memory, int startIndex, int numberOfSlots, int totalSlots) {
        int count = 0;
        for (int i = 0; i < totalSlots + numberOfSlots - 1; i = i + 1) {
            int pos = (startIndex + i) % totalSlots;
            if (memory[pos] == 0) {
                count = count + 1;
            } else {
                count = 0;
            }
            if (count == numberOfSlots) {
                int windowStart = (startIndex + i - numberOfSlots + 1) % totalSlots;
                for (int j = 0; j < numberOfSlots; j = j + 1) {
                    memory[(windowStart + j) % totalSlots] = 1;
                }
                return windowStart;
            }
        }
        return -1;
    }

    private int free(int[] memory, int startIndex, int numberOfSlots, int totalSlots) {
        for (int j = 0; j < numberOfSlots; j = j + 1) {
            memory[(startIndex + j) % totalSlots] = 0;
        }
        return startIndex;
    }
}
