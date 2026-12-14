package day2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.regex.Pattern;

/**
 * This is Both Parts for Day2 - Gift shop
 * 
 * APPROACH: We use regex here to solve both parts of the ques
 * Adding + after \1 allows the captured digit sequence to repeat more than twice, not just once.
 * 
 * @author piyushpatelcodes@gmail.com
 *   (same for LinkedIn, GitHub, and other platforms)
 * @piyushpatelcodes
*/

public class gift {
    // part 1 regex
    // private static final Pattern REPEATED_NUMBER_PATTERN = Pattern.compile("^(\\d+)\\1$");

    // part 2 regex
    private static final Pattern REPEATED_NUMBER_PATTERN = Pattern.compile("^(\\d+)\\1+$");
   

    public static void main(String[] args) {
        String filePath = "input.txt";

        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
        } catch (Exception e) {
            System.err.println("Error reading file: " + e.getMessage());
            return;
        }

        String input = sb.toString();

        if (input == null) {
            System.out.println("File is empty");
            return;
        }

        // System.out.println("Input: " + input);
        long ans = 0;
        String[] arr = input.split(",");
        for (String s : arr) {
            String[] parts = s.split("-");

            long lowerBound = Long.parseLong(parts[0].trim());
            long upperBound = Long.parseLong(parts[1].trim());
            for (long i = lowerBound; i <= upperBound; i++) {
                String num = Long.toString(i);
                if (isRepeated(num)) {
                    ans += i;
                }

            }
        }

        System.out.println("OUTPUT: " + ans);

    }

    public static boolean isRepeated(String input) {
        String normalized = input.replaceFirst("^0+", "");

        if (normalized.isEmpty())
            return false;

        return REPEATED_NUMBER_PATTERN.matcher(normalized).matches();
    }
}