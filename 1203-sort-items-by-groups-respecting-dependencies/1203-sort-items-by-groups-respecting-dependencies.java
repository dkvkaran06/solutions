import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int nextGroup = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroup++;
            }
        }

        int totalGroups = nextGroup;

        List<List<Integer>> itemAdj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            itemAdj.add(new ArrayList<>());
        }
        int[] itemIndeg = new int[n];

        List<Set<Integer>> groupAdj = new ArrayList<>();
        for (int i = 0; i < totalGroups; i++) {
            groupAdj.add(new HashSet<>());
        }
        int[] groupIndeg = new int[totalGroups];

        for (int curr = 0; curr < n; curr++) {
            int currG = group[curr];
            for (int prev : beforeItems.get(curr)) {
                itemAdj.get(prev).add(curr);
                itemIndeg[curr]++;

                int prevG = group[prev];
                if (prevG != currG && groupAdj.get(prevG).add(currG)) {
                    groupIndeg[currG]++;
                }
            }
        }

        List<Integer> sortedItems = topoSort(itemAdj, itemIndeg, n);
        if (sortedItems.isEmpty()) {
            return new int[0];
        }

        List<Integer> sortedGroups = topoSort(groupAdj, groupIndeg, totalGroups);
        if (sortedGroups.isEmpty()) {
            return new int[0];
        }

        List<List<Integer>> groupedItems = new ArrayList<>();
        for (int i = 0; i < totalGroups; i++) {
            groupedItems.add(new ArrayList<>());
        }
        for (int item : sortedItems) {
            groupedItems.get(group[item]).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : sortedGroups) {
            for (int item : groupedItems.get(g)) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<? extends Collection<Integer>> adj, int[] indeg, int numNodes) {
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < numNodes; i++) {
            if (indeg[i] == 0) {
                q.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (int v : adj.get(u)) {
                if (--indeg[v] == 0) {
                    q.offer(v);
                }
            }
        }

        return order.size() == numNodes ? order : Collections.emptyList();
    }
}
