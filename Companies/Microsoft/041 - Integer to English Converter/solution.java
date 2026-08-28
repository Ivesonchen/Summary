import java.util.*;
import java.math.*;

class Solution {
  private static final Map<Integer, String> digitToWord = new HashMap<>();
  static {
    digitToWord.put(0, "Zero");
    digitToWord.put(1, "One");
    digitToWord.put(2, "Two");
    digitToWord.put(3, "Three");
    digitToWord.put(4, "Four");
    digitToWord.put(5, "Five");
    digitToWord.put(6, "Six");
    digitToWord.put(7, "Seven");
    digitToWord.put(8, "Eight");
    digitToWord.put(9, "Nine");
  }

  public String convertSingleDigit(int num) {
    if (num < 0 || num > 9) {
      throw new IllegalArgumentException("Number must be between 0 and 9.");
    }
    return digitToWord.get(num);
  }
}
