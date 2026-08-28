/**
 * Min Stack
 *
 * Design a stack that supports push, pop, top, and retrieving the minimum
 * element in constant time.
 *
 *   MinStack() initialises the object.
 *   void push(int val)
 *   void pop()
 *   int top()
 *   int getMin()
 *
 * 思路：用两个栈。dataStack 正常存所有元素；minStack 的栈顶始终是当前所有
 * 元素的最小值。push 时把 min(val, 当前最小) 压入 minStack，
 * pop 时两个栈同步弹出。这样任何时刻 minStack.peek() 就是答案。
 * 代价是 O(n) 额外空间，换来 getMin 的 O(1)。
 *
 * Time  O(1) for every operation.
 * Space O(n)
 */
public class MinStack {
    private final Deque<Integer> dataStack = new ArrayDeque<>();
    private final Deque<Integer> minStack = new ArrayDeque<>();

    public void push(int val) {
        dataStack.push(val);
        if (minStack.isEmpty()) {
            minStack.push(val);
        } else {
            minStack.push(Math.min(val, minStack.peek()));
        }
    }

    public void pop() {
        dataStack.pop();
        minStack.pop();
    }

    public int top() {
        return dataStack.peek();
    }

    public int getMin() {
        return minStack.peek();
    }
}
