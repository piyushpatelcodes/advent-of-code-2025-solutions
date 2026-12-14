package day7;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class splitter {
    public static void main(String[] args) {
        String filepath = "input.txt";
        List<String> grid = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(Path.of(filepath))) {
            String line;
            while ((line = br.readLine()) != null) {
                grid.add(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading Input: " + e);

        }


        int ans = getNumberOfBeamSplit(grid);
        System.out.println(ans);
        
    }

    public static int getNumberOfBeamSplit(List<String> input){
        int count = 0;
          int rows = input.size();
        int cols = input.get(0).length();
        Set<Integer> beamsIndices = new HashSet<>();

        for (int c = 0; c < cols; c++) {
            if (input.get(0).charAt(c) == 'S') {
                beamsIndices.add(c);
                break;
            }
        }
        for (int r = 1; r < rows && !beamsIndices.isEmpty(); r++) {
            Set<Integer> newBeams = new HashSet<>();

            for (int c : beamsIndices) {
                if (c < 0 || c >= cols) continue;

                char cell = input.get(r).charAt(c);

                if (cell == '^') {
                    count++;
                    newBeams.add(c - 1);
                    newBeams.add(c + 1);
                } else {
                    newBeams.add(c);
                }
            }

            beamsIndices = newBeams;
        }

        return count;
    }
}
