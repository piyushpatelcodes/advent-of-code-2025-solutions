package day6;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * This is solution for PART 2 ONLY
 * I Realized my approach was failing for PART2 so i decide d to take help from other people solutions and change my approach
 * 
 * OBJECTIVE -> This was tricky. you need to do same as part1 but twist is that u need to read input reverse column wise
 * 
 * APPROACH: First, it reads all the lines and extracts the operations from the last line, just like the normal approach. 
 * - Then, instead of splitting numbers by spaces, it analyzes the spacing in the operations line to figure out the exact width of each column. 
 * - These column lengths define how wide each number segment is supposed to be in the rows above. 
 * - Using these widths, the method slices each numeric row into fixed-width string chunks, preserving alignment (including spaces). 
 * - After that, it reconstructs the actual numbers column by column and digit by digit: 
 * -- it scans vertically through each column chunk, collects non-space characters, and concatenates them to form full numbers. 
 * -- This produces a list of numbers per column, which can then be summed or multiplied depending on the corresponding operator.
 * 
 * @author piyushpatelcodes@gmail.com 
 *      (same for LinkedIn, GitHub, and other platforms)
 * @piyushpatelcodes
*/

public class TrashCompactor {
    private static final String FILENAME = "input.txt";

    public static void main(String[] args) throws IOException {
        System.out.println(solveMathHomework(FILENAME));
        System.out.println(solveMathHomeworkInCephalopodWay(FILENAME));
    }

    public static long solveMathHomework(final String filename) throws IOException {
        List<String> lines = readLines(filename);
        List<Character> operations = parseOperations(lines);
        List<List<Long>> numbers = parseNumbers(lines);

        long result = 0;
        for (int i = 0; i < operations.size(); i++) {
            int operatorNumber = i;
            List<Long> nb = numbers.stream().map(list -> list.get(operatorNumber)).toList();
            
            if (operations.get(i) == '*') {
                result += multiplyNumbers(nb);
            } else {
                result += sumNumbers(nb);
            }

        }


        return result;
    }

    public static long solveMathHomeworkInCephalopodWay(final String filename) throws IOException {
        List<String> lines = readLines(filename);
        List<Character> operations = parseOperations(lines);
        List<Integer> columnLengths = calculateColumnLengths(lines);
        
        List<List<String>> numbers = buildNumberRows(lines, columnLengths);
        List<List<Long>> numbersInColumns = mapNumbersInCephalopodWay(columnLengths, numbers);

        long result = 0;
        for (int i = 0; i < operations.size(); i++) {
            if (operations.get(i) == '*') {
                result += multiplyNumbers(numbersInColumns.get(i));
            } else {
                result += sumNumbers(numbersInColumns.get(i));
            }
        }

        return result;
    }

    private static List<Character> parseOperations(List<String> lines) {
        String operationsLine = lines.get(lines.size()-1);
        String cleanedLine = operationsLine.trim().replaceAll(" +", " ");
        return new ArrayList<>(Arrays.stream(cleanedLine.split(" "))
                .map(s -> s.charAt(0))
                .toList());
    }
    
    private static List<List<Long>> parseNumbers(List<String> lines) {
        List<List<Long>> numbers = new ArrayList<>();
        for (String line : lines) {
            String cleanedLine = line.trim().replaceAll(" +", " ");
            if (!cleanedLine.contains("+") && !cleanedLine.contains("*")) {
                List<Long> numbersRow = new ArrayList<>();
                for (String n : cleanedLine.split(" ")) {
                    numbersRow.add(Long.parseLong(n));
                }
                numbers.add(numbersRow);
            }
        }
        return numbers;
    }

    private static List<Integer> calculateColumnLengths(List<String> lines) {
        List<Integer> columnLengths = new ArrayList<>();
        String operationsLine = lines.get(lines.size()-1);
        int currentLength = 0;
        for (int i = 0; i < operationsLine.length(); i++) {
            if (operationsLine.charAt(i) == ' ') {
                currentLength++;
            } else {
                if (currentLength > 0) {
                    columnLengths.add(currentLength);
                }
                currentLength = 0;
            }
        }
        columnLengths.add(currentLength + 1);
        return columnLengths;
    }

    private static List<List<String>> buildNumberRows(List<String> lines, List<Integer> columnLengths) {
        List<List<String>> numbers = new ArrayList<>();
        for (String line : lines) {
            if (!line.contains("+") && !line.contains("*")) {
                List<String> numbersRow = new ArrayList<>();
                int prev = 0;
                for (int length : columnLengths) {
                    numbersRow.add(line.substring(prev, prev + length));
                    prev += length + 1;
                }
                numbers.add(numbersRow);
            }
        }
        return numbers;
    }

    private static List<List<Long>> mapNumbersInCephalopodWay(List<Integer> columnLengths, List<List<String>> numbers) {
        List<List<Long>> numbersInColumns = new ArrayList<>();
        for (int i = 0; i < columnLengths.size(); i++) {
            List<Long> numbersInColumn = new ArrayList<>();
            int columnLength = columnLengths.get(i);
            for (int j = 0; j < columnLength; j++) {
                String tempNumber = "";
                for (List<String> number : numbers) {
                    char numberFromRow = number.get(i).charAt(j);
                    if (numberFromRow != ' ') {
                        tempNumber += numberFromRow;
                    }
                }
                numbersInColumn.add(Long.parseLong(tempNumber));
            }
            numbersInColumns.add(numbersInColumn);
        }
        return numbersInColumns;
    }

    private static long multiplyNumbers(List<Long> numbersInColumns) {
        long product = 1;
        for (Long numbersInColumn : numbersInColumns) {
            product *= numbersInColumn;
        }
        return product;
    }

    private static long sumNumbers(List<Long> numbersInColumns) {
        int sum = 0;
        for (Long numbersInColumn : numbersInColumns) {
            sum += numbersInColumn;
        }
        return sum;
    }

    public static List<String> readLines(String filename) throws IOException {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        }
        return lines;
    }
}