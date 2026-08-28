import java.util.*;
import java.math.*;

class Solution {
   public boolean isPalindromeAfterIgnore(char[] ignoreArray, char[] inputArray) {
       Set<Character> ignoreSet = new HashSet<>();
       for (char c : ignoreArray) ignoreSet.add(c);

       int left = 0, right = inputArray.length - 1;
       while (left < right) {
           while (left < right && ignoreSet.contains(inputArray[left])){
                left++;
            }

           while (left < right && ignoreSet.contains(inputArray[right])){
                right--;
            }

           if (left < right && inputArray[left] != inputArray[right]){
                return false;
            }

           left++;
           right--;
       }
       return true;
   }
}
