import java.util.*;

public class Main {

    static int longestOnes(int n) {

        String binary = Integer.toBinaryString(n);

        int left = 0;
        int zeroCount = 0;
        int maxLen = 0;

        for (int right = 0; right < binary.length(); right++) {

            if (binary.charAt(right) == '0') {
                zeroCount++;
            }

            while (zeroCount > 1) {

                if (binary.charAt(left) == '0') {
                    zeroCount--;
                }

                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
