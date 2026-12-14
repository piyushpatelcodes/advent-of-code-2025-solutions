package day6;

import java.io.*;
import java.util.*;

/**
 * This is My APPROACH for PART 1 ONLY
 * 
 * OBJECTIVE -> To read the input column wise then perform operation on all nums of that column and return sum of all col outouts
 * 
 * APPROACH: First read and store the input (Numbers and operaters seperately).
 * - Numbers will be stored in 2d array where each row contains nums of a column
 * - Operator will be store in 1d string array
 * - Now simply iterate for each operater. Operator[0] will be applied on all nums at num[0] row
 * -- then operator[1] will be applied on all nums of num[1] row
 * - Now return sum of all row answers
 * 
 * 
 * @author piyushpatelcodes@gmail.com 
 *      (same for LinkedIn, GitHub, and other platforms)
 * @piyushpatelcodes
*/

public class math {
    public static void main(String[] args) {
        String filePath = "input.txt";

        List<int[]> numbers = new ArrayList<>();
        String[] operators = null;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty())
                    continue;

                if (!reader.ready()) {
                    operators = line.split("\\s+");
                    printResult(numbers, operators);
                    break;
                }

                numbers.add(parseInts(line));
            }

        } catch (IOException e) {
            throw new RuntimeException("Failed to read input file", e);
        }

        long ans = getPart1Answer(numbers, operators);
        System.out.println("OUTPUT: " + ans);

    }

    public static long getPart1Answer(List<int[]> numbers, String[] operators) {
        long sum = 0;
        for (int i = 0; i < numbers.get(0).length; i++) {
            StringBuilder mathString = new StringBuilder();
            for (int j = 0; j < numbers.size(); j++) {
                if (j == numbers.size() - 1) {

                    mathString.append(numbers.get(j)[i]);
                } else {

                    mathString.append(numbers.get(j)[i]);
                    mathString.append(operators[i]);
                }

            }
            System.out.println(mathString.toString());
            long intermidiate = performOperations(mathString.toString());
            sum += intermidiate;
        }
        return sum;
    }

    private static long performOperations(String expression) {

        char[] tokens = expression.toCharArray();

        Stack<Long> values = new Stack<>();
        Stack<Character> operators = new Stack<>();

        for (int i = 0; i < tokens.length; i++) {
            if (tokens[i] == ' ')
                continue;

            if ((tokens[i] >= '0' && tokens[i] <= '9')
                    || tokens[i] == '.') {
                StringBuilder sb = new StringBuilder();

                while (i < tokens.length
                        && (Character.isDigit(tokens[i])
                                || tokens[i] == '.')) {
                    sb.append(tokens[i]);
                    i++;
                }
         
                values.push(
                        Long.parseLong(sb.toString()));
                i--; 
            } else if (tokens[i] == '+' || tokens[i] == '-'
                    || tokens[i] == '*'
                    || tokens[i] == '/') {

                while (!operators.isEmpty()
                        && hasPrecedence(tokens[i],
                                operators.peek())) {
                    values.push(applyOperator(
                            operators.pop(), values.pop(),
                            values.pop()));
                }

                operators.push(tokens[i]);
            }
        }

        while (!operators.isEmpty()) {
            values.push(applyOperator(operators.pop(),
                    values.pop(),
                    values.pop()));
        }

        return values.pop();

    }

    private static int[] parseInts(String line) {
        String[] tokens = line.split("\\s+");
        int[] result = new int[tokens.length];

        for (int i = 0; i < tokens.length; i++) {
            result[i] = Integer.parseInt(tokens[i]);
        }
        return result;
    }

    private static void printResult(List<int[]> numbers, String[] operators) {
        for (int[] row : numbers) {
            System.out.println(Arrays.toString(row));
        }
        System.out.println(Arrays.toString(operators));
    }

    private static boolean hasPrecedence(char operator1,char operator2) {
        return (operator1 != '*' && operator1 != '/')
                || (operator2 != '+' && operator2 != '-');
    }

    private static long applyOperator(char operator,
            long b, long a) {
        switch (operator) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                if (b == 0)
                    throw new ArithmeticException(
                            "Cannot divide by zero");
                return a / b;
        }
        return 0;
    }
}
