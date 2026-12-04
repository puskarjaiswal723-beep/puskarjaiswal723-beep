
import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];

        Set<Long> seen = new HashSet<>();

        // Construct graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {

                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;

                } else {

                    long key = (long) group[prev] * m + group[i];

                    if (seen.add(key)) {
                        groupGraph.get(group[prev]).add(group[i]);
                        groupIndegree[group[i]]++;
                    }
                }
            }
        }

        // Sort groups
        List<Integer> sortedGroups = topo(groupGraph, groupIndegree);

        if (sortedGroups.size() != m) {
            return new int[0];
        }

        // Store items of each group
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            groupItems.get(group[i]).add(i);
        }

        List<Integer> ans = new ArrayList<>();

        // Sort items inside each group
        for (int g : sortedGroups) {

            List<Integer> items = groupItems.get(g);

            Queue<Integer> q = new LinkedList<>();

            for (int item : items) {
                if (itemIndegree[item] == 0) {
                    q.offer(item);
                }
            }

            int count = 0;

            while (!q.isEmpty()) {

                int curr = q.poll();

                ans.add(curr);
                count++;

                for (int next : itemGraph.get(curr)) {

                    itemIndegree[next]--;

                    if (itemIndegree[next] == 0) {
                        q.offer(next);
                    }
                }
            }

            if (count != items.size()) {
                return new int[0];
            }
        }

        return ans.stream().mapToInt(Integer::intValue).toArray();
    }

    private List<Integer> topo(List<List<Integer>> graph, int[] indegree) {

        Queue<Integer> q = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        while (!q.isEmpty()) {

            int curr = q.poll();
            result.add(curr);

            for (int next : graph.get(curr)) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        return result;
    }
}
