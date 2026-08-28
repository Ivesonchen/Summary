import java.util.*;
import java.math.*;

class Block {
    int id;
    int remainingCycles;

    Block(int id, int remainingCycles) {
        this.id = id;
        this.remainingCycles = remainingCycles;
    }
}

public class WriteBlockManager {
    private PriorityQueue<Block> blockQueue;

    public WriteBlockManager(int n, int maximumCycles) {
        blockQueue = new PriorityQueue<>((a, b) -> {
            if (a.remainingCycles == b.remainingCycles) {
                return a.id - b.id;
            }
            return b.remainingCycles - a.remainingCycles;
        }); // Max heap
        for (int i = 0; i < n; i++) {
            blockQueue.add(new Block(i, maximumCycles));
        }
    }

    public int write() {
        if (blockQueue.isEmpty()) {
            return -1;
        }
        Block block = blockQueue.poll();
        block.remainingCycles--;
        if (block.remainingCycles > 0) {
            blockQueue.add(block);
        }
        return block.id;
    }
}
