import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();

        // 1. Build the directed graph and track in/out degrees
        for (int[] pair : pairs) {
            int u = pair[0], v = pair[1];
            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).push(v);
            outDegree.put(u, outDegree.getOrDefault(u, 0) + 1);
            inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
        }

        // 2. Find the starting node
        // If a node has (outDegree - inDegree == 1), it must be the start of the Eulerian path.
        // Otherwise, an Eulerian circuit exists, so any starting node works.
        int startNode = pairs[0][0];
        for (int node : graph.keySet()) {
            if (outDegree.getOrDefault(node, 0) - inDegree.getOrDefault(node, 0) == 1) {
                startNode = node;
                break;
            }
        }

        // 3. Perform iterative DFS (Hierholzer's Algorithm) to avoid recursion stack overflow
        List<int[]> path = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(startNode);

        while (!stack.isEmpty()) {
            int curr = stack.peek();
            Deque<Integer> neighbors = graph.get(curr);

            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.pop());
            } else {
                stack.pop();
                if (!stack.isEmpty()) {
                    path.add(new int[]{stack.peek(), curr});
                }
            }
        }

        // 4. Reverse the post-order edges into the final 2D array
        int n = pairs.length;
        int[][] result = new int[n][2];
        for (int i = 0; i < n; i++) {
            result[i] = path.get(n - 1 - i);
        }

        return result;
    }
}
