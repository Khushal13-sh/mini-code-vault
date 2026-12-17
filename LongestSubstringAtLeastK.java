
/*
 * Problem: Longest Substring with At Least K Repeating Characters
 *
 * Description:
 * Given a string s and an integer k, find the length of the
 * longest substring in which every character appears at least
 * k times.
 *
 * Approach: Divide and Conquer + Frequency Counting
 *
 * 1. If the string length is smaller than k, return 0.
 *
 * 2. Create a frequency array to count occurrences of each
 *    character in the current substring.
 *
 * 3. Traverse the string and find a character whose frequency
 *    is smaller than k.
 *
 * 4. Such a character cannot belong to any valid substring.
 *    Split the string around that character.
 *
 * 5. Recursively find the longest valid substring in each part.
 *
 * 6. Return the maximum length among all recursive results.
 *
 * 7. If every character appears at least k times, the entire
 *    string is valid. Return its length.
 */

public class LongestSubstringAtLeastK {

    public int longestSubstring(String s, int k) {

        if (s.length() < k) {
            return 0;
        }

        int[] freq = new int[26];

        // Count frequency of each character
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            freq[ch - 'a']++;
        }

        // Find a character that appears fewer than k times
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (freq[ch - 'a'] < k) {

                // Split the string around the invalid character
                String[] parts = s.split(String.valueOf(ch));

                int maxLength = 0;

                // Check each remaining substring recursively
                for (String part : parts) {

                    int length = longestSubstring(part, k);

                    if (length > maxLength) {
                        maxLength = length;
                    }
                }

                return maxLength;
            }
        }

        // Every character appears at least k times
        return s.length();
    }

    public static void main(String[] args) {

        LongestSubstringAtLeastK solution =
                new LongestSubstringAtLeastK();

        System.out.println(solution.longestSubstring("aaabb", 3));  // 3
        System.out.println(solution.longestSubstring("ababbc", 2)); // 5
        System.out.println(solution.longestSubstring("aabb", 3));   // 0
    }
}
