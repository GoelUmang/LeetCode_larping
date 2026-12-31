class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        List<List<Integer>> graph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> groupItems = new ArrayList<>();

        //asgining individual grp to ungrped item
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m;
                m++;
            }
        }
        int[] indegree = new int[n];
        int[] groupIndegree = new int[m];

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
            groupItems.add(new ArrayList<>());
        }

        //making both graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                // Item dependency
                graph.get(prev).add(i);
                indegree[i]++;

                // Group dependency
                if (group[prev] != group[i]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topological sort on both graphs
        List<Integer> itemOrder = topologicalSort(graph, indegree);

        List<Integer> groupOrder = topologicalSort(
            groupGraph, groupIndegree);

        //cycles
        if (itemOrder.size() != n || groupOrder.size() != m) {
            return new int[0];
        }

        // items in their respective groups
        for (int item : itemOrder) {
            groupItems.get(group[item]).add(item);
        }
        
        // merge groups in topological order
        int[] ans = new int[n];
        int index = 0;

        for (int currGroup : groupOrder) {
            for (int item : groupItems.get(currGroup)) {
                ans[index++] = item;
            }
        }

        return ans;

    }

    public List<Integer> topologicalSort(
        List<List<Integer>> graph, int[] indegree) {

        Queue<Integer> queue = new ArrayDeque<>();
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < graph.size(); i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            ans.add(curr);

            for (int next : graph.get(curr)) {
                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return ans;
    }
}