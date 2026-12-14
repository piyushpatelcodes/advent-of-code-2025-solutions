package day7;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class timeline {

    static int rows;
    static int cols;
    static List<String> grid = new ArrayList<>();
    static Long[][] memo;  // memo table

    public static void main(String[] args) {

        String filepath = "input.txt";

        try (BufferedReader br = Files.newBufferedReader(Path.of(filepath))) {
            String line;
            while ((line = br.readLine()) != null) {
                grid.add(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading Input: " + e);
            return;
        }

        if (grid.isEmpty()) {
            System.out.println("Input file is empty.");
            return;
        }

        rows = grid.size();
        cols = grid.get(0).length();
        memo = new Long[rows][cols]; // initialize memo

        int startCol = -1;
        for (int c = 0; c < cols; c++) {
            if (grid.get(0).charAt(c) == 'S') {
                startCol = c;
                break;
            }
        }

        if (startCol == -1) {
            System.out.println("No starting point 'S' found.");
            return;
        }

        long result = countTimelines(1, startCol);
        System.out.println("Total timelines: " + result);
    }

    public static long countTimelines(int row, int col) {

        // Out of bounds → timeline ends
        if (col < 0 || col >= cols) return 1;

        // Reached bottom → timeline ends
        if (row >= rows) return 1;

        // If already computed, return it
        if (memo[row][col] != null) {
            return memo[row][col];
        }

        char cell = grid.get(row).charAt(col);

        long result;

        if (cell == '^') {
            result = countTimelines(row + 1, col - 1)
                   + countTimelines(row + 1, col + 1);
        } else {
            result = countTimelines(row + 1, col);
        }

        memo[row][col] = result; // store result
        return result;
    }
}
