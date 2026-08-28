/**
 * Implement Stack Using Two Queues
 *
 * Implement a LIFO stack using only two queues. The stack should support
 * push, pop, top and isEmpty.
 *
 * 思路：push 的时候先把新元素放进空的 helperQueue，
 * 再把 mainQueue 里的所有元素依次追加到它后面，最后交换两个队列的引用。
 * 这样队头永远是最近压入的元素，pop/top 直接取队头即可。
 * 把代价集中在 push 上，换来 O(1) 的 pop 和 top。
 *
 * Time  push O(n); pop/top O(1).
 * Space O(n)
 */
public class StackWithTwoQueues {
    private Queue<Integer> mainQueue = new LinkedList<>();
    private Queue<Integer> helperQueue = new LinkedList<>();

    public void push(int value) {
        helperQueue.offer(value);
        while (!mainQueue.isEmpty()) {
            helperQueue.offer(mainQueue.poll());
        }

        Queue<Integer> swap = mainQueue;
        mainQueue = helperQueue;
        helperQueue = swap;
    }

    public Integer pop() {
        return mainQueue.poll();
    }

    public Integer top() {
        return mainQueue.peek();
    }

    public boolean isEmpty() {
        return mainQueue.isEmpty();
    }
}
