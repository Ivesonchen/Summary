import java.util.*;
import java.math.*;

class Solution {
    public int makePowerNonDecreasing(int[] power) {
        int length = power.length;
        int sum = 0;
        int pointer = 1;
        while(pointer < length) {
            int diff =  power[pointer - 1] - power[pointer];
            if(diff > 0) {
                // calculate the difference add it to sum
                sum += diff;
                // increase the values of all subsequent elements by diff
                for(int i = pointer; i < length; i++) {
                    power[i] += diff;
                }
            }
            pointer++;
        }
        return sum;
     }
}
