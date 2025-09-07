import java.util.Scanner;

public class Lab5Practice {
    public static void main(String[] args) {
        int[][] matrix = new int[3][];
        matrix[0] = new int[] {1, 2};
        matrix[1] = new int[] {3, 4, 5};
        matrix[2] = new int[1];
        int sum = 0;
        for (int i = 0; i < matrix.length; i++) {
            sum += matrix[i][i];
        }
        System.out.println(sum);

    }}
