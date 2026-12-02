import java.util.*;

class Solution {
    private int[] parent;

    // Find function with path compression
    private int find(int i) {
        if (parent[i] == i) {
            return i;
        }
        return parent[i] = find(parent[i]);
    }

    // Union function by root
    private void union(int i, int j) {
        int rootI = find(i);
        int rootJ = find(j);
        if (rootI != rootJ) {
            parent[rootI] = rootJ;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // 1. Union all connected indices
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // 2. Group characters by their component root
        Map<Integer, PriorityQueue<Character>> rootToChars = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            rootToChars.putIfAbsent(root, new PriorityQueue<>());
            rootToChars.get(root).offer(s.charAt(i));
        }

        // 3. Build the lexicographically smallest string
        char[] res = new char[n];
        for (int i = 0; i < n; i++) {
            int root = find(i);
            res[i] = rootToChars.get(root).poll();
        }

        return new String(res);
    }
}
