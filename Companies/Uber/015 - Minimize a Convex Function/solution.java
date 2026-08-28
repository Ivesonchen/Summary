import java.util.function.Function;

class ConvexFunction {
    private Function<Double, Double> func;

    public ConvexFunction(Function<Double, Double> func) {
        this.func = func;
    }

    public double evaluate(double x) {
        return this.func.apply(x);
    }
}

public class Solution {
    private ConvexFunction func;

    public Solution(ConvexFunction func) {
        this.func = func;
    }

    public double minimize(double a, double b, double eps) {
        while ((b - a) > eps) {
            // Calculate two midpoints that divide the interval into three equal parts.
            double m1 = a + (b - a) / 3;
            double m2 = b - (b - a) / 3;

            double f1 = this.func.evaluate(m1);
            double f2 = this.func.evaluate(m2);

            if (f1 < f2) {
                b = m2;
            } else {
                a = m1;
            }
        }
        return (a + b) / 2;
    }

    public static void test1() {
        System.out.println("===== Test 1 =====");
        ConvexFunction func = new ConvexFunction(x -> Math.pow(x - 3, 2) + 5);
        Solution solution = new Solution(func);
        double result = solution.minimize(-10, 10, 0.01);
        System.out.println("Result: " + result);  // Expected: ~3.0
    }

    public static void test2() {
        System.out.println("===== Test 2 =====");
        ConvexFunction func = new ConvexFunction(x -> x * x);
        Solution solution = new Solution(func);
        double result = solution.minimize(-100, 50, 0.001);
        System.out.println("Result: " + result);  // Expected: ~0.0
    }

    public static void test3() {
        System.out.println("===== Test 3 =====");
        ConvexFunction func = new ConvexFunction(x -> Math.abs(x - 123.456));
        Solution solution = new Solution(func);
        double result = solution.minimize(0, 1000, 0.0001);
        System.out.println("Result: " + result);  // Expected: ~123.456
    }

    public static void test4() {
        System.out.println("===== Test 4 =====");
        ConvexFunction func = new ConvexFunction(x -> Math.pow(x - 987.654, 2));
        Solution solution = new Solution(func);
        double result = solution.minimize(-1e9, 1e9, 1e-4);
        System.out.println("Result: " + result);  // Expected: ~987.654
    }

    public static void test5() {
        System.out.println("===== Test 5 =====");
        ConvexFunction func = new ConvexFunction(x -> Math.exp(x) - 2 * x);
        Solution solution = new Solution(func);
        double result = solution.minimize(0, 2, 1e-4);
        System.out.println("Result: " + result);  // Expected: ~0.693
    }

    public static void test6() {
        System.out.println("===== Test 6 =====");
        ConvexFunction func = new ConvexFunction(x -> x);
        Solution solution = new Solution(func);
        double result = solution.minimize(0, 100, 1e-4);
        System.out.println("Result: " + result);  // Expected: ~0.0
    }

    public static void test7() {
        System.out.println("===== Test 7 =====");
        ConvexFunction func = new ConvexFunction(x -> Math.pow(x - 1, 2));
        Solution solution = new Solution(func);
        double result = solution.minimize(0.9999, 1.0001, 1e-4);
        System.out.println("Result: " + result);  // Expected: ~1.0
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
        test7();
    }
}
