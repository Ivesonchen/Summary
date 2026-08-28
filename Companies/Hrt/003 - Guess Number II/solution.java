/**
 * External API that handles the target number and provides feedback on guesses.
 * You should NOT directly access the target number.
 */
class Game {
    int target;
    Integer prev;
    int queryCount;

    public Game(int target) {
        this.target = target;
        this.prev = null;
        this.queryCount = 0;
    }

    public String query(int guess) {
        this.queryCount += 1;

        if (guess == this.target) {
            this.prev = guess;
            return "Correct";
        }

        if (this.prev == null) {
            this.prev = guess;
            return "First";
        }

        int prevDistance = Math.abs(this.prev - this.target);
        int guessDistance = Math.abs(guess - this.target);
        this.prev = guess;

        if (guessDistance < prevDistance) {
            return "Closer";
        }
        if (guessDistance > prevDistance) {
            return "Farther";
        }
        return "Equal";
    }
}

class Solution {
    public int finish(Game game, int answer) {
        System.out.println("Guess times: " + game.queryCount);
        return answer;
    }

    public int findNumber(Game game) {
        int lo = 0;
        int hi = 999;

        // The first wrong guess gives no information, so start just outside
        // the valid range and turn every later response into a midpoint check.
        int prev = -1;
        if (game.query(prev).equals("Correct")) {
            return this.finish(game, prev);
        }

        while (lo <= hi) {
            if (lo == hi) {
                return this.finish(game, lo);
            }

            int pivot;
            if (prev < lo) {
                pivot = (lo + hi + 1) / 2;
            } else {
                pivot = (lo + hi) / 2;
            }

            int guess = 2 * pivot - prev;
            String response = game.query(guess);

            if (response.equals("Correct")) {
                return this.finish(game, guess);
            }

            if (response.equals("Equal")) {
                return this.finish(game, pivot);
            }

            if (prev < lo) {
                if (response.equals("Closer")) {
                    lo = pivot + 1;
                } else {
                    hi = pivot - 1;
                }
            } else {
                if (response.equals("Closer")) {
                    hi = pivot - 1;
                } else {
                    lo = pivot + 1;
                }
            }

            prev = guess;
        }

        return -1;
    }
    public static void test1() {
        System.out.println("===== Test 1 =====");
        Solution solution = new Solution();
        Game guessGame = new Game(500);
        int result = solution.findNumber(guessGame);
        System.out.println(result);  // Expected: 500
    }

    public static void test2() {
        System.out.println("===== Test 2 =====");
        Solution solution = new Solution();
        Game guessGame = new Game(1);
        int result = solution.findNumber(guessGame);
        System.out.println(result);  // Expected: 1
    }

    public static void test3() {
        System.out.println("===== Test 3 =====");
        Solution solution = new Solution();
        Game guessGame = new Game(0);
        int result = solution.findNumber(guessGame);
        System.out.println(result);  // Expected: 0
    }

    public static void test4() {
        System.out.println("===== Test 4 =====");
        Solution solution = new Solution();
        Game guessGame = new Game(999);
        int result = solution.findNumber(guessGame);
        System.out.println(result);  // Expected: 999
    }

    public static void test5() {
        System.out.println("===== Test 5 =====");
        Solution solution = new Solution();
        Game guessGame = new Game(250);
        int result = solution.findNumber(guessGame);
        System.out.println(result);  // Expected: 250
    }

    public static void test6() {
        System.out.println("===== Test 6 =====");
        Solution solution = new Solution();
        Game guessGame = new Game(731);
        int result = solution.findNumber(guessGame);
        System.out.println(result);  // Expected: 731
    }

    public static void test7() {
        System.out.println("===== Test 7 =====");
        Solution solution = new Solution();
        Game guessGame = new Game(998);
        int result = solution.findNumber(guessGame);
        System.out.println(result);  // Expected: 998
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
