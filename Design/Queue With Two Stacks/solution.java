/**
 * Implement Queue Using Two Stacks
 *
 * Implement a FIFO queue using only two stacks. The queue should support
 * offer, poll, peek, size and isEmpty.
 *
 * 思路：一个 inStack 负责接收新元素，一个 outStack 负责吐出元素。
 * 只有当 outStack 为空时，才把 inStack 里的全部元素倒过去 ——
 * 倒一次就把顺序翻转了，于是先进的元素跑到了 outStack 的栈顶。
 * 每个元素最多被搬运一次，所以 poll/peek 是均摊 O(1)（最坏单次 O(n)）。
 *
 * Time  offer O(1); poll/peek amortized O(1).
 * Space O(n)
 */
public class QueueWithTwoStacks {
    private final Deque<Integer> inStack = new ArrayDeque<>();
    private final Deque<Integer> outStack = new ArrayDeque<>();

    public void offer(int value) {
        inStack.push(value);
    }

    public Integer poll() {
        if (outStack.isEmpty()) {
            while (!inStack.isEmpty()) {
                outStack.push(inStack.pop());
            }
        }
        return outStack.isEmpty() ? null : outStack.pop();
    }

    public Integer peek() {
        if (outStack.isEmpty()) {
            while (!inStack.isEmpty()) {
                outStack.push(inStack.pop());
            }
        }
        return outStack.isEmpty() ? null : outStack.peek();
    }

    public int size() {
        return inStack.size() + outStack.size();
    }

    public boolean isEmpty() {
        return size() == 0;
    }
}
