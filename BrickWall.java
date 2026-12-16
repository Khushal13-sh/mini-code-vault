
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * Problem: Brick Wall
 *
 * Description:
 * Given a brick wall represented as a list of rows, find a
 * vertical line that crosses the minimum number of bricks.
 *
 * A line passing through the edge of a brick does not count
 * as crossing that brick.
 *
 * Approach: HashMap + Prefix Sum
 *
 * 1. Create a HashMap to store the frequency of each prefix sum.
 *
 * 2. Traverse every row of the wall.
 *
 * 3. Calculate the prefix sum by adding brick widths.
 *
 * 4. Stop before the last brick because the wall's outer edge
 *    cannot be selected as the vertical line position.
 *
 * 5. Store the frequency of each prefix sum in the HashMap.
 *
 * 6. Track the maximum frequency.
 *    This represents the maximum number of rows where the
 *    vertical line can pass through brick edges.
 *
 * 7. Subtract the maximum frequency from the total number
 *    of rows to get the minimum number of crossed bricks.
 */

public class BrickWall {

    public int leastBricks(List<List<Integer>> wall) {

        Map<Long, Integer> map = new HashMap<>();

        int maxFrequency = 0;

        for (int i = 0; i < wall.size(); i++) {

            long prefixSum = 0;

            // Exclude the last brick to avoid the wall boundary
            for (int j = 0; j < wall.get(i).size() - 1; j++) {

                prefixSum += wall.get(i).get(j);

                int frequency = map.getOrDefault(prefixSum, 0) + 1;

                map.put(prefixSum, frequency);

                if (frequency > maxFrequency) {
                    maxFrequency = frequency;
                }
            }
        }

        return wall.size() - maxFrequency;
    }

    public static void main(String[] args) {

        BrickWall solution = new BrickWall();

        List<List<Integer>> wall1 = List.of(
            List.of(1, 2, 2, 1),
            List.of(3, 1, 2),
            List.of(1, 3, 2),
            List.of(2, 4),
            List.of(3, 1, 2),
            List.of(1, 3, 1, 1)
        );

        List<List<Integer>> wall2 = List.of(
            List.of(1),
            List.of(1),
            List.of(1)
        );

        System.out.println(solution.leastBricks(wall1)); // 2
        System.out.println(solution.leastBricks(wall2)); // 3
    }
}
