import java.io.*;
import java.util.*;

/**
 * OBSERVATIONS:
 * 
 *   Always start from 50.
 *   If N = 15 and we receive current number with L15 (left 15), then we point to 0.
 *   If we jump upperBound ± 1 times, then we return back to the current number (N).
 * 
 *
 * Dial movement logic:
 * 
 * if direction == 'L':
 *     dialPosition = (dialPosition - distance + 100) % 100
 * else if direction == 'R':
 *     dialPosition = (dialPosition + distance) % 100
 *
 * if dialPosition == 0:
 *     zeroCount++
 *
 * @author piyushpatelcodes@gmail.com 
 *      (same for LinkedIn, GitHub, and other platforms)
 * @piyushpatelcodes
 */


public class dial {
    public static void main(String[] args) {
        // step 1: reading the input file and storing data
        String filePath = "input.txt";
        List<String> tempLines = new ArrayList<>();
         try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                tempLines.add(line); 
            }

        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            return;
        }

        String[] linesArray = tempLines.toArray(new String[0]);

        // for(String l : linesArray){
        //     System.out.println(l);
        // }

        // step 2: solving the problem

        int dialPosition = 50;
        int zeroCount = 0;
        for(String S : linesArray){
            char  direction = S.charAt(0);
            int distance = Integer.parseInt(S.substring(1));
            if(direction == 'L'){
                dialPosition = (dialPosition - distance + 100)%100;
            }else{
                dialPosition = (dialPosition + distance) % 100;
            }
            
            if(dialPosition == 0){
                zeroCount++;
            }

        }

        System.out.println(zeroCount);

    }
}