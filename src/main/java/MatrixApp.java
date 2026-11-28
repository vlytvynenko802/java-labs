 import java.util.Random;
import java.util.Scanner;

public class MatrixApp {

    private static final int MAX_SIZE = 20;
    private static final int RANDOM_MIN = -10;
    private static final int RANDOM_MAX = 10;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int rows = readIntInRange(scanner,
                    "Введіть кількість рядків (1–20): ", 1, MAX_SIZE);
            int columns = readIntInRange(scanner,
                    "Введіть кількість стовпців (1–20): ", 1, MAX_SIZE);

            int mode = readIntInRange(scanner,
                    "Оберіть заповнення: 1 — вручну, 2 — випадково: ", 1, 2);

            int[][] matrix = new int[rows][columns];

            if (mode == 1) {
                fillManually(matrix, scanner);
            } else {
                fillRandomly(matrix);
            }

            System.out.println("Матриця:");
            printMatrix(matrix);

            System.out.println("Мінімум: " + findMin(matrix));
            System.out.println("Максимум: " + findMax(matrix));
            System.out.println("Середнє арифметичне: " + calculateAverage(matrix));
        }
    }

    private static int readIntInRange(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                if (value >= min && value <= max) {
                    return value;
                }
            } else {
                scanner.next();
            }
            System.out.printf("Введіть ціле число від %d до %d.%n", min, max);
        }
    }

    private static void fillManually(int[][] matrix, Scanner scanner) {
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                String prompt = String.format("Елемент [%d][%d]: ", row + 1, col + 1);
                matrix[row][col] = readIntInRange(
                        scanner, prompt, Integer.MIN_VALUE, Integer.MAX_VALUE);
            }
        }
    }

    private static void fillRandomly(int[][] matrix) {
        Random random = new Random();
        for (int[] row : matrix) {
            for (int col = 0; col < row.length; col++) {
                row[col] = RANDOM_MIN + random.nextInt(RANDOM_MAX - RANDOM_MIN + 1);
            }
        }
    }

    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.print(value + "\t");
            }
            System.out.println();
        }
    }

    private static int findMin(int[][] matrix) {
        int min = matrix[0][0];
        for (int[] row : matrix) {
            for (int value : row) {
                min = Math.min(min, value);
            }
        }
        return min;
    }

    private static int findMax(int[][] matrix) {
        int max = matrix[0][0];
        for (int[] row : matrix) {
            for (int value : row) {
                max = Math.max(max, value);
            }
        }
        return max;
    }

    private static double calculateAverage(int[][] matrix) {
        long sum = 0;
        for (int[] row : matrix) {
            for (int value : row) {
                sum += value;
            }
        }
        return (double) sum / (matrix.length * matrix[0].length);
    }

}
