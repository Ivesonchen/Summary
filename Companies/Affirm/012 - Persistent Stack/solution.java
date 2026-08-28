import java.util.ArrayList;
import java.util.List;

public class PStack {
    private Object head;
    private PStack tail;
    private int count;

    public PStack() {
        this(null, null);
    }

    public PStack(Object head, PStack tail) {
        this.head = head;
        this.tail = tail;
        this.count = (tail != null ? tail.count : 0) + (head != null ? 1 : 0);
    }

    public PStack push(Object val) {
        return new PStack(val, this);
    }

    public int size() {
        return this.count;
    }

    public boolean isEmpty() {
        return this.head == null;
    }

    public PStack pop() {
        if (this.isEmpty()) {
            throw new RuntimeException("Cannot pop from an empty stack");
        }
        return this.tail;
    }

    public Object peek() {
        return this.head;
    }

    public static List<Object> visualizeAsList(PStack stack) {
        List<Object> result = new ArrayList<>();
        PStack current = stack;
        while (!current.isEmpty()) {
            result.add(current.head);
            current = current.tail;
        }
        return result;
    }

    public static void test1() {
        System.out.println("========= Test1 =========");
        PStack stack1 = new PStack();
        System.out.println("Result: " + visualizeAsList(stack1) + ", expected: []");

        PStack stack2 = stack1.push(10);
        System.out.println("Result: " + visualizeAsList(stack2) + ", expected: [10]");

        PStack stack3 = stack2.push(20);
        System.out.println("Result: " + visualizeAsList(stack3) + ", expected: [20, 10]");

        PStack stack4 = stack3.push(30);
        System.out.println("Result: " + visualizeAsList(stack4) + ", expected: [30, 20, 10]");

        System.out.println("Result: " + stack4.size() + ", expected: 3");

        System.out.println("Result: " + stack4.peek() + ", expected: 30");

        // Verify that the original stack is not modified
        System.out.println("Result: " + visualizeAsList(stack1) + ", expected: []");
        System.out.println("Result: " + visualizeAsList(stack2) + ", expected: [10]");

        PStack stack5 = stack4.pop();
        System.out.println("Result: " + visualizeAsList(stack5) + ", expected: [20, 10]");

        // Verify that the original stack is not modified
        System.out.println("Result: " + visualizeAsList(stack4) + ", expected: [30, 20, 10]");
    }

    public static void test2() {
        System.out.println("========= Test2 =========");
        PStack stack = new PStack();
        System.out.println("Result: " + visualizeAsList(stack) + ", expected: []");

        stack = stack.push(5);
        System.out.println("Result: " + visualizeAsList(stack) + ", expected: [5]");
        System.out.println("Result: " + stack.size() + ", expected: 1");
    }

    public static void test3() {
        System.out.println("========= Test3 =========");
        PStack stack = new PStack();
        stack = stack.push(1).push(2).push(3);
        System.out.println("Result: " + visualizeAsList(stack) + ", expected: [3, 2, 1]");

        stack = stack.pop();
        System.out.println("Result: " + visualizeAsList(stack) + ", expected: [2, 1]");
    }

    public static void test4() {
        System.out.println("========= Test4 =========");
        PStack stack = new PStack();
        stack = stack.push(42);
        System.out.println("Result: " + stack.peek() + ", expected: 42");

        stack = stack.pop();
        System.out.println("Result: " + visualizeAsList(stack) + ", expected: []");
    }

    public static void test5() {
        System.out.println("========= Test5 =========");
        PStack stack = new PStack();
        int[] elements = {10, 20, 30, 40};
        for (int elem : elements) {
            stack = stack.push(elem);
        }
        System.out.println("Result: " + visualizeAsList(stack) + ", expected: [40, 30, 20, 10]");
        System.out.println("Result: " + stack.size() + ", expected: 4");
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
    }
}
