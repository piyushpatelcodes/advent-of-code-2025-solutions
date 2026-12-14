package day3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * FOR Part 1 Que OBSERVATIONS & APPROACH:
 * each num has to be just 2 digit num
 * so it is basically a problem of finding max 2 digit number on every string
 * we can solve it in O(n^2) using 2 nested for loops and making + comparing pairs
 * 
 * for optimized solution we need to do it in O(n) - single scan
 * - Keep track of the maximum single digit seen so far (maxDigitSoFar).
 * - Iterate through the string starting from the second digit:
 * -- Form a 2-digit number by combining maxDigitSoFar and the current digit.
 * -- Update maxJolts if this 2-digit number is larger.
 * -- Update maxDigitSoFar if the current digit is larger.
 * 
 * -------------------------------------------------------
 * 
 * FOR Part 2 Que OBSERVATIONS & APPROACH:
 * This is same quetion but instead of finding max 2 digit num now we need to find max 12 digit number.
 * Sliding window fails because it only tests for adjacent numbers with length of 12 digits.
 * Our problem wants us to find 12 digit num keeping position of each digit as original(no change)
 * this can be achieved by our previous approach but  this time use STACK
 * 
 * so we use STACK APPROACH:
 * - Create a stack (char[] stack) to hold the largest digits selected so far.
 * - Iterate through each character c in the string:
 * -- While the stack is not empty, the top of the stack is smaller than c, and there are enough remaining digits to still reach k digits, pop the stack.
 * -- Push the current digit c if the stack has less than k digits.
 * - After iteration, the first k digits in the stack form the largest number.
 * 
 * @author piyushpatelcodes@gmail.com
 *      (same for LinkedIn, GitHub, and other platforms)
 * @piyushpatelcodes
*/

public class lobby {
    public static void main(String[] args) {
        String filePath = "input.txt";
        List<String> input = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                input.add(line);
            }

        } catch (IOException e) {
            System.out.println("Error reading Input: " + e);
            return;
        }

        // for(String s : input){
        // System.out.println(s);
        // }

        int ans = 0; // part 1 answer
        long ans2 = 0; // for part 2 ans

        for (String s : input) {
            int jolts = getMaxJolts(s);
            long jolts2 = Long.parseLong(getMax12DigitNumber(s));

            ans += jolts;
            ans2 += jolts2;
        }

        System.out.println("OUTPUT: " + ans);
        System.out.println("OUTPUT2: " + ans2);
    }

    public static int getMaxJolts(String s) {
        int maxJolts = Integer.MIN_VALUE;
        int maxDigitSoFar = s.charAt(0) - '0';

        for (int i = 1; i < s.length(); i++) {
            int currentDigit = s.charAt(i) - '0';
            maxJolts = Math.max(maxJolts, maxDigitSoFar * 10 + currentDigit);
            maxDigitSoFar = Math.max(maxDigitSoFar, currentDigit);
        }

        return maxJolts;
    }

    public static String getMax12DigitNumber(String s) {
        int k = 12;
        int n = s.length();
        char[] stack = new char[n];
        int top = -1;

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            while (top >= 0 && stack[top] < c && (n - i + top) >= k) {
                top--;
            }
            if (top + 1 < k) {
                stack[++top] = c;
            }
        }

        return new String(stack, 0, k);
    }

}
