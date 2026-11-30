/*
 * Problem: Bulls and Cows
 *
 * Description:
 * Given two strings, secret and guess, calculate:
 *
 * Bulls:
 * Digits that match in both value and position.
 *
 * Cows:
 * Digits that exist in the secret but appear at different positions
 * in the guess.
 *
 * Return the result in the format "xAyB", where x represents
 * the number of bulls and y represents the number of cows.
 *
 * Approach: Frequency Counting
 *
 * 1. Create two frequency arrays of size 10:
 *    - secretCount stores unmatched digits from secret.
 *    - guessCount stores unmatched digits from guess.
 *
 * 2. Traverse both strings simultaneously:
 *    - If digits match at the same position, increment bulls.
 *    - Otherwise, update the frequency of both unmatched digits.
 *
 * 3. Traverse the frequency arrays:
 *    - Calculate the minimum frequency for each digit.
 *    - Add it to the total number of cows.
 *
 * 4. Return the result in "xAyB" format.
 *
 * This approach handles duplicate digits without counting
 * the same digit more times than it appears.
 */
public class BullsAndCows {

    public String getHint(String secret, String guess) {

        int bulls = 0;
        int cows = 0;

        int[] secretCount = new int[10];
        int[] guessCount = new int[10];

        for (int i = 0; i < secret.length(); i++) {

            char s = secret.charAt(i);
            char g = guess.charAt(i);

            if (s == g) {
                bulls++;
            } else {

                secretCount[s - '0']++;
                guessCount[g - '0']++;
            }
        }

        // Count matching unmatched digits as cows.
        for (int i = 0; i < 10; i++) {

            cows += Math.min(secretCount[i], guessCount[i]);
        }

        return bulls + "A" + cows + "B";
    }

    public static void main(String[] args) {

        BullsAndCows solution = new BullsAndCows();

        System.out.println(solution.getHint("1807", "7810"));

        System.out.println(solution.getHint("1123", "0111"));
    }
}