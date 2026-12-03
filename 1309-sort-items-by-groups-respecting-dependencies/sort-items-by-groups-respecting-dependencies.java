
class Solution {
    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Assign a unique group to every ungrouped item
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Build item and group graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                // Item dependency: prev -> i
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                // Group dependency only if groups differ
                if (group[prev] != group[i]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topologically sort groups
        List<Integer> groupOrder =
            topoSort(groupGraph, groupIndegree);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        // Collect items belonging to each group
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            groupItems.get(group[i]).add(i);
        }

        // Topologically sort items within each group
        List<Integer> answer = new ArrayList<>();

        for (int g : groupOrder) {

            List<Integer> items = groupItems.get(g);

            if (items.isEmpty()) {
                continue;
            }

            // Build a local graph for this group
            Map<Integer, List<Integer>> graph = new HashMap<>();
            Map<Integer, Integer> indegree = new HashMap<>();

            for (int item : items) {
                graph.put(item, new ArrayList<>());
                indegree.put(item, 0);
            }

            for (int item : items) {
                for (int next : itemGraph.get(item)) {

                    if (group[next] == g) {
                        graph.get(item).add(next);
                        indegree.put(next, indegree.get(next) + 1);
                    }
                }
            }

            // Kahn's algorithm
            Queue<Integer> queue = new LinkedList<>();

            for (int item : items) {
                if (indegree.get(item) == 0) {
                    queue.offer(item);
                }
            }

            int count = 0;

            while (!queue.isEmpty()) {
                int curr = queue.poll();

                answer.add(curr);
                count++;

                for (int next : graph.get(curr)) {
                    indegree.put(next, indegree.get(next) - 1);

                    if (indegree.get(next) == 0) {
                        queue.offer(next);
                    }
                }
            }

            // Cycle detected within this group
            if (count != items.size()) {
                return new int[0];
            }
        }

        return answer.stream().mapToInt(Integer::intValue).toArray();
    }

    private List<Integer> topoSort(List<List<Integer>> graph,
                                   int[] indegree) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            result.add(curr);

            for (int next : graph.get(curr)) {
                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return result;
    }
}
