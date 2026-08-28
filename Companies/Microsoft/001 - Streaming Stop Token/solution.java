import java.util.*;

class Solution {
    private static final String STOP = "<END>";

    public List<String> extractBeforeStopToken(List<String> stream) {
        List<String> result = new ArrayList<>();

        for (String chunk : stream) {
            int stopIndex = chunk.indexOf(STOP);
            if (stopIndex == -1) {
                result.add(chunk);
                continue;
            }

            // Only the part before the first stop token is meaningful.
            if (stopIndex > 0) {
                result.add(chunk.substring(0, stopIndex));
            }

            return result;
        }

        return result;
    }
}
