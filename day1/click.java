import java.io.*;
import java.util.*;

/**
 * this is part 2 of problem 1
 * i can't figure out maths approach so i tried bruteforce
 * 
 * @author piyushpatelcodes@gmail.com
 *         (same for LinkedIn, GitHub, and other platforms)
 */

public class click {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int pos = 50;
        int zeroStops = 0;
        int zeroCrossings = 0;

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) break;

            char dir = line.charAt(0);
            int val = Integer.parseInt(line.substring(1));

            int stepDir = (dir == 'R') ? 1 : -1;

            for (int i = 0; i < val; i++) {
                pos += stepDir;

                if (pos % 100 == 0) {
                    zeroCrossings++;
                }
            }

            if (pos % 100 == 0) {
                zeroStops++;
            }
        }

        System.out.println("Part 1: " + zeroStops);
        System.out.println("Part 2: " + zeroCrossings);
    }
}