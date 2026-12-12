
import java.util.HashSet;

/*
 * Problem: Longest Consecutive Sequence
 *
 * Description:
 * Given an unsorted array of integers, find the length of the
 * longest sequence of consecutive numbers.
 *
 * Approach: HashSet
 *
 * 1. Insert all array elements into a HashSet.
 *    This removes duplicates and allows O(1) average lookup.
 *
 * 2. Iterate through the elements in the HashSet.
 *
 * 3. Check whether the current number is the starting point
 *    of a sequence.
 *    A number is a starting point if num - 1 does not exist.
 *
 * 4. If it is a starting point, count consecutive numbers
 *    by checking whether currentNum + 1 exists.
 *
 * 5. Update the maximum sequence length.
 *
 * 6. Return the maximum length.
 */

public class LongestConsecutiveSequence {

    public int longestConsecutive(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        // Store all numbers in the HashSet
        for (int num : nums) {
            set.add(num);
        }

        int maxLength = 0;

        // Find the longest consecutive sequence
        for (int num : set) {

            // Start counting only from the beginning of a sequence
            if (!set.contains(num - 1)) {

                int currentNum = num;
                int currentLength = 1;

                // Count consecutive numbers
                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    currentLength++;
                }

                // Update maximum length
                if (currentLength > maxLength) {
                    maxLength = currentLength;
                }
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {

        LongestConsecutiveSequence solution =
                new LongestConsecutiveSequence();

        int[] nums1 = {100, 4, 200, 1, 3, 2};
        int[] nums2 = {0, 3, 7, 2, 5, 8, 4, 6, 0, 1};
        int[] nums3 = {1, 0, 1, 2};

        System.out.println(solution.longestConsecutive(nums1)); // 4
        System.out.println(solution.longestConsecutive(nums2)); // 9
        System.out.println(solution.longestConsecutive(nums3)); // 3
    }
}
