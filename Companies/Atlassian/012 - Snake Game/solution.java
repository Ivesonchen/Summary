import java.util.*;
import java.math.*;

class SnakeGame {
    private final int width, height;
    private final Deque<Integer> snake = new ArrayDeque<>(); 
    private final Set<Integer> body = new HashSet<>(); 
    private int moveCount = 0;

    public SnakeGame(int width, int height) {
        this.width = width;
        this.height = height;
        int start = 0; 
        snake.addLast(start);
        body.add(start);
    }

    public int move(String direction) {
        moveCount++;
        boolean grow = (moveCount % 5 == 0);

        int head = snake.peekLast();
        int row = head / width, col = head % width;

        // Calculate new head position based on direction (WSAD)
        switch (direction) {
        case "W": 
            row--;
            break;
        case "S": 
            row++;
            break;
        case "A":
            col--;
            break;
        case "D": 
            col++;
            break;
        default:
            return -1;
        }

        // Check wall collision
        if (row < 0 || row >= height || col < 0 || col >= width) {
            return -1;
        }

        // Encode the 2D grid cell (row, col) as a single integer index: index = row * width + col
        int next = row * width + col;
        int tail = snake.peekFirst();

        // Check self collision
        boolean hitsBody = body.contains(next) && !(next == tail && !grow);
        if (hitsBody) {
            return -1;
        }

        snake.addLast(next);
        body.add(next);

        if (!grow) {
            int removed = snake.pollFirst();
            body.remove(removed);
        }

        return snake.size();
    }

}
