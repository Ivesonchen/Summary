import java.util.*;

class State {
    int x, y, index;
    State(int x, int y, int index) {
        this.x = x;
        this.y = y;
        this.index = index;
    }
}

class Solution {
    public boolean canTypeWord(char[][] keyboard, int jumpDistance, String word) {
        int rows = keyboard.length;
        int cols = keyboard[0].length;
        Map<Character, List<int[]>> charPositions = new HashMap<>();

        // Map each character to its positions on the keyboard
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                char c = keyboard[i][j];
                if (!charPositions.containsKey(c)) {
                    charPositions.put(c, new ArrayList<>());
                }
                charPositions.get(c).add(new int[]{i, j});
            }
        }

        // If any character in the word is not on the keyboard, return false
        for (char c : word.toCharArray()) {
            if (!charPositions.containsKey(c)) {
                return false;
            }
        }

        // Initialize BFS queue with positions of the first character
        Queue<State> queue = new LinkedList<>();
        for (int[] pos : charPositions.get(word.charAt(0))) {
            queue.offer(new State(pos[0], pos[1], 1));
        }

        int wordLen = word.length();

        while (!queue.isEmpty()) {
            State current = queue.poll();

            // If we've matched the entire word
            if (current.index == wordLen) {
                return true;
            }

            char nextChar = word.charAt(current.index);
            List<int[]> nextPositions = charPositions.get(nextChar);

            for (int[] pos : nextPositions) {
                int distance = Math.abs(current.x - pos[0]) + Math.abs(current.y - pos[1]);
                if (distance <= jumpDistance) {
                    queue.offer(new State(pos[0], pos[1], current.index + 1));
                }
            }
        }

        return false;
    }
}
