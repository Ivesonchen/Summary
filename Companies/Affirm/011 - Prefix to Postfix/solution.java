import java.util.*;
import java.math.*;

class Solution {
    public String prefixToPostfix(String prefix) {
        Stack<String> stack = new Stack<>();
        prefix = new StringBuilder(prefix).reverse().toString();
        for (int i = 0; i < prefix.length(); i++) {
            char ch = prefix.charAt(i);
            if (Character.isLetterOrDigit(ch)) {
                stack.push(String.valueOf(ch));
            } else {
                String a = stack.pop();
                String b = stack.pop();
                stack.push(a + b + ch);
            }
        }
        return stack.pop();
    }
}
