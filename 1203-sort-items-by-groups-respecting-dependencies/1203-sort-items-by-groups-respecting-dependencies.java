import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Step 1: Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m;
                m++;
            }
        }

        // Step 2: Create two graphs
        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        // Step 3: Create indegree arrays
        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];

        // Step 4: Build both graphs
        for (int i = 0; i < n; i++) {

            for (int j : beforeItems.get(i)) {

                if (group[i] == group[j]) {

                    // Same group: add dependency to item graph
                    itemGraph.get(j).add(i);
                    itemIndegree[i]++;

                } else {

                    // Different groups: add dependency to group graph
                    groupGraph.get(group[j]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 5: Topological sort of groups
        List<Integer> sortedGroups =
                topologicalSort(groupGraph, groupIndegree, m);

        if (sortedGroups.size() != m) {
            return new int[0];
        }

        // Step 6: Topological sort of items
        List<Integer> sortedItems =
                topologicalSort(itemGraph, itemIndegree, n);

        if (sortedItems.size() != n) {
            return new int[0];
        }

        // Step 7: Store items according to their groups
        List<List<Integer>> itemsInGroup = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            itemsInGroup.add(new ArrayList<>());
        }

        for (int item : sortedItems) {
            itemsInGroup.get(group[item]).add(item);
        }

        // Step 8: Build final answer using sorted group order
        int[] result = new int[n];
        int index = 0;

        for (int g : sortedGroups) {

            for (int item : itemsInGroup.get(g)) {
                result[index] = item;
                index++;
            }
        }

        return result;
    }

    // Kahn's Algorithm (BFS Topological Sort)
    public List<Integer> topologicalSort(
            List<List<Integer>> graph,
            int[] indegree,
            int size) {

        Queue<Integer> queue = new LinkedList<>();

        // Add nodes having indegree 0
        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()) {

            int node = queue.poll();

            result.add(node);

            for (int neighbour : graph.get(node)) {

                indegree[neighbour]--;

                if (indegree[neighbour] == 0) {
                    queue.add(neighbour);
                }
            }
        }

        return result;
    }
}