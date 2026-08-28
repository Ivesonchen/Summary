import java.util.*;

/**
 * External server that handles the secret number and provides feedback on guesses.
 * You should NOT directly access the secret number.
 */
class GuessServer {
    private final String secret;
    private int callCount;

    public GuessServer(String secret) {
        this.secret = secret;
        this.callCount = 0;
    }

    public int guessNumber(String guess) {
        this.callCount++;
        int matches = 0;
        for (int i = 0; i < 4; i++) {
            if (guess.charAt(i) == secret.charAt(i)) {
                matches++;
            }
        }
        return matches;
    }

    public int getCallCount() {
        return this.callCount;
    }
}

class Solution {
    private final GuessServer server;

    public Solution(GuessServer server) {
        this.server = server;
    }

    public String guessSecret() {
        int[] counts = new int[10];
        int found = 0;
        char fillerDigit = '0';

        // Find digit counts (which digits appear and how many times)
        for (char digit = '0'; digit <= '9'; digit++) {
            String guess = "" + digit + digit + digit + digit;
            int matches = server.guessNumber(guess);
            counts[digit - '0'] = matches;
            found += matches;

            // Early termination when we've found all 4 digits
            if (found >= 4) {
                // Find a filler digit (one that doesn't appear in secret)
                for (char d = '0'; d <= '9'; d++) {
                    if (counts[d - '0'] == 0) {
                        fillerDigit = d;
                        break;
                    }
                }
                break;
            }
        }

        // Build the bag of digits we need to place
        List<Character> digitBag = new ArrayList<>();
        for (char digit = '0'; digit <= '9'; digit++) {
            int count = counts[digit - '0'];
            for (int i = 0; i < count; i++) {
                digitBag.add(digit);
            }
        }

        // Determine positions using filler digit
        char[] result = new char[4];
        Arrays.fill(result, fillerDigit);

        for (int position = 0; position < 4; position++) {
            for (int i = 0; i < digitBag.size(); i++) {
                char candidate = digitBag.get(i);
                result[position] = candidate;

                int matches = server.guessNumber(new String(result));

                if (matches > 0) {
                    // This digit belongs in this position
                    digitBag.remove(i);
                    break;
                } else {
                    // This digit doesn't belong here, try next
                    result[position] = fillerDigit;
                }
            }
        }

        return new String(result);
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");
        GuessServer guessServer = new GuessServer("1234");
        Solution solution = new Solution(guessServer);
        String result = solution.guessSecret();
        System.out.println("Guessed number: " + result); // Expected: 1234
        System.out.println("Total calls: " + guessServer.getCallCount());
        System.out.println();
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");
        GuessServer guessServer = new GuessServer("0809");
        Solution solution = new Solution(guessServer);
        String result = solution.guessSecret();
        System.out.println("Guessed number: " + result); // Expected: 0809
        System.out.println("Total calls: " + guessServer.getCallCount());
        System.out.println();
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");
        GuessServer guessServer = new GuessServer("5578");
        Solution solution = new Solution(guessServer);
        String result = solution.guessSecret();
        System.out.println("Guessed number: " + result); // Expected: 5578
        System.out.println("Total calls: " + guessServer.getCallCount());
        System.out.println();
    }

    private static void test4() {
        System.out.println("===== Test 4 =====");
        GuessServer guessServer = new GuessServer("0000");
        Solution solution = new Solution(guessServer);
        String result = solution.guessSecret();
        System.out.println("Guessed number: " + result); // Expected: 0000
        System.out.println("Total calls: " + guessServer.getCallCount());
        System.out.println();
    }

    private static void test5() {
        System.out.println("===== Test 5 =====");
        GuessServer guessServer = new GuessServer("9999");
        Solution solution = new Solution(guessServer);
        String result = solution.guessSecret();
        System.out.println("Guessed number: " + result); // Expected: 9999
        System.out.println("Total calls: " + guessServer.getCallCount());
        System.out.println();
    }
}
