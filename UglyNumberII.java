
/*
 * Problem: Ugly Number II
 *
 * Description:
 * An ugly number is a positive integer whose prime factors
 * are limited to 2, 3, and 5.
 *
 * Find the nth ugly number.
 *
 * Approach: Dynamic Programming with Three Pointers
 *
 * 1. Create an array to store ugly numbers in ascending order.
 *
 * 2. Initialize the first ugly number as 1.
 *
 * 3. Maintain three pointers:
 *    - p2 generates multiples of 2.
 *    - p3 generates multiples of 3.
 *    - p5 generates multiples of 5.
 *
 * 4. Calculate the next possible values:
 *    - next2 = ugly[p2] * 2
 *    - next3 = ugly[p3] * 3
 *    - next5 = ugly[p5] * 5
 *
 * 5. Select the smallest value and store it as the next
 *    ugly number.
 *
 * 6. Move every pointer whose generated value matches the
 *    selected ugly number.
 *    This prevents duplicate values.
 *
 * 7. Repeat until n ugly numbers are generated.
 *
 * 8. Return the nth ugly number.
 */

public class UglyNumberII {

    public int nthUglyNumber(int n) {

        int[] ugly = new int[n];

        ugly[0] = 1;

        int p2 = 0;
        int p3 = 0;
        int p5 = 0;

        for (int i = 1; i < n; i++) {

            int next2 = ugly[p2] * 2;
            int next3 = ugly[p3] * 3;
            int next5 = ugly[p5] * 5;

            // Find the smallest next ugly number
            int nextUgly = next2;

            if (next3 < nextUgly) {
                nextUgly = next3;
            }

            if (next5 < nextUgly) {
                nextUgly = next5;
            }

            ugly[i] = nextUgly;

            // Move pointers to avoid duplicate values
            if (nextUgly == next2) {
                p2++;
            }

            if (nextUgly == next3) {
                p3++;
            }

            if (nextUgly == next5) {
                p5++;
            }
        }

        return ugly[n - 1];
    }

    public static void main(String[] args) {

        UglyNumberII solution = new UglyNumberII();

        System.out.println(solution.nthUglyNumber(10)); // 12
        System.out.println(solution.nthUglyNumber(1));  // 1
        System.out.println(solution.nthUglyNumber(15)); // 24
    }
}
