
/*
 * Problem: Maximal Square
 *
 * Description:
 * Given an m x n binary matrix, find the largest square containing
 * only 1's and return its area.
 *
 * Approach: Dynamic Programming
 *
 * 1. Create a dp matrix where dp[i][j] represents the side length
 *    of the largest square ending at position (i, j).
 *
 * 2. If matrix[i][j] is '0', dp[i][j] remains 0.
 *
 * 3. If matrix[i][j] is '1':
 *    - If it is in the first row or first column, set dp[i][j] = 1.
 *    - Otherwise, check the top, left, and diagonal values.
 *
 * 4. Calculate:
 *    dp[i][j] = 1 + min(top, left, diagonal)
 *
 * 5. Track the maximum square side length.
 *
 * 6. Return maxSide * maxSide to get the area.
 */

public class MaximalSquare {

    public int maximalSquare(char[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        int[][] dp = new int[m][n];

        int maxSide = 0;

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (matrix[i][j] == '1') {

                    if (i == 0 || j == 0) {
                        dp[i][j] = 1;
                    } else {

                        int top = dp[i - 1][j];
                        int left = dp[i][j - 1];
                        int diagonal = dp[i - 1][j - 1];

                        dp[i][j] = 1 + Math.min(top,
                                        Math.min(left, diagonal));
                    }

                    if (dp[i][j] > maxSide) {
                        maxSide = dp[i][j];
                    }
                }
            }
        }

        return maxSide * maxSide;
    }

    public static void main(String[] args) {

        MaximalSquare solution = new MaximalSquare();

        char[][] matrix1 = {
            {'1', '0', '1', '0', '0'},
            {'1', '0', '1', '1', '1'},
            {'1', '1', '1', '1', '1'},
            {'1', '0', '0', '1', '0'}
        };

        char[][] matrix2 = {
            {'0', '1'},
            {'1', '0'}
        };

        char[][] matrix3 = {
            {'0'}
        };

        System.out.println(solution.maximalSquare(matrix1)); // 4
        System.out.println(solution.maximalSquare(matrix2)); // 1
        System.out.println(solution.maximalSquare(matrix3)); // 0
    }
}
