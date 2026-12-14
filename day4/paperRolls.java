package day4;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * --- Day 4: Printing Department ---
 * 
 * PART 1:
 * OBJECTIVE -> to return count of rolls(@) who have more than or qual to 4 adjacent rolls(@)
 * 
 * APPROACH:
 * My Approach for this is Straight forward.
 * just go to every cell. if it's @ then check all 8 direction within bounds
 * if neighbours have more than or equal to 4 rolls(@) then return false, otherwise true & roll Count ++
 * 
 * --------------------------------------------------------------------------
 * 
 * PART 2:
 * OBJECTIVE: An extension of part 1 (as always). Now we need to remove all possible rolls(@ by converting it to dot .)  who have more than or equal to 4 adjacent rolls.
 * Repeat the process untill all Conditionmatching rolls are removed/converted to dot and then return their count;
 * 
 * APPROACH:
 * Simple, isn't it. Just re use the Previously made functions
 * What is additional is that we just need to loop infinitely until our condition (of no accessible rolls left) is MATCHED.
 * 
 * - Iterate the GRID and store row col index into a arrayList only for rolls that are accessible
 * - if list is empty that means no rolls are accessible and return count of removed rolls
 * - if list os NOT empty then
 * -- remove the rolls listed and increase the count of rollsRemoved by incrementing it with list.size();
 * -- when list becomes empty break & retirn count;
 * 
 * @author piyushpatelcodes@gmail.com 
 *      (same for LinkedIn, GitHub, and other platforms)
 * @piyushpatelcodes
 * 
*/

public class paperRolls {
    private static final int[] ROW_DIRECTIONS = { -1, -1, -1, 0, 0, 1, 1, 1 };
    private static final int[] COL_DIRECTIONS = { -1, 0, 1, -1, 1, -1, 0, 1 };

    public static void main(String[] args) {
        List<char[]> grid = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(Path.of("input.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                grid.add(line.toCharArray());
            }
        } catch (IOException e) {
            System.out.println("Error reading Input: " + e);

        }

        char[][] input = grid.toArray(new char[0][]);

        // for(char[] arr : input){
        // System.out.println(Arrays.toString(arr));
        // }

        int ans = 0;
        for (int i = 0; i < input.length; i++) {
            for (int j = 0; j < input[0].length; j++) {
                if (input[i][j] == '@' && canPickUpRoll(input, i, j)) {
                    ans += 1;
                }
            }
        }

        int ans2 = removeRolls(input);

        System.out.println("OUTPUT: " + ans);
        System.out.println("OUTPUT2: " + ans2);

    }

    public static boolean canPickUpRoll(char[][] grid, int r, int c) {
        int rows = grid.length;
        int cols = grid[0].length;

        int rollsCount = 0;

        for (int d = 0; d < 8; d++) {
            int nr = r + ROW_DIRECTIONS[d];
            int nc = c + COL_DIRECTIONS[d];

            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
                char neighbor = grid[nr][nc];
                if (neighbor == '@') {
                    rollsCount++;
                }
            }
        }

        if (rollsCount >= 4) {
            return false;
        }

        return true;
    }

    public static int removeRolls(char[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int removedRolls = 0;
        
        while(true){
            List<int[]> toRemove = new ArrayList<>();

            for(int r=0; r<row; r++){
                for(int c=0; c<col; c++){
                    if(grid[r][c] == '@' && canPickUpRoll(grid, r, c)){
                        toRemove.add(new int[]{r,c});
                    }
                }
            }

            if(toRemove.isEmpty()){
                break;
            }

            for(int[] cell : toRemove){
                grid[cell[0]][cell[1]] = '.';
            }

            removedRolls += toRemove.size();

        }

        return removedRolls;
    }

}
