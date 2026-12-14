package day5;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.*;

/**
 * --- Day 5: Cafeteria ---
 * 
 * PART 1:
 * OBJECTIVE: -> to return count of numsbers that exists in given ranges
 * APPROACh: we created a record which handles an array of length 2. In this we created a method "contains" that takes a number as param and return true if it is in range of record, otherwise false.
 * 
 * -----------------------------------------------------------
 * 
 * PART 2:
 * OBJECTIVE -> return count of numbers that come in givien ranges. no duplicates
 * APPROACh: we use same range records. just make sure u frst merge all oerlapping ranges and then return their count by adding up their diff and plus 1
 * - so number of nums in a range(a,b) = (b-a) + 1
 * 
 * @author piyushpatelcodes@gmail.com 
 *      (same for LinkedIn, GitHub, and other platforms)
 * @piyushpatelcodes
 * 
*/

public class cafeteria {

    record Range(long lo, long hi) {
        boolean contains(long x) {
            return x >= lo && x <= hi;
        }
    }

    public static void main(String[] args) {
        String filePath = "input.txt";

        List<Range> ranges = new ArrayList<>();
        List<Long> testcases = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean readingRanges = true;

            while ((line = br.readLine()) != null) {
                line = line.trim();

                if (line.isEmpty()) {
                    readingRanges = false;
                    continue;
                }

                if (readingRanges) {
                    String[] parts = line.split("-");
                    if (parts.length != 2) {
                        throw new IllegalArgumentException("Invalid range line: " + line);
                    }
                    long lo = Long.parseLong(parts[0]);
                    long hi = Long.parseLong(parts[1]);
                    ranges.add(new Range(lo, hi));
                } else {
                    testcases.add(Long.parseLong(line));
                }
            }

        } catch (Exception e) {
            System.out.println("Error reading input: " + e);
        }

            int ans = FreshIngredientCount(ranges, testcases);
            System.out.println("OUTPUT: " + ans);

            long ans2 = FreshIngredientsInRanges(ranges);
            System.out.println("OUTPUT2: " + ans2);

    }

    // Answer for Part 1
    public static int FreshIngredientCount(List<Range> ranges, List<Long> testcases) {
        int count = 0;

        for (long t : testcases) {
            if (ranges.stream().anyMatch(r -> r.contains(t))) {
                count++;
            }
        }
        return count;
    }

    // Answer for Part 2
    public static long FreshIngredientsInRanges(List<Range> ranges) {
        long count = 0;

        ranges.sort(Comparator.comparingLong(r -> r.lo));
        List<Range> merged = new ArrayList<>();
        for (Range r : ranges) {
            if (merged.isEmpty()) {
                merged.add(r);
            } else {
                Range last = merged.get(merged.size() - 1);
                if (r.lo <= last.hi + 1) {
                    merged.set(merged.size() - 1, new Range(last.lo, Math.max(last.hi, r.hi)));
                } else {
                    merged.add(r);
                }
            }
        }

        for (Range r : merged) {
            count += (r.hi - r.lo + 1);
        }

        return count;
    }
}
