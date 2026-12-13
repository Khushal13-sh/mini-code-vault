
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * Problem: Permutations II
 *
 * Description:
 * Given an array that may contain duplicate numbers, generate
 * all possible unique permutations.
 *
 * Approach: Sorting + Backtracking
 *
 * 1. Sort the input array so duplicate elements are adjacent.
 *
 * 2. Create a boolean used array to track which elements are
 *    already included in the current permutation.
 *
 * 3. Use backtracking to build permutations one element at a time.
 *
 * 4. Skip an element if it has already been used.
 *
 * 5. Skip duplicate elements when the previous identical element
 *    has not been used in the current recursion path.
 *    This avoids generating duplicate permutations.
 *
 * 6. When the current permutation contains all elements,
 *    add a copy of it to the result.
 *
 * 7. Backtrack by removing the last element and marking it unused.
 */

public class PermutationsII {

    public List<List<Integer>> permuteUnique(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);

        boolean[] used = new boolean[nums.length];

        backtrack(nums, used, new ArrayList<>(), result);

        return result;
    }

    private void backtrack(int[] nums, boolean[] used,
                           List<Integer> current,
                           List<List<Integer>> result) {

        // A complete permutation is found
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            // Skip already used elements
            if (used[i]) {
                continue;
            }

            // Skip duplicate elements at the same recursion level
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) {
                continue;
            }

            used[i] = true;
            current.add(nums[i]);

            backtrack(nums, used, current, result);

            // Backtrack
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {

        PermutationsII solution = new PermutationsII();

        int[] nums1 = {1, 1, 2};
        int[] nums2 = {1, 2, 3};

        System.out.println(solution.permuteUnique(nums1));
        // [[1, 1, 2], [1, 2, 1], [2, 1, 1]]

        System.out.println(solution.permuteUnique(nums2));
        // [[1, 2, 3], [1, 3, 2], [2, 1, 3],
        //  [2, 3, 1], [3, 1, 2], [3, 2, 1]]
    }
}
