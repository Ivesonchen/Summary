import java.util.Arrays;

class Solution {
    public int[] processBinaryOperations(String binaryString, String[] requests) {
        int n = binaryString.length();
        int[] prefix = new int[n + 1]; // prefix[i+1] is number of '1's in binaryString[0, i]
        
        for (int i = 0; i < n; i++) {
            int bit = binaryString.charAt(i) == '1' ? 1 : 0;
            prefix[i + 1] = prefix[i] + bit;
        }

        int countRequests = 0;
        for (String req : requests) {
            if (!req.equals("flip")) {
                countRequests = countRequests + 1;
            }
        }

        int[] answers = new int[countRequests];
        int writeIndex = 0;
        int flipParity = 0;

        for (String req : requests) {
            if (req.equals("flip")) {
                flipParity = 1 - flipParity;
            } else {
                int idx = Integer.parseInt(req.substring(6));
                int onesInPrefix = prefix[idx + 1];
                int length = idx + 1;
                int answer = flipParity == 0 ? onesInPrefix : length - onesInPrefix;
                answers[writeIndex] = answer;
                writeIndex = writeIndex + 1;
            }
        }

        return answers;
    }
}
