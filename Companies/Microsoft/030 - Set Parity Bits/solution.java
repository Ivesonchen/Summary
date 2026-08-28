import java.util.*;
import java.math.*;

class Solution {
    public String setParityBit(String inputStr) {
        // Convert string to byte
        byte input = (byte) Integer.parseInt(inputStr, 2);

        // Count the number of 1s in the byte, ignoring the first bit (7 bits)
        int countOnes = 0;
        for (int i = 0; i < 7; i++) {
            if (((input >> i) & 1) == 1) {
                countOnes++;
            }
        }

        // If the number of ones is odd, set the first bit to 1; otherwise, set it to 0
        if (countOnes % 2 == 1) {
            input = (byte)(input | 0b10000000);  // Set the first bit to 1
        } else {
            input = (byte)(input & 0b01111111);  // Set the first bit to 0
        }

        StringBuilder binaryString = new StringBuilder();
        for (int i = 7; i >= 0; i--) {
            binaryString.append((input >> i) & 1);
        }

        return binaryString.toString();
    }
}
