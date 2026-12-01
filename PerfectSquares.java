
/*
 * Problem: Perfect Squares
 *
 * Description:
 * Find the minimum number of perfect square numbers whose sum is equal to n.
 *
 * Approach: Dynamic Programming
 *
 * 1. Create a dp array where dp[i] stores the minimum number of
 *    perfect squares required to make the sum i.
 *
 * 2. Initialize all values with Integer.MAX_VALUE because we are
 *    looking for the minimum count.
 *
 * 3. Set dp[0] = 0 because zero requires no perfect squares.
 *
 * 4. For every number i, check all perfect squares j * j <= i.
 *
 * 5. Update dp[i] using:
 *    dp[i] = min(dp[i], 1 + dp[i - square])
 *
 * 6. Return dp[n].
 */

public class PerfectSquares {

    public int numSquares(int n) {

        int[] dp = new int[n + 1];

        for (int i = 0; i <= n; i++) {
            dp[i] = Integer.MAX_VALUE;
        }

        dp[0] = 0;

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j * j <= i; j++) {

                int square = j * j;

                dp[i] = Math.min(dp[i], 1 + dp[i - square]);
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {

        PerfectSquares solution = new PerfectSquares();

        System.out.println(solution.numSquares(12)); // 3
        System.out.println(solution.numSquares(13)); // 2
        System.out.println(solution.numSquares(1));  // 1
    }
}
