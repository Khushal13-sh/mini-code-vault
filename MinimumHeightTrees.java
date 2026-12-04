
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/*
 * Problem: Minimum Height Trees
 *
 * Description:
 * Given an undirected tree, find all possible root nodes that
 * produce the minimum height tree.
 *
 * Approach: BFS - Leaf Removal
 *
 * 1. Build an adjacency list to represent the tree.
 *
 * 2. Calculate the degree of every node.
 *    Degree represents the number of connected neighbours.
 *
 * 3. Add all leaf nodes (degree = 1) to the queue.
 *
 * 4. Remove leaf nodes level by level.
 *    - Decrease the degree of their neighbouring nodes.
 *    - If a neighbour's degree becomes 1, add it to the queue.
 *
 * 5. Continue removing leaves until at most two nodes remain.
 *
 * 6. The remaining nodes are the centers of the tree and
 *    represent the Minimum Height Tree roots.
 */

public class MinimumHeightTrees {

    public List<Integer> findMinHeightTrees(int n, int[][] edges) {

        List<Integer> result = new ArrayList<>();

        if (n == 1) {
            result.add(0);
            return result;
        }

        List<List<Integer>> adj = new ArrayList<>();

        // Create adjacency list
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build the undirected graph
        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] degree = new int[n];

        Queue<Integer> queue = new LinkedList<>();

        // Find all initial leaf nodes
        for (int i = 0; i < n; i++) {

            degree[i] = adj.get(i).size();

            if (degree[i] == 1) {
                queue.offer(i);
            }
        }

        // Remove leaves until at most two nodes remain
        while (n > 2) {

            int size = queue.size();

            n -= size;

            for (int i = 0; i < size; i++) {

                int leaf = queue.poll();

                for (int neighbour : adj.get(leaf)) {

                    degree[neighbour]--;

                    if (degree[neighbour] == 1) {
                        queue.offer(neighbour);
                    }
                }
            }
        }

        // Remaining nodes are the tree centers
        while (!queue.isEmpty()) {
            result.add(queue.poll());
        }

        return result;
    }

    public static void main(String[] args) {

        MinimumHeightTrees solution = new MinimumHeightTrees();

        int[][] edges1 = {
            {1, 0},
            {1, 2},
            {1, 3}
        };

        int[][] edges2 = {
            {3, 0},
            {3, 1},
            {3, 2},
            {3, 4},
            {5, 4}
        };

        System.out.println(solution.findMinHeightTrees(4, edges1)); // [1]
        System.out.println(solution.findMinHeightTrees(6, edges2)); // [3, 4]
    }
}
