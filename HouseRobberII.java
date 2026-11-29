/*
 * Problem: House Robber II
 *
 * Description:
 * Given an array of houses arranged in a circle, find the maximum
 * amount of money that can be robbed without robbing two adjacent
 * houses.
 *
 * Since the houses are arranged in a circle, the first and last
 * houses are also adjacent.
 *
 * Approach: Dynamic Programming (Space Optimized)
 *
 * Since the first and last houses cannot both be robbed,
 * divide the problem into two independent cases:
 *
 * Case 1: Rob houses from index 0 to n - 2.
 *         Exclude the last house.
 *
 * Case 2: Rob houses from index 1 to n - 1.
 *         Exclude the first house.
 *
 * Find the maximum amount from both cases.
 *
 * For each linear case:
 * 1. Maintain prev1 and prev2 to store previous DP results.
 * 2. Calculate the maximum amount by either:
 *    - Robbing the current house: nums[i] + prev2.
 *    - Skipping the current house: prev1.
 * 3. Update prev2 and prev1 for the next iteration.
 *
 * Return the maximum result from both cases.
 *
 * Special Case:
 * If there is only one house, return nums[0].
 */
public class HouseRobberII {

    public int rob(int[] nums) {

        int n = nums.length;

        if (n == 1) {
            return nums[0];
        }

        // Case 1: Exclude the last house.
        int firstCase = robLinear(nums, 0, n - 2);

        // Case 2: Exclude the first house.
        int secondCase = robLinear(nums, 1, n - 1);

        return Math.max(firstCase, secondCase);
    }

    private int robLinear(int[] nums, int start, int end) {

        int prev1 = 0;
        int prev2 = 0;

        for (int i = start; i <= end; i++) {

            int rob = nums[i] + prev2;

            int skip = prev1;

            int current = Math.max(rob, skip);

            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }

    public static void main(String[] args) {

        HouseRobberII solution = new HouseRobberII();

        int[] nums1 = {2, 3, 2};
        int[] nums2 = {1, 2, 3, 1};
        int[] nums3 = {1, 2, 3};

        System.out.println(solution.rob(nums1));
        System.out.println(solution.rob(nums2));
        System.out.println(solution.rob(nums3));
    }
}